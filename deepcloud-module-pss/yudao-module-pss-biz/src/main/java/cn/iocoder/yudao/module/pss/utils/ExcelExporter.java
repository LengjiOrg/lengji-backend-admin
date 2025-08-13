package cn.iocoder.yudao.module.pss.utils;

import cn.hutool.core.collection.CollUtil;
import cn.iocoder.yudao.module.pss.enums.DeliveryTypeEnum;
import jakarta.servlet.http.HttpServletResponse;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.xssf.streaming.SXSSFSheet;
import org.apache.poi.xssf.streaming.SXSSFWorkbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.math.BigDecimal;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import static cn.hutool.poi.excel.cell.CellUtil.getCellValue;

/**
 * Excel 导出工具类（优化版）
 * @author Administrator
 */
public class ExcelExporter {

    // 样式缓存，key: 样式名称，value: CellStyle
    private static final Map<String, CellStyle> STYLE_CACHE = new ConcurrentHashMap<>();

    /**
     * 读取模板文件到字节数组
     */
    private static byte[] readTemplateToByteArray(String templatePath) throws Exception {
        try (InputStream is = ExcelExporter.class.getResourceAsStream(templatePath)) {
            if (is == null) {
                throw new RuntimeException("模板文件未找到，请检查路径是否正确: " + templatePath);
            }
            ByteArrayOutputStream buffer = new ByteArrayOutputStream();
            byte[] data = new byte[4096];
            int nRead;
            while ((nRead = is.read(data, 0, data.length)) != -1) {
                buffer.write(data, 0, nRead);
            }
            return buffer.toByteArray();
        }
    }

    /**
     * 导出 Excel，支持多 Sheet，动态表头、起始行和列
     */
    public static void exportExcelWithDynamicHeaderStartRowAndCol(
            String templatePath,
            Map<String, Map<String, Object>> dataMap,
            Map<String, Integer> headerRowMap,
            Map<String, Integer> headerRowCountMap,
            Map<String, Integer> startRowMap,
            Map<String, Integer> startColMap,
            String outputFilename,
            HttpServletResponse response) throws Exception {

        byte[] templateBytes = readTemplateToByteArray(templatePath);
        XSSFWorkbook xssfWorkbook = null;
        SXSSFWorkbook sxssfWorkbook = null;

        try (InputStream is = new ByteArrayInputStream(templateBytes)) {
            // 1. 创建 XSSFWorkbook
            xssfWorkbook = (XSSFWorkbook) WorkbookFactory.create(is);

            // 2. 提取表头并替换占位符
            Map<String, List<String>> sheetHeadersMap = new HashMap<>();
            for (Map.Entry<String, Map<String, Object>> sheetEntry : dataMap.entrySet()) {
                String sheetName = sheetEntry.getKey();
                Map<String, Object> sheetData = sheetEntry.getValue();

                Sheet xssfSheet = xssfWorkbook.getSheet(sheetName);
                if (xssfSheet == null) {
                    throw new RuntimeException("模板中不存在名为 [" + sheetName + "] 的 Sheet");
                }

                int headerRowNum = headerRowMap.getOrDefault(sheetName, 0);
                int headerRowCount = headerRowCountMap.getOrDefault(sheetName, 1);

                List<List<String>> complexHeaders = getComplexHeaders(xssfSheet, headerRowNum, headerRowCount);
                List<String> flattenedHeaders = flattenHeaders(complexHeaders);
                sheetHeadersMap.put(sheetName, flattenedHeaders);

                replacePlaceholders(xssfSheet, sheetData);
            }

            // 3. 创建 SXSSFWorkbook
            sxssfWorkbook = new SXSSFWorkbook(xssfWorkbook, 100);

            // 4. 写入数据
            for (Map.Entry<String, Map<String, Object>> sheetEntry : dataMap.entrySet()) {
                String sheetName = sheetEntry.getKey();
                Map<String, Object> sheetData = sheetEntry.getValue();

                Sheet sheet = sxssfWorkbook.getSheet(sheetName);
                int startRowNum = startRowMap.getOrDefault(sheetName, 0);
                int startColNum = startColMap.getOrDefault(sheetName, 0);

                List<String> flattenedHeaders = sheetHeadersMap.get(sheetName);

                List<Map<String, Object>> rowDataList = (List<Map<String, Object>>) sheetData.get("rows");
                if (rowDataList != null && !rowDataList.isEmpty()) {
                    int startRow = startRowNum;

                    for (Map<String, Object> rowData : rowDataList) {
                        Row newRow = sheet.createRow(startRow++);
                        for (int i = 0; i < flattenedHeaders.size(); i++) {
                            int cellIndex = startColNum + i;
                            Cell cell = newRow.createCell(cellIndex);
                            String headerKey = flattenedHeaders.get(i);
                            Object value = rowData.get(headerKey);

                            setCellValueWithBorder(cell, value, sxssfWorkbook);
                        }
                    }
                }
            }

            // 5. 写入响应
            response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
            response.setHeader("Content-Disposition", "attachment; filename=" +
                    URLEncoder.encode(outputFilename, StandardCharsets.UTF_8));
            sxssfWorkbook.write(response.getOutputStream());
        } finally {
            // 6. 确保正确关闭资源（先关闭 SXSSF，再关闭 XSSF）
            if (sxssfWorkbook != null) {
                sxssfWorkbook.dispose(); // 清理临时文件
            }
            if (xssfWorkbook != null) {
                xssfWorkbook.close();
            }
            clearStyleCache();
        }
    }

    public static void exportExcelWithStartRowAndCol(
            String templatePath,
            Map<String, Map<String, Object>> dataMap,
            Map<String, Integer> headerRowMap,
            Map<String, Integer> headerRowCountMap,
            Map<String, Integer> startRowMap,
            Map<String, Integer> startColMap,
            String largeDataSheetName, // 新增：指定大数据量的Sheet名称
            String outputFilename,
            HttpServletResponse response) throws Exception {

        byte[] templateBytes = readTemplateToByteArray(templatePath);
        XSSFWorkbook xssfWorkbook = null;
        SXSSFWorkbook sxssfWorkbook = null;

        try (InputStream is = new ByteArrayInputStream(templateBytes)) {
            // 1. 创建XSSFWorkbook（全内存操作）
            xssfWorkbook = (XSSFWorkbook) WorkbookFactory.create(is);

            // 2. 先处理所有小数据量Sheet（全内存操作）
            List<String> largeHeaders = new ArrayList<>();
            for (Map.Entry<String, Map<String, Object>> sheetEntry : dataMap.entrySet()) {
                String sheetName = sheetEntry.getKey();

                Map<String, Object> sheetData = sheetEntry.getValue();
                Sheet sheet = xssfWorkbook.getSheet(sheetName);
                if (sheet == null) {
                    continue;
                }

                // 提取表头
                int headerRowNum = headerRowMap.getOrDefault(sheetName, 0);
                int headerRowCount = headerRowCountMap.getOrDefault(sheetName, 1);
                List<String> headers = getHeaders(sheet, headerRowNum, headerRowCount, 0);

                // 替换占位符
                replacePlaceholders(sheet, sheetData);

                // 跳过大数据量Sheet（后续单独处理）
                if (sheetName.equals(largeDataSheetName)) {
                    largeHeaders = headers;
                    continue;
                }

                // 写入小数据量内容
                List<Map<String, Object>> rowDataList = (List<Map<String, Object>>) sheetData.get("rows");
                int startRowNum = startRowMap.getOrDefault(sheetName, 0);
                int startColNum = startColMap.getOrDefault(largeDataSheetName, 0);
                if (rowDataList != null) {
                    for (int i = 0; i < rowDataList.size(); i++) {
                        Row row = sheet.getRow(startRowNum + i);
                        if (row == null) {
                            row = sheet.createRow(startRowNum + i);
                        }

                        Map<String, Object> rowData = rowDataList.get(i);
                        for (int j = 0; j < headers.size(); j++) {
                            Cell cell = row.createCell(startColNum + j);
                            Object value = rowData.get(headers.get(j));
                            setCellValueWithBorder(cell, value, xssfWorkbook);
                        }
                    }
                }
            }

            // 3. 转换为SXSSFWorkbook（启用滑动窗口）
            sxssfWorkbook = new SXSSFWorkbook(xssfWorkbook, 1000);

            // 4. 单独处理大数据量Sheet（流式写入）
            if (dataMap.containsKey(largeDataSheetName)) {
                Map<String, Object> largeSheetData = dataMap.get(largeDataSheetName);
                Sheet sheet = sxssfWorkbook.getSheet(largeDataSheetName);

                // 流式写入大数据
                List<Map<String, Object>> largeDataList = (List<Map<String, Object>>) largeSheetData.get("rows");
                int startRowNum = startRowMap.getOrDefault(largeDataSheetName, 0);
                int startColNum = startColMap.getOrDefault(largeDataSheetName, 0);
                if (largeDataList != null && !largeDataList.isEmpty()) {
                    for (int i = 0; i < largeDataList.size(); i++) {
                        // 安全创建行（先检查再创建）
                        Row row = sheet.getRow(startRowNum + i);
                        if (row == null) {
                            row = sheet.createRow(startRowNum + i);
                        }

                        Map<String, Object> rowData = largeDataList.get(i);
                        for (int j = 0; j < largeHeaders.size(); j++) {
                            Cell cell = row.createCell(startColNum + j);
                            Object value = rowData.get(largeHeaders.get(j));
                            setCellValueWithBorder(cell, value, sxssfWorkbook);
                        }

                        // 每1000行手动flush一次
                        if (i % 1000 == 0) {
                            ((SXSSFSheet) sheet).flushRows(1000);
                        }
                    }
                }
            }

            // 5. 写入响应
            response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
            response.setHeader("Content-Disposition", "attachment; filename=" +
                    URLEncoder.encode(outputFilename, StandardCharsets.UTF_8));
            sxssfWorkbook.write(response.getOutputStream());
        } finally {
            if (sxssfWorkbook != null) {
                sxssfWorkbook.dispose();
            }
            if (xssfWorkbook != null) {
                xssfWorkbook.close();
            }
            clearStyleCache();
        }
    }

    public static void exportExcel(
            String templatePath,
            String sheetName,
            Map<String, Object> dataMap,
            Integer headerRow,
            Integer headerRowCount,
            Integer startRow,
            Integer startCol,
            String outputFilename,
            HttpServletResponse response) throws Exception {

        byte[] templateBytes = readTemplateToByteArray(templatePath);
        XSSFWorkbook xssfWorkbook = null;
        SXSSFWorkbook sxssfWorkbook = null;

        try (InputStream is = new ByteArrayInputStream(templateBytes)) {
            // 1. 创建XSSFWorkbook（全内存操作）
            xssfWorkbook = (XSSFWorkbook) WorkbookFactory.create(is);

            Sheet sheet = xssfWorkbook.getSheet(sheetName);
            if (sheet == null) {
                return;
            }

            // 2. 提取表头
            List<String> headers = getHeaders(sheet, headerRow, headerRowCount, startCol);

            // 3. 替换占位符
            replacePlaceholders(sheet, dataMap);

            // 4. 转换为SXSSFWorkbook（启用滑动窗口）
            sxssfWorkbook = new SXSSFWorkbook(xssfWorkbook, 1000);

            // 5. 处理大数据量Sheet（流式写入）
            List<Map<String, Object>> dataList = (List<Map<String, Object>>) dataMap.get("rows");
            SXSSFSheet sxssfSheet = sxssfWorkbook.getSheet(sheetName);
            if (dataList != null && !dataList.isEmpty()) {
                for (int i = 0; i < dataList.size(); i++) {
                    // 安全创建行（先检查再创建）
                    Row row = sxssfSheet.getRow(startRow + i);
                    if (row == null) {
                        row = sxssfSheet.createRow(startRow + i);
                    }

                    Map<String, Object> rowData = dataList.get(i);
                    for (int j = 0; j < headers.size(); j++) {
                        Cell cell = row.createCell(startCol + j);
                        Object value = rowData.get(headers.get(j));
                        setCellValueWithBorder(cell, value, sxssfWorkbook);
                    }

                    // 每1000行手动flush一次
                    if (i % 1000 == 0) {
                        sxssfSheet.flushRows(1000);
                    }
                }
            }

            // 6. 写入响应
            response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
            response.setHeader("Content-Disposition", "attachment; filename=" +
                    URLEncoder.encode(outputFilename, StandardCharsets.UTF_8));
            sxssfWorkbook.write(response.getOutputStream());
        } finally {
            if (sxssfWorkbook != null) {
                sxssfWorkbook.dispose();
            }
            if (xssfWorkbook != null) {
                xssfWorkbook.close();
            }
            clearStyleCache();
        }
    }

    /**
     * 按区域导出
     */
    public static void exportNineResult(
            String templatePath,
            Map<String, Object> dataMap,
            String outputFilename,
            HttpServletResponse response) throws Exception {

        byte[] templateBytes = readTemplateToByteArray(templatePath);
        XSSFWorkbook xssfWorkbook = null;
        SXSSFWorkbook sxssfWorkbook = null;

        try (InputStream is = new ByteArrayInputStream(templateBytes)) {
            // 1. 创建 XSSFWorkbook
            xssfWorkbook = (XSSFWorkbook) WorkbookFactory.create(is);

            // 2. 提取表头并替换占位符
            List<String> headerList = new ArrayList<>();
            Sheet xssfSheet = xssfWorkbook.getSheet("九点配明细");
            if (xssfSheet == null) {
                throw new RuntimeException("模板中不存在名为 [九点配明细] 的 Sheet");
            }
            // 在 XSSFWorkbook 中替换占位符
            replacePlaceholders(xssfSheet, dataMap);

            // 从 XSSFWorkbook 提取表头
            headerList = getHeaders(xssfSheet);

            // 3. 创建 SXSSFWorkbook
            sxssfWorkbook = new SXSSFWorkbook(xssfWorkbook, 1000);

            // 4. 写入数据（流式写入）
            SXSSFSheet sheet = sxssfWorkbook.getSheet("九点配明细");
            List<Map<String, Object>> leftData = (List<Map<String, Object>>) dataMap.get("leftData");
            List<Map<String, Object>> middleData = (List<Map<String, Object>>) dataMap.get("middleData");
            List<Map<String, Object>> rightData = (List<Map<String, Object>>) dataMap.get("rightData");
            // 流式写入大数据
            for (int i = 0; i < middleData.size(); i++) {
                // 安全创建行（先检查再创建）
                Row row = sheet.getRow(4 + i);
                if (row == null) {
                    row = sheet.createRow(4 + i);
                }
                for (int j = 0; j < headerList.size(); j++) {
                    if ((j == 0 && i >= leftData.size()) || j == 1 || j == 12 || (j > 12 && i >= rightData.size())){
                        continue;
                    }
                    Cell cell = row.createCell(j);
                    Object value = null;
                    if (j == 0 && i < leftData.size()){
                        value = leftData.get(i).get(headerList.get(j));
                    }
                    if (j > 1 && j < 12 && i < middleData.size()){
                        value = middleData.get(i).get(headerList.get(j));
                    }
                    if (j > 12 && i < rightData.size()){
                        value = rightData.get(i).get(headerList.get(j));
                    }
                    setCellValueWithBorder(cell, value, sxssfWorkbook);
                }

                // 每1000行手动flush一次
                if (i % 1000 == 0) {
                    sheet.flushRows(1000);
                }
            }

            // 5. 写入响应
            response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
            response.setHeader("Content-Disposition", "attachment; filename=" + URLEncoder.encode(outputFilename, StandardCharsets.UTF_8));
            sxssfWorkbook.write(response.getOutputStream());
        } finally {
            // 6. 确保正确关闭资源（先关闭 SXSSF，再关闭 XSSF）
            if (sxssfWorkbook != null) {
                sxssfWorkbook.dispose(); // 清理临时文件
            }
            if (xssfWorkbook != null) {
                xssfWorkbook.close();
            }
            clearStyleCache();
        }
    }

    public static void exportExcelTemplate(String templatePath, String outputFilename, HttpServletResponse response) {
        // 获取类加载器，读取资源文件
        try (InputStream is = ExcelExporter.class.getResourceAsStream(templatePath)) {
            if (is == null) {
                throw new RuntimeException("模板文件未找到");
            }

            // 设置响应头，触发浏览器下载
            response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
            response.setHeader("Content-Disposition", "attachment; filename=\"线路方案模版.xlsx\"");

            // 将模板文件写入响应输出流
            byte[] buffer = new byte[1024];
            int bytesRead;
            while ((bytesRead = is.read(buffer)) != -1) {
                response.getOutputStream().write(buffer, 0, bytesRead);
            }
            response.getOutputStream().flush();
        } catch (IOException e) {
            throw new RuntimeException("文件读取失败");
        }
    }

    public static void exportDistributeResultDiffExcel(Integer type, String templatePath, Map<String, List<List<String>>> dataMap, String outputFilename, HttpServletResponse response) throws Exception {
        byte[] templateBytes = readTemplateToByteArray(templatePath);
        XSSFWorkbook xssfWorkbook = null;
        try (InputStream is = new ByteArrayInputStream(templateBytes)) {
            // 1. 创建XSSFWorkbook（全内存操作）
            xssfWorkbook = (XSSFWorkbook) WorkbookFactory.create(is);
            Sheet sheet = xssfWorkbook.getSheet("分拣差异");
            if (sheet == null) {
                return;
            }
            List<List<String>> diffList = dataMap.get("分拣差异");
            if (CollUtil.isNotEmpty(diffList)) {
                for (int i = 0; i < diffList.size(); i++) {
                    // 安全创建行（先检查再创建）
                    Row row = sheet.getRow(i);
                    if (row == null) {
                        row = sheet.createRow(i);
                    }
                    List<String> dataList = diffList.get(i);
                    for (int j = 0; j < dataList.size(); j++) {
                        Cell cell;
                        if (i < 2 ) {
                            cell = row.createCell(j + 2);
                        }else {
                            cell = row.createCell(j);
                        }
                        if (i >= 2 && j >= 2){
                            BigDecimal value = new BigDecimal(dataList.get(j));
                            setCellValueWithBorder(cell, value, xssfWorkbook);
                        }else {
                            String value = dataList.get(j);
                            setCellValueWithBorder(cell, value, xssfWorkbook);
                        }
                    }
                }
            }
            Sheet sheet1 = xssfWorkbook.getSheet("分拣差异列表");
            List<List<String>> diffDataList = dataMap.get("分拣差异列表");
            if (CollUtil.isNotEmpty(diffDataList)) {
                for (int i = 0; i < diffDataList.size(); i++) {
                    // 安全创建行（先检查再创建）
                    Row row = sheet1.getRow(i);
                    if (row == null) {
                        row = sheet1.createRow(i);
                    }
                    List<String> dataList = diffDataList.get(i);
                    for (int j = 0; j < dataList.size() + 1; j++) {
                        if (j == 0){
                            continue;
                        }
                        Cell cell = row.createCell(j);
                        if (i == diffDataList.size() - 1){
                            BigDecimal value = new BigDecimal(dataList.get(j - 1));
                            setCellValueWithBorder(cell, value, xssfWorkbook);
                        }else {
                            String value = dataList.get(j - 1);
                            setCellValueWithBorder(cell, value, xssfWorkbook);
                        }
                    }
                }
            }
            if (DeliveryTypeEnum.EARLY_MORNING.getState().equals(type) ||  DeliveryTypeEnum.MORNING.getState().equals(type)){
                xssfWorkbook.setSheetName(0, "早晨配差异");
                xssfWorkbook.setSheetName(1, "早晨配差异列表");
            } else if (DeliveryTypeEnum.AFTERNOON.getState().equals(type)) {
                xssfWorkbook.setSheetName(0, "午配差异");
                xssfWorkbook.setSheetName(1, "午配差异列表");
            } else if (DeliveryTypeEnum.NINE.getState().equals(type)) {
                xssfWorkbook.setSheetName(0, "九点配差异");
                xssfWorkbook.setSheetName(1, "九点配差异列表");
            }
            response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
            response.setHeader("Content-Disposition", "attachment; filename=" +
                    URLEncoder.encode(outputFilename, StandardCharsets.UTF_8));
            xssfWorkbook.write(response.getOutputStream());
        } finally {
            if (xssfWorkbook != null) {
                xssfWorkbook.close();
            }
            clearStyleCache();
        }
    }

    public static void exportBoxSummaryWithMerge(String templatePath, Map<String, Map<String, Object>> dataMap,
                                           String outputFilename,
                                           HttpServletResponse response) throws Exception {
        byte[] templateBytes = readTemplateToByteArray(templatePath);

        try (InputStream is = new ByteArrayInputStream(templateBytes);
             XSSFWorkbook xssfWorkbook = (XSSFWorkbook) WorkbookFactory.create(is)) {
            // 处理Sheet数据
            for (Map.Entry<String, Map<String, Object>> sheetEntry : dataMap.entrySet()) {
                String sheetName = sheetEntry.getKey();

                Map<String, Object> sheetData = sheetEntry.getValue();
                Sheet sheet = xssfWorkbook.getSheet(sheetName);
                if (sheet == null) {
                    continue;
                }

                // 提取表头
                List<String> headers = getHeaders(sheet, 0, 1, 0);

                // 写入数据
                List<Map<String, Object>> rowDataList = (List<Map<String, Object>>) sheetData.get("rows");
                if (rowDataList != null) {
                    for (int i = 0; i < rowDataList.size(); i++) {
                        Row row = sheet.getRow(i + 1);
                        if (row == null) {
                            row = sheet.createRow(i + 1);
                        }

                        Map<String, Object> rowData = rowDataList.get(i);
                        for (int j = 0; j < headers.size(); j++) {
                            Cell cell = row.createCell(j);
                            Object value = rowData.get(headers.get(j));
                            setCellValueWithBorder(cell, value, xssfWorkbook);
                        }
                    }

                    // 合并相同发车序号的单元格
                    mergeCellsByDepartSort(sheet, rowDataList, xssfWorkbook);
                }
            }
            // 写入响应
            response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
            response.setHeader("Content-Disposition", "attachment; filename=" +
                    URLEncoder.encode(outputFilename, StandardCharsets.UTF_8));
            xssfWorkbook.write(response.getOutputStream());
        } finally {
            clearStyleCache();
        }
    }

    // ------------------- 辅助方法 -------------------

    /**
     * 根据发车序号合并单元格
     * @param sheet Excel工作表
     * @param rowDataList 数据列表
     * @param workbook 工作簿对象
     */
    private static void mergeCellsByDepartSort(Sheet sheet, List<Map<String, Object>> rowDataList, Workbook workbook) {
        if (rowDataList == null || rowDataList.size() <= 1) {
            return;
        }

        Integer currentDepartSort = null;
        int startRow = -1;

        // 遍历数据行，识别需要合并的区间
        for (int i = 0; i < rowDataList.size(); i++) {
            Map<String, Object> rowData = rowDataList.get(i);
            Integer departSort = (Integer) rowData.get("发车序号");

            if (departSort != null) {
                if (!departSort.equals(currentDepartSort)) {
                    // 发车序号发生变化，处理上一个区间的合并
                    if (startRow != -1 && i > startRow) {
                        // 只有当区间包含多个行时才进行合并（至少2行）
                        if (i - startRow > 1) {
                            // 合并发车序号列（第1列，索引0）
                            CellRangeAddress departSortRange = new CellRangeAddress(startRow + 1, i, 0, 0);
                            sheet.addMergedRegion(departSortRange);
                            setMergedCellStyle(sheet, departSortRange, workbook);

                            // 合并汇总盒数列（第5列，索引4）
                            CellRangeAddress boxNumRange = new CellRangeAddress(startRow + 1, i, 4, 4);
                            sheet.addMergedRegion(boxNumRange);
                            setMergedCellStyle(sheet, boxNumRange, workbook);

                            // 合并汇总净重量列（第7列，索引6）
                            CellRangeAddress weightRange = new CellRangeAddress(startRow + 1, i, 6, 6);
                            sheet.addMergedRegion(weightRange);
                            setMergedCellStyle(sheet, weightRange, workbook);
                        }
                    }

                    // 更新当前发车序号和起始行
                    currentDepartSort = departSort;
                    startRow = i;
                }
            }
        }

        // 处理最后一个区间的合并
        if (startRow != -1 && rowDataList.size() > startRow + 1) {
            // 只有当区间包含多个行时才进行合并（至少2行）
            if (rowDataList.size() - startRow > 1) {
                // 合并发车序号列（第1列，索引0）
                CellRangeAddress departSortRange = new CellRangeAddress(startRow + 1, rowDataList.size(), 0, 0);
                sheet.addMergedRegion(departSortRange);
                setMergedCellStyle(sheet, departSortRange, workbook);

                // 合并汇总盒数列（第5列，索引4）
                CellRangeAddress boxNumRange = new CellRangeAddress(startRow + 1, rowDataList.size(), 4, 4);
                sheet.addMergedRegion(boxNumRange);
                setMergedCellStyle(sheet, boxNumRange, workbook);

                // 合并汇总净重量列（第7列，索引6）
                CellRangeAddress weightRange = new CellRangeAddress(startRow + 1, rowDataList.size(), 6, 6);
                sheet.addMergedRegion(weightRange);
                setMergedCellStyle(sheet, weightRange, workbook);
            }
        }
    }

    /**
     * 为合并区域设置居中样式
     * @param sheet 工作表
     * @param range 合并区域
     * @param workbook 工作簿
     */
    private static void setMergedCellStyle(Sheet sheet, CellRangeAddress range, Workbook workbook) {
        // 获取合并区域左上角的单元格
        Row row = sheet.getRow(range.getFirstRow());
        if (row == null) {
            row = sheet.createRow(range.getFirstRow());
        }

        Cell cell = row.getCell(range.getFirstColumn());
        if (cell == null) {
            cell = row.createCell(range.getFirstColumn());
        }

        // 设置居中对齐样式
        CellStyle centerStyle = getOrCreateCenterCellStyle(workbook);
        cell.setCellStyle(centerStyle);
    }

    /**
     * 获取或创建居中对齐带边框的单元格样式
     * @param workbook 工作簿
     * @return 居中对齐带边框的单元格样式
     */
    private static CellStyle getOrCreateCenterCellStyle(Workbook workbook) {
        String key = "bordered_center";
        if (STYLE_CACHE.containsKey(key)) {
            return STYLE_CACHE.get(key);
        }

        CellStyle style = workbook.createCellStyle();
        // 设置边框
        style.setBorderTop(BorderStyle.THIN);
        style.setBorderBottom(BorderStyle.THIN);
        style.setBorderLeft(BorderStyle.THIN);
        style.setBorderRight(BorderStyle.THIN);

        short black = IndexedColors.BLACK.getIndex();
        style.setTopBorderColor(black);
        style.setBottomBorderColor(black);
        style.setLeftBorderColor(black);
        style.setRightBorderColor(black);

        // 设置居中对齐
        style.setVerticalAlignment(VerticalAlignment.CENTER);

        STYLE_CACHE.put(key, style);
        return style;
    }

    /**
     * 设置单元格值并加边框和居中对齐
     */
    private static void setCellValueWithBorderAndCenter(Cell cell, Object value, Workbook workbook) {
        setCellValue(cell, value);
        CellStyle style = getOrCreateCenterCellStyle(workbook);
        cell.setCellStyle(style);
    }
    public static List<List<String>> getComplexHeaders(Sheet sheet, int headerRowNum, int headerRowCount) {
        List<List<String>> headers = new ArrayList<>();
        for (int i = 0; i < headerRowCount; i++) {
            Row row = sheet.getRow(headerRowNum + i);
            List<String> rowHeaders = new ArrayList<>();
            for (Cell cell : row) {
                rowHeaders.add(getCellValue(cell).toString());
            }
            headers.add(rowHeaders);
        }
        return headers;
    }

    public static List<String> getHeaders(Sheet sheet, int headerRowNum, int headerRowCount, int startColNum) {
        Row row = sheet.getRow(headerRowNum + headerRowCount - 1);
        List<String> rowHeaders = new ArrayList<>();
        for (int i = startColNum; i < row.getLastCellNum(); i++) {
            Cell cell = row.getCell(i);
            rowHeaders.add(getCellValue(cell).toString());
        }
        return rowHeaders;
    }

    public static List<String> getHeaders(Sheet sheet) {
        Row row = sheet.getRow(2);
        List<String> rowHeaders = new ArrayList<>();
        for (int i = 0; i < 15; i++) {
            if (i == 1 || i== 12 ){
                rowHeaders.add("");
            }else {
                Cell cell = row.getCell(i);
                rowHeaders.add(getCellValue(cell).toString());
            }
        }
        return rowHeaders;
    }

    public static List<String> flattenHeaders(List<List<String>> complexHeaders) {
        List<String> flattenedHeaders = new ArrayList<>();
        List<String> firstRow = complexHeaders.get(0);
        List<String> secondRow = complexHeaders.size() > 1 ? complexHeaders.get(1) : new ArrayList<>();

        for (int i = 0; i < firstRow.size(); i++) {
            String header1 = firstRow.get(i);
            String header2 = i < secondRow.size() ? secondRow.get(i) : "";
            if (!header2.isEmpty() && !header1.equals(header2)) {
                flattenedHeaders.add(header1 + "-" + header2);
            } else {
                flattenedHeaders.add(header1);
            }
        }
        return flattenedHeaders;
    }

    private static void replacePlaceholders(Sheet sheet, Map<String, Object> data) {
        for (Row row : sheet) {
            for (Cell cell : row) {
                if (cell.getCellType() == CellType.STRING) {
                    String original = cell.getStringCellValue();
                    if (original.contains("{{") && original.contains("}}")) {
                        String key = original.replaceAll(".*\\{\\{(.*?)}}.*", "$1");
                        Object value = data.get(key);
                        if (value != null) {
                            cell.setCellValue(value.toString());
                        }
                    }
                }
            }
        }
    }

    /**
     * 设置单元格值并加边框
     */
    private static void setCellValueWithBorder(Cell cell, Object value, Workbook workbook) {
        setCellValue(cell, value);
        CellStyle style = getOrCreateCellStyle(workbook, "bordered");
        cell.setCellStyle(style);
    }

    /**
     * 创建带边框的样式
     */
    private static CellStyle createCellStyleWithBorder(Workbook workbook) {
        CellStyle style = workbook.createCellStyle();
        style.setBorderTop(BorderStyle.THIN);
        style.setBorderBottom(BorderStyle.THIN);
        style.setBorderLeft(BorderStyle.THIN);
        style.setBorderRight(BorderStyle.THIN);

        short black = IndexedColors.BLACK.getIndex();
        if (workbook instanceof XSSFWorkbook) {
            style.setTopBorderColor(black);
            style.setBottomBorderColor(black);
            style.setLeftBorderColor(black);
            style.setRightBorderColor(black);
        }
        return style;
    }

    /**
     * 根据 key 获取或创建样式
     */
    public static CellStyle getOrCreateCellStyle(Workbook workbook, String key) {
        if (STYLE_CACHE.containsKey(key)) {
            return STYLE_CACHE.get(key);
        }

        CellStyle style = createCellStyleWithBorder(workbook);
        STYLE_CACHE.put(key, style);
        return style;
    }

    /**
     * 清理样式缓存
     */
    public static void clearStyleCache() {
        STYLE_CACHE.clear();
    }

    /**
     * 设置单元格值
     */
    private static void setCellValue(Cell cell, Object value) {
        if (value == null) {
            cell.setCellValue("");
        } else if (value instanceof String) {
            cell.setCellValue((String) value);
        } else if (value instanceof BigDecimal) {
            cell.setCellValue(((BigDecimal) value).doubleValue());
        } else if (value instanceof Number) {
            cell.setCellValue(((Number) value).doubleValue());
        } else if (value instanceof Boolean) {
            cell.setCellValue((Boolean) value);
        } else {
            cell.setCellValue(value.toString());
        }
    }

}
