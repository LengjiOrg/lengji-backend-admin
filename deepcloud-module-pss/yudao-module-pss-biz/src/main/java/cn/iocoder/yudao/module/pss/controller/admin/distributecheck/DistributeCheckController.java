package cn.iocoder.yudao.module.pss.controller.admin.distributecheck;

import cn.hutool.core.collection.CollUtil;
import cn.iocoder.yudao.framework.apilog.core.annotation.ApiAccessLog;
import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.excel.core.util.ExcelUtils;
import cn.iocoder.yudao.module.pss.controller.admin.distributecheck.vo.*;
import cn.iocoder.yudao.module.pss.enums.DeliveryTypeEnum;
import cn.iocoder.yudao.module.pss.service.distributecheck.DistributeCheckService;
import cn.iocoder.yudao.module.pss.utils.CommonUtils;
import cn.iocoder.yudao.module.pss.utils.ExcelExporter;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.method.annotation.StreamingResponseBody;

import java.io.IOException;
import java.math.BigDecimal;
import java.util.*;
import java.util.stream.Collectors;

import static cn.iocoder.yudao.framework.apilog.core.enums.OperateTypeEnum.*;
import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;
import static cn.iocoder.yudao.module.pss.constants.ErrorCodeConstants.DISTRIBUTE_RESULT_EXPORT_FAILED;

/**
 * @author Administrator
 */
@Tag(name = "管理后台 - 分拣与复核差异")
@RestController
@RequestMapping("/pss/distribute-check")
@Validated
@Slf4j
public class DistributeCheckController {

    @Resource
    private DistributeCheckService distributeCheckService;

    @GetMapping("/list")
    @Operation(summary = "查询分拣与复核差异列表")
    @PreAuthorize("@ss.hasPermission('pss:distribute-check:query')")
    public CommonResult<List<DistributeCheckRespVO>> getDistributeCheckList(DistributeCheckReqVO reqVO) {
        List<DistributeCheckRespVO> result = distributeCheckService.getDistributeCheckList(reqVO);
        return success(result);
    }

    @GetMapping("/get")
    @Operation(summary = "获得分拣与复核差异明细")
    @PreAuthorize("@ss.hasPermission('pss:distribute-check:query')")
    public CommonResult<List<DistributeCheckRespVO>> getDistributeCheckDetails(DistributeCheckReqVO reqVO) {
        List<DistributeCheckRespVO> result = distributeCheckService.getDistributeCheckDetails(reqVO);
        return success(result);
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出分拣与复核差异 Excel")
    @PreAuthorize("@ss.hasPermission('pss:distribute-check:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportDistributeCheckExcel(DistributeCheckReqVO reqVO, HttpServletResponse response) {
        try {
            log.info("开始导出分拣与复核差异 Excel，请求参数：{}", reqVO);
            List<DistributeCheckRespVO> result = distributeCheckService.getDistributeCheckList(reqVO);
            if (CollUtil.isEmpty(result)) {
                return;
            }
            Map<String, Map<String, Object>> dataMap = new HashMap<>();
            Map<String, Object> dataSheet = new HashMap<>();
            dataSheet.put("resultDate", reqVO.getResultDate());
            dataSheet.put("totalCarWeight", result.stream().map(DistributeCheckRespVO::getCarWeight).filter(Objects::nonNull).reduce(BigDecimal.ZERO, BigDecimal::add));
            dataSheet.put("totalBoxWeight", result.stream().map(DistributeCheckRespVO::getBoxWeight).filter(Objects::nonNull).reduce(BigDecimal.ZERO, BigDecimal::add));
            dataSheet.put("totalBoxPiecesQty", result.stream().map(DistributeCheckRespVO::getBoxPiecesQty).filter(Objects::nonNull).reduce(BigDecimal.ZERO, BigDecimal::add));
            dataSheet.put("totalNetWeight", result.stream().map(DistributeCheckRespVO::getNetWeight).filter(Objects::nonNull).reduce(BigDecimal.ZERO, BigDecimal::add));
            dataSheet.put("totalSingleProductWeight", result.stream().map(DistributeCheckRespVO::getSingleProductWeight).filter(Objects::nonNull).reduce(BigDecimal.ZERO, BigDecimal::add));
            dataSheet.put("totalWeightDiff", result.stream().map(DistributeCheckRespVO::getWeightDiff).filter(Objects::nonNull).reduce(BigDecimal.ZERO, BigDecimal::add));
            dataSheet.put("rows", CommonUtils.convertToMapListWithSchemaDescription(result));
            dataMap.put("分拣与复核差异", dataSheet);

            String templatePath = "/templates/分拣与复核差异.xlsx";
            Map<String, Integer> headerRowMap = new HashMap<>();
            headerRowMap.put("分拣与复核差异", 2);

            Map<String, Integer> headerRowCountMap = new HashMap<>();
            headerRowCountMap.put("分拣与复核差异", 1);

            Map<String, Integer> startRowMap = new HashMap<>();
            startRowMap.put("分拣与复核差异", 4);

            Map<String, Integer> startColMap = new HashMap<>();
            startColMap.put("分拣与复核差异", 0);

            ExcelExporter.exportExcelWithStartRowAndCol(
                    templatePath,
                    dataMap,
                    headerRowMap,
                    headerRowCountMap,
                    startRowMap,
                    startColMap,
                    "分拣与复核差异",
                    "分拣与复核差异.xlsx",
                    response
            );
            log.info("分拣与复核差异 Excel 导出完成");
        } catch (Exception e) {
            log.error("导出分拣与复核差异 Excel 异常", e);
            throw exception(DISTRIBUTE_RESULT_EXPORT_FAILED);
        }
    }

    @PostMapping("/queryDistributeResultDiff")
    @Operation(summary = "查询配送计划与分拣差异")
    @PreAuthorize("@ss.hasPermission('pss:distribute-check:queryDistributeResultDiff')")
    @ApiAccessLog(operateType = GET)
    public ResponseEntity<StreamingResponseBody> queryDistributeResultDiff(@Valid @RequestBody DistributeResultDiffReqVO reqVO) {
        return ResponseEntity.ok()
                .contentType(MediaType.APPLICATION_JSON)
                .body(outputStream -> {
                    List<DistributeResultDiffRespVO> data = distributeCheckService.queryDistributeResultDiff(reqVO);
                    CommonResult<List<DistributeResultDiffRespVO>> result = CommonResult.success(data);

                    try (JsonGenerator generator = new ObjectMapper().getFactory().createGenerator(outputStream)) {
                        generator.writeObject(result);
                    }
                });
    }

    @GetMapping("/export-result-diff-excel")
    @Operation(summary = "导出配送计划与分拣差异 Excel")
    @PreAuthorize("@ss.hasPermission('pss:distribute-check:export-result-diff-excel')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportDistributeResultDiffExcel(@Valid DistributeResultDiffReqVO reqVO, HttpServletResponse response) {
        try {
            log.info("开始导出配送计划与分拣差异 Excel，请求参数：{}", reqVO);
            List<DistributeResultDiffRespVO> result = distributeCheckService.queryDistributeResultDiff(reqVO);
            List<String> storeCodeList = result.stream().sorted(Comparator.comparing(DistributeResultDiffRespVO::getStoreCode)).map(DistributeResultDiffRespVO::getStoreCode).distinct().toList();
            List<String> storeNameList = result.stream().sorted(Comparator.comparing(DistributeResultDiffRespVO::getStoreCode)).map(DistributeResultDiffRespVO::getStoreName).distinct().toList();
            List<String> productCodeList = result.stream().sorted(Comparator.comparing(DistributeResultDiffRespVO::getProductCode)).map(DistributeResultDiffRespVO::getProductCode).distinct().toList();
            List<String> productNameList = result.stream().sorted(Comparator.comparing(DistributeResultDiffRespVO::getProductCode)).map(DistributeResultDiffRespVO::getProductName).distinct().toList();
            Map<String, BigDecimal> diffMap = result.stream().collect(Collectors.toMap(item -> item.getProductCode() + item.getStoreCode(), DistributeResultDiffRespVO::getQuantityDiff));
            List<List<String>> dataList = new ArrayList<>();
            for (int i = 0; i < storeCodeList.size() + 2; i++) {
                if (i == 0) {
                    dataList.add(productCodeList);
                    continue;
                }
                if (i == 1) {
                    dataList.add(productNameList);
                    continue;
                }
                List<String> list = new ArrayList<>();
                list.add(storeCodeList.get(i - 2));
                list.add(storeNameList.get(i - 2));
                String storeCode = storeCodeList.get(i - 2);
                for (String productCode : productCodeList) {
                    list.add(diffMap.getOrDefault(productCode + storeCode, BigDecimal.ZERO).toString());
                }
                dataList.add(list);
            }
            Map<String, List<List<String>>> dataMap = new HashMap<>();
            dataMap.put("分拣差异", dataList);
            List<DistributeResultDiffRespVO> diffList = result.stream().filter(item -> item.getQuantityDiff().abs().compareTo(new BigDecimal("2")) >= 0)
                    .sorted(Comparator.comparing(DistributeResultDiffRespVO::getProductCode)
                            .thenComparing(DistributeResultDiffRespVO::getStoreCode)).toList();
            List<List<String>> diffDataList = new ArrayList<>();
            for (int i = 0; i < 3; i++) {
                List<String> list = new ArrayList<>();
                for (DistributeResultDiffRespVO respVO : diffList) {
                    if (i == 0) {
                        list.add(respVO.getStoreName());
                    }
                    if (i == 1) {
                        list.add(respVO.getProductName());
                    }
                    if (i == 2) {
                        list.add(respVO.getQuantityDiff().toString());
                    }
                }
                diffDataList.add(list);
            }
            dataMap.put("分拣差异列表", diffDataList);
            String templatePath = "/templates/配送计划与分拣差异.xlsx";
            String outputFilename = "早晨配差异.xlsx";
            if (DeliveryTypeEnum.AFTERNOON.getState().equals(reqVO.getType())) {
                outputFilename = "午配差异.xlsx";
            }
            if (DeliveryTypeEnum.NINE.getState().equals(reqVO.getType())) {
                outputFilename = "九点配差异.xlsx";
            }
            ExcelExporter.exportDistributeResultDiffExcel(
                    reqVO.getType(),
                    templatePath,
                    dataMap,
                    outputFilename,
                    response
            );
            log.info("早晨配差异 Excel 导出完成");
        } catch (Exception e) {
            log.error("导出早晨配差异 Excel 异常", e);
            throw exception(DISTRIBUTE_RESULT_EXPORT_FAILED);
        }
    }

    @GetMapping("/getDistributeCheckInfo")
    @Operation(summary = "查询配送复核信息")
    @PreAuthorize("@ss.hasRole('scale')")
    @ApiAccessLog(operateType = GET)
    public CommonResult<List<DistributeCheckScaleInfoVO>> getDistributeCheckInfo(@RequestParam("resultDate") String resultDate) {
        List<DistributeCheckScaleInfoVO> result = distributeCheckService.getDistributeCheckInfo(resultDate);
        return success(result);
    }

    @PostMapping("/commitDistributeCheck")
    @Operation(summary = "提交配送复核结果")
    @PreAuthorize("@ss.hasRole('scale')")
    @ApiAccessLog(operateType = UPDATE)
    public CommonResult<Boolean> commitDistributeCheck(@Valid @RequestBody DistributeCheckScaleReqVO reqVO) {
        distributeCheckService.commitDistributeCheck(reqVO);
        return success(true);
    }

    @GetMapping("/getDistributeProductSummary")
    @Operation(summary = "每日配送数据汇总-按单品汇总")
    @PreAuthorize("@ss.hasPermission('pss:distribute-check:getDistributeProductSummary')")
    public CommonResult<PageResult<DistributeProductSummaryRespVO>> getDistributeProductSummary(@Valid DistributeSummaryReqVO reqVO) {
        PageResult<DistributeProductSummaryRespVO> result = distributeCheckService.getDistributeProductSummary(reqVO);
        return success(result);
    }

    @GetMapping("/getDistributeStoreSummary")
    @Operation(summary = "每日配送数据汇总-按门店汇总")
    @PreAuthorize("@ss.hasPermission('pss:distribute-check:getDistributeStoreSummary')")
    public CommonResult<PageResult<DistributeStoreSummaryRespVO>> getDistributeStoreSummary(@Valid DistributeSummaryReqVO reqVO) {
        PageResult<DistributeStoreSummaryRespVO> result = distributeCheckService.getDistributeStoreSummary(reqVO);
        return success(result);
    }

    @GetMapping("/export-product-excel")
    @Operation(summary = "导出每日配送数据汇总-按单品汇总 Excel")
    @PreAuthorize("@ss.hasPermission('pss:distribute-check:export-product-excel')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportDistributeProductSummary(@Valid DistributeSummaryReqVO reqVO, HttpServletResponse response) throws IOException {
        reqVO.setPageSize(Integer.MAX_VALUE);
        List<DistributeProductSummaryRespVO> list = distributeCheckService.getDistributeProductSummary(reqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "每日配送数据汇总-按单品汇总.xls", "数据", DistributeProductSummaryRespVO.class, list);
    }

    @GetMapping("/export-store-excel")
    @Operation(summary = "导出每日配送数据汇总-按门店汇总 Excel")
    @PreAuthorize("@ss.hasPermission('pss:distribute-check:export-store-excel')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportDistributeStoreSummary(@Valid DistributeSummaryReqVO reqVO, HttpServletResponse response) throws IOException {
        reqVO.setPageSize(Integer.MAX_VALUE);
        List<DistributeStoreSummaryRespVO> list = distributeCheckService.getDistributeStoreSummary(reqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "每日配送数据汇总-按门店汇总.xls", "数据", DistributeStoreSummaryRespVO.class, list);
    }

    @GetMapping("/getDistributeBoxSummary")
    @Operation(summary = "每日配送箱数合计")
    @PreAuthorize("@ss.hasPermission('pss:distribute-check:getDistributeBoxSummary')")
    public CommonResult<List<DistributeBoxSummaryRespVO>> getDistributeBoxSummary(@Valid DistributeSummaryReqVO reqVO) {
        List<DistributeBoxSummaryRespVO> result = distributeCheckService.getDistributeBoxSummary(reqVO);
        return success(result);
    }

    @GetMapping("/export-box-excel")
    @Operation(summary = "导出每日配送箱数合计 Excel")
    @PreAuthorize("@ss.hasPermission('pss:distribute-check:export-box-excel')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportDistributeBoxSummary(@Valid DistributeSummaryReqVO reqVO, HttpServletResponse response) {
        try {
            log.info("开始导出每日配送箱数合计 Excel，请求参数：{}", reqVO);
            reqVO.setType(DeliveryTypeEnum.EARLY_MORNING.getState());
            List<DistributeBoxSummaryRespVO> earlyMorningDataList = distributeCheckService.getDistributeBoxSummary(reqVO);
            reqVO.setType(DeliveryTypeEnum.MORNING.getState());
            List<DistributeBoxSummaryRespVO> morningDataList = distributeCheckService.getDistributeBoxSummary(reqVO);
            reqVO.setType(DeliveryTypeEnum.AFTERNOON.getState());
            List<DistributeBoxSummaryRespVO> afternoonDataList = distributeCheckService.getDistributeBoxSummary(reqVO);
            reqVO.setType(DeliveryTypeEnum.NINE.getState());
            List<DistributeBoxSummaryRespVO> nineDataList = distributeCheckService.getDistributeBoxSummary(reqVO);

            Map<String, Map<String, Object>> dataMap = new HashMap<>();
            Map<String, Object> dataSheet1 = new HashMap<>();
            dataSheet1.put("rows", CommonUtils.convertToMapListWithSchemaDescription(earlyMorningDataList));
            dataMap.put("晨配", dataSheet1);

            Map<String, Object> dataSheet2 = new HashMap<>();
            dataSheet2.put("rows", CommonUtils.convertToMapListWithSchemaDescription(morningDataList));
            dataMap.put("早配", dataSheet2);

            Map<String, Object> dataSheet3 = new HashMap<>();
            dataSheet3.put("rows", CommonUtils.convertToMapListWithSchemaDescription(afternoonDataList));
            dataMap.put("午配", dataSheet3);

            Map<String, Object> dataSheet4 = new HashMap<>();
            dataSheet4.put("rows", CommonUtils.convertToMapListWithSchemaDescription(nineDataList));
            dataMap.put("九点配", dataSheet4);

            String templatePath = "/templates/每日配送箱数合计.xlsx";
            String fileName = "每日配送箱数合计_" + reqVO.getResultDate() + ".xlsx";
            ExcelExporter.exportBoxSummaryWithMerge(
                    templatePath,
                    dataMap,
                    fileName,
                    response
            );
            log.info("每日配送箱数合计 Excel 导出完成");
        } catch (Exception e) {
            log.error("导出每日配送箱数合计 Excel 异常", e);
            throw exception(DISTRIBUTE_RESULT_EXPORT_FAILED);
        }
    }

}