package cn.iocoder.yudao.module.pss.service.deliveryplatform;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.module.pss.controller.admin.deliveryplatform.vo.*;
import cn.iocoder.yudao.module.pss.dal.dataobject.deliveryplan.DeliveryPlanDO;
import cn.iocoder.yudao.module.pss.dal.dataobject.deliveryplandetail.DeliveryPlanDetailDO;
import cn.iocoder.yudao.module.pss.dal.dataobject.deliveryplatform.DeliveryPlatformDO;
import cn.iocoder.yudao.module.pss.dal.mysql.deliveryplan.DeliveryPlanMapper;
import cn.iocoder.yudao.module.pss.dal.mysql.deliveryplandetail.DeliveryPlanDetailMapper;
import cn.iocoder.yudao.module.pss.dal.mysql.deliveryplatform.DeliveryPlatformMapper;
import cn.iocoder.yudao.module.pss.enums.DeliveryPlanDetailTypeEnum;
import cn.iocoder.yudao.module.pss.enums.DeliveryPlanStateEnum;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.apache.poi.hssf.usermodel.*;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.ss.util.CellRangeAddress;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.io.IOException;
import java.time.LocalTime;
import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.pss.constants.ErrorCodeConstants.*;
import static cn.iocoder.yudao.module.pss.constants.PssConstants.*;

/**
 * 物流车月台时间 Service 实现类
 *
 * @author 超级管理员
 */
@Service
@Validated
@Slf4j
public class DeliveryPlatformServiceImpl implements DeliveryPlatformService {

    @Resource
    private DeliveryPlatformMapper deliveryPlatformMapper;
    @Resource
    private DeliveryPlanDetailMapper deliveryPlanDetailMapper;
    @Resource
    private DeliveryPlanMapper deliveryPlanMapper;


    @Override
    public Integer createDeliveryPlatform(DeliveryPlatformSaveReqVO createReqVO) {
        // 插入
        DeliveryPlatformDO deliveryPlatform = BeanUtils.toBean(createReqVO, DeliveryPlatformDO.class);
        deliveryPlatformMapper.insert(deliveryPlatform);
        // 返回
        return deliveryPlatform.getId();
    }

    @Override
    public void updateDeliveryPlatform(DeliveryPlatformSaveReqVO updateReqVO) {
        // 校验存在
        validateDeliveryPlatformExists(updateReqVO.getId());
        // 更新
        DeliveryPlatformDO updateObj = BeanUtils.toBean(updateReqVO, DeliveryPlatformDO.class);
        deliveryPlatformMapper.updateById(updateObj);
    }

    @Override
    public void deleteDeliveryPlatform(Integer id) {
        // 校验存在
        validateDeliveryPlatformExists(id);
        // 删除
        deliveryPlatformMapper.deleteById(id);
    }

    private void validateDeliveryPlatformExists(Integer id) {
        if (deliveryPlatformMapper.selectById(id) == null) {
            throw exception(DELIVERY_PLATFORM_NOT_EXISTS);
        }
    }

    @Override
    public DeliveryPlatformListRespVO getDeliveryPlatform() {
        // 第一次进来初始化月台车时间表,设置默认时间
        DeliveryPlatformDO deliveryPlatformDO = initDeliveryPlatForm();
        // 查询当前已生效计划
        List<DeliveryPlanDO> deliveryPlans = deliveryPlanMapper.selectList(new LambdaQueryWrapper<DeliveryPlanDO>()
                .eq(DeliveryPlanDO::getState, DeliveryPlanStateEnum.MORNING_MATCH.getType()));
        if (CollUtil.isEmpty(deliveryPlans)) {
            throw exception(DELIVERY_PLAT_NOT_EXISTS);
        }
        DeliveryPlanDO deliveryPlan = deliveryPlans.get(0);
        // 查询已生效计划中所有线路详情
        List<DeliveryPlanDetailDO> deliveryPlanDetails = deliveryPlanDetailMapper.selectList(new LambdaQueryWrapper<DeliveryPlanDetailDO>()
                .eq(DeliveryPlanDetailDO::getDeliveryPlanId, deliveryPlan.getId())
                .orderByAsc(DeliveryPlanDetailDO::getDepartSort, DeliveryPlanDetailDO::getBranchLine, DeliveryPlanDetailDO::getDeliveryNo));
        if (CollUtil.isEmpty(deliveryPlanDetails)) {
            throw exception(DELIVERY_PLAT_INFO_NOT_EXISTS);
        }
        DeliveryPlatformListRespVO result = new DeliveryPlatformListRespVO();
        result.setId(deliveryPlatformDO.getId());
        // key:(早中晚)类型 value: key(发车序号) value 详情信息
        Map<Integer, Map<Integer, List<DeliveryPlanDetailDO>>> detailsMap = deliveryPlanDetails.stream().collect(Collectors.groupingBy(DeliveryPlanDetailDO::getType, Collectors.groupingBy(DeliveryPlanDetailDO::getDepartSort)));
        // 没有数据也要展示时间
        fillDetailMap(detailsMap);
        for (Map.Entry<Integer, Map<Integer, List<DeliveryPlanDetailDO>>> entry : detailsMap.entrySet()) {
            // 生成月台车时间表
            fillInitDetailTime(entry.getKey(), deliveryPlatformDO, result, entry.getValue());
        }
        return result;
    }

    private void fillDetailMap(Map<Integer, Map<Integer, List<DeliveryPlanDetailDO>>> detailsMap) {
        if (CollUtil.isEmpty(detailsMap)) {
            detailsMap = new HashMap<>();
            detailsMap.put(DeliveryPlanDetailTypeEnum.MORNING_MATCH.getType(), new HashMap<>());
            detailsMap.put(DeliveryPlanDetailTypeEnum.EARLY_MATCH.getType(), new HashMap<>());
            detailsMap.put(DeliveryPlanDetailTypeEnum.NOON_MATCH.getType(), new HashMap<>());
        } else if (detailsMap.size() < 3) {
            if (!detailsMap.containsKey(DeliveryPlanDetailTypeEnum.MORNING_MATCH.getType())) {
                detailsMap.put(DeliveryPlanDetailTypeEnum.MORNING_MATCH.getType(), new HashMap<>());
            }
            if (!detailsMap.containsKey(DeliveryPlanDetailTypeEnum.EARLY_MATCH.getType())) {
                detailsMap.put(DeliveryPlanDetailTypeEnum.EARLY_MATCH.getType(), new HashMap<>());
            }
            if (!detailsMap.containsKey(DeliveryPlanDetailTypeEnum.NOON_MATCH.getType())) {
                detailsMap.put(DeliveryPlanDetailTypeEnum.NOON_MATCH.getType(), new HashMap<>());
            }
        }
    }

    private List<String> fixTimeInfo(DeliveryPlatformDO deliveryPlatformDO, Map<Integer, List<DeliveryPlanDetailDO>> map, Integer type) {
        DeliveryPlanDetailTypeEnum typeEnum = DeliveryPlanDetailTypeEnum.getEnum(type);
        List<String> timeList = null;
        if (typeEnum.getType().equals(DeliveryPlanDetailTypeEnum.MORNING_MATCH.getType())) {
            timeList = new ArrayList<>(Stream.of(deliveryPlatformDO.getMorningTime().split(",")).toList());
        } else if (typeEnum.getType().equals(DeliveryPlanDetailTypeEnum.EARLY_MATCH.getType())) {
            timeList = new ArrayList<>(Stream.of(deliveryPlatformDO.getEarlyTime().split(",")).toList());
        } else {
            timeList = new ArrayList<>(Stream.of(deliveryPlatformDO.getNoonTime().split(",")).toList());
        }
        // 时间模块个数
        int initTimeSize = timeList.size();
        // 数据排序个数
        int timeSize = (int) Math.ceil((double) map.size() / typeEnum.getInterval());
        // 如果数据多余时间，那么填补时间
        if (timeSize > initTimeSize) {
            // 需要增加几次扩容时间
            int dif = timeSize - initTimeSize;
            LocalTime oldTime = LocalTime.parse(timeList.get(initTimeSize - 1));
            for (int i = 0; i < dif; i++) {
                timeList.add(oldTime.plusMinutes(typeEnum.getTimeInterval()).toString());
            }
        } else if (timeSize != 0 && timeSize < initTimeSize) {
            timeList = timeList.subList(0, timeSize);
        }
        return timeList;
    }

    /**
     * 没有物流数据，只展示时间
     */
    private void fillInitDetailTime(Integer type, DeliveryPlatformDO deliveryPlatformDO, DeliveryPlatformListRespVO result, Map<Integer, List<DeliveryPlanDetailDO>> map) {
        if (DeliveryPlanDetailTypeEnum.MORNING_MATCH.getType().equals(type)) {
            List<String> timeList = fixTimeInfo(deliveryPlatformDO, map, type);
            result.setMorningInfoList(getPlatformInfoTimeList(timeList, map));
        } else if (DeliveryPlanDetailTypeEnum.EARLY_MATCH.getType().equals(type)) {
            List<String> timeList = fixTimeInfo(deliveryPlatformDO, map, type);
            result.setEarlyInfoList(getPlatformInfoTimeList(timeList, map));
        } else if (DeliveryPlanDetailTypeEnum.NOON_MATCH.getType().equals(type)) {
            List<String> timeList = fixTimeInfo(deliveryPlatformDO, map, type);
            result.setNoonInfoList(getPlatformInfoTimeList(timeList, map));
        }
    }


    private DeliveryPlatformInfoRespVO getPlatformInfoTimeList(List<String> timeList, Map<Integer, List<DeliveryPlanDetailDO>> map) {
        DeliveryPlatformInfoRespVO result = new DeliveryPlatformInfoRespVO();
        result.setTime(timeList);
        if (CollUtil.isEmpty(map)) {
            return result;
        }
        List<DeliveryPlatformDetailRespVO> respList = new ArrayList<>();
        for (Integer key : map.keySet()) {
            DeliveryPlanDetailDO detailDO = map.get(key).get(0);
            DeliveryPlatformDetailRespVO detailRespVO = new DeliveryPlatformDetailRespVO();
            detailRespVO.setSort(detailDO.getDepartSort());
            detailRespVO.setStoreName(detailDO.getStoreName());
            respList.add(detailRespVO);
        }
        respList = respList.stream().sorted(Comparator.comparing(DeliveryPlatformDetailRespVO::getSort)).toList();
        result.setInfo(respList);
        return result;
    }

    /**
     * 初始化月台表
     *
     * @return deliveryPlatformDO
     */
    private DeliveryPlatformDO initDeliveryPlatForm() {
        DeliveryPlatformDO deliveryPlatformDO;
        List<DeliveryPlatformDO> deliveryPlatformList = deliveryPlatformMapper.selectList(new LambdaQueryWrapper<DeliveryPlatformDO>().orderByDesc(DeliveryPlatformDO::getCreateTime));
        if (CollUtil.isEmpty(deliveryPlatformList)) {
            deliveryPlatformDO = new DeliveryPlatformDO();
            deliveryPlatformDO.setEarlyTime(EARLY_TIME);
            deliveryPlatformDO.setMorningTime(MORNING_TIME);
            deliveryPlatformDO.setNoonTime(NOON_TIME);
            deliveryPlatformMapper.insert(deliveryPlatformDO);
        } else {
            deliveryPlatformDO = deliveryPlatformList.get(0);
        }
        return deliveryPlatformDO;
    }

    @Override
    public void exprotDeliveryPlatForm(DeliveryPlatformListRespVO respVO, HttpServletResponse response) {
        DeliveryPlatformExcelRespVO vo = transDeliveryExport(respVO);
        // 导出excel
        exprotDeliveryPlatForm(vo, response);
    }

    public void exprotDeliveryPlatForm(DeliveryPlatformExcelRespVO vo, HttpServletResponse response) {
        HSSFWorkbook workbook = null;
        try {
            // 1. 创建工作簿
            workbook = new HSSFWorkbook();
            HSSFSheet sheet = workbook.createSheet("物流车月台时间表");
            fillSheetStyle(sheet);

            // 填充数据
            LinkedHashMap<Integer, List<DeliveryPlatformRespVO>> dataList = new LinkedHashMap<>();
            dataList.put(DeliveryPlanDetailTypeEnum.MORNING_MATCH.getType(), vo.getMorningInfoList());
            dataList.put(DeliveryPlanDetailTypeEnum.EARLY_MATCH.getType(), vo.getEarlyInfoList());
            dataList.put(DeliveryPlanDetailTypeEnum.NOON_MATCH.getType(), vo.getNoonInfoList());

            int rowTitleNum = 0;
            for (Integer key : dataList.keySet()) {
                int sort = 1;
                // 填充每个模块类型的标题
                fillTitleInfo(sheet, rowTitleNum, DeliveryPlanDetailTypeEnum.getEnum(key), workbook);

                List<DeliveryPlatformRespVO> data = dataList.get(key);
                int dataSize = data.size();
                // 填充值
                for (int i = 0; i < dataSize; i++) {
                    CellStyle cellStyle = getCellStyle(workbook, false);
                    DeliveryPlatformRespVO deliveryPlatformRespVO = data.get(i);
                    String time = deliveryPlatformRespVO.getTime();
                    // 开始填充数据
                    HSSFRow row = sheet.createRow(rowTitleNum + 2 + i);
                    row.setHeightInPoints((short) 28);
                    // 填充序号
                    HSSFCell cell0 = row.createCell((short) 0);
                    cell0.setCellValue(sort++);
                    cell0.setCellStyle(cellStyle);
                    // 填充时间
                    HSSFCell cell1 = row.createCell((short) 1);
                    cell1.setCellValue(time);
                    cell1.setCellStyle(cellStyle);
                    if (CollUtil.isNotEmpty(deliveryPlatformRespVO.getInfo())) {
                        int tempNum = 2;
                        List<DeliveryPlatformDetailRespVO> infoList = deliveryPlatformRespVO.getInfo();
                        // 填充物流
                        for (DeliveryPlatformDetailRespVO info : infoList) {
                            if (StrUtil.isNotEmpty(info.getStoreName())) {
                                HSSFCell cell2 = row.createCell((short) tempNum++);
                                cell2.setCellValue(info.getStoreName() + "(" + info.getSort() + ")");
                                cell2.setCellStyle(cellStyle);
                            }
                        }
                    }
                }
                // 下一个标题开始序号（2是最开始2行）
                rowTitleNum = rowTitleNum + dataSize + 2;
            }
            // ==== 6. 写入文件 ====
            workbook.write(response.getOutputStream());
        } catch (Exception e) {
            log.error("物流月台时间导出异常", e);
            throw exception(DELIVERY_PLAT_EXPORT_ERROR);
        } finally {
            if (workbook != null) {
                try {
                    workbook.close();
                } catch (IOException e) {
                    log.error("物流月台时间导出异常", e);
                }
            }
        }
    }

    private static void fillSheetStyle(HSSFSheet sheet) {
        sheet.setColumnWidth(0, 10 * 256);
        sheet.setColumnWidth(1, 15 * 256);
        for (int i = 2; i < 8; i++) {
            sheet.setColumnWidth(i, 25 * 256);
        }
    }


    private void fillTitleInfo(HSSFSheet sheet, int rowTitleNum, DeliveryPlanDetailTypeEnum typeEnum, HSSFWorkbook workbook) {
        HSSFRow titleRow = sheet.createRow(rowTitleNum);
        // 设置行高
        titleRow.setHeightInPoints((short) 28);
        HSSFCell titleCell = titleRow.createCell(0);
        titleCell.setCellValue(typeEnum.getExprtName());
        CellStyle titleStyle = workbook.createCellStyle();
        // 水平居中
        titleStyle.setAlignment(HorizontalAlignment.CENTER);
        titleStyle.setVerticalAlignment(VerticalAlignment.CENTER);
        // 绿色背景
        titleStyle.setFillForegroundColor(IndexedColors.GREEN.getIndex());
        titleStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);
        HSSFFont font = workbook.createFont();
        // 加黑
        font.setBold(true);
        // 字体大小
        font.setFontHeightInPoints((short) 16);
        titleStyle.setFont(font);
        titleCell.setCellStyle(titleStyle);
        // 合并单元格
        sheet.addMergedRegion(new CellRangeAddress(rowTitleNum, rowTitleNum, 0, 7));


        // 标题下一行
        HSSFRow row2 = sheet.createRow(rowTitleNum + 1);
        row2.setHeightInPoints((short) 28);
        //创建行中的列，并赋值
        HSSFCell cellfirst = row2.createCell((short) 0);
        cellfirst.setCellValue("序号");
        cellfirst.setCellStyle(getCellStyle(workbook, true));
        HSSFCell cellsecond = row2.createCell((short) 1);
        cellsecond.setCellValue("时间");
        cellsecond.setCellStyle(getCellStyle(workbook, true));
        HSSFCell cellthrid = row2.createCell((short) 2);
        cellthrid.setCellValue("代表门店（发车顺序号）");
        sheet.addMergedRegion(new CellRangeAddress(rowTitleNum + 1, rowTitleNum + 1, 2, 7));
        cellthrid.setCellStyle(getCellStyle(workbook, true));
    }

    /**
     * 正文字体、颜色、宽度
     */
    private CellStyle getCellStyle(HSSFWorkbook workbook, boolean title) {
        CellStyle titleStyle = workbook.createCellStyle();
        // 水平居中
        titleStyle.setAlignment(HorizontalAlignment.CENTER);
        titleStyle.setVerticalAlignment(VerticalAlignment.CENTER);

        HSSFFont font = workbook.createFont();
        // 加黑
        font.setBold(true);
        // 变大
        font.setFontHeightInPoints((short) 14);
        if (title) {
            titleStyle.setFont(font);
        }
        return titleStyle;
    }


    /**
     * 格式转换
     *
     * @return result
     */
    public DeliveryPlatformExcelRespVO transDeliveryExport(DeliveryPlatformListRespVO respVO) {
        DeliveryPlatformExcelRespVO result = new DeliveryPlatformExcelRespVO();
        result.setEarlyInfoList(transExportDeliveryPlatform(respVO.getEarlyInfoList(), DeliveryPlanDetailTypeEnum.EARLY_MATCH));
        result.setMorningInfoList(transExportDeliveryPlatform(respVO.getMorningInfoList(), DeliveryPlanDetailTypeEnum.MORNING_MATCH));
        result.setNoonInfoList(transExportDeliveryPlatform(respVO.getNoonInfoList(), DeliveryPlanDetailTypeEnum.NOON_MATCH));
        return result;
    }


    private List<DeliveryPlatformRespVO> transExportDeliveryPlatform(DeliveryPlatformInfoRespVO infolist, DeliveryPlanDetailTypeEnum typeEnum) {
        List<DeliveryPlatformDetailRespVO> infos = infolist.getInfo();
        List<String> times = infolist.getTime();
        List<DeliveryPlatformRespVO> resultList = new ArrayList<>();
        for (int i = 0; i < times.size(); i++) {
            DeliveryPlatformRespVO vo = new DeliveryPlatformRespVO();
            vo.setTime(times.get(i));
            if (CollUtil.isEmpty(infos)) {
                resultList.add(vo);
                break;
            }
            // 计算当前时间点对应的 info 范围（每 i 个一组）
            int startIndex = i * typeEnum.getInterval();
            int endIndex = Math.min(startIndex + typeEnum.getInterval(), infos.size());

            List<DeliveryPlatformDetailRespVO> currentInfo = new ArrayList<>();
            if (startIndex < infos.size()) {
                currentInfo = infos.subList(startIndex, endIndex);
            }

            vo.setInfo(currentInfo);
            resultList.add(vo);
        }
        return resultList;
    }


}