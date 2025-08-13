package cn.iocoder.yudao.module.pss.controller.admin.distributemorningresultdetails;

import cn.hutool.core.date.DateUtil;
import cn.iocoder.yudao.framework.apilog.core.annotation.ApiAccessLog;
import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.pss.controller.admin.distributemorningresultdetails.vo.DistributeMorningResultDetailsReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.distributemorningresultdetails.vo.DistributeMorningResultDetailsRespVO;
import cn.iocoder.yudao.module.pss.controller.admin.distributemorningresultdetails.vo.DistributeMorningResultDetailsSaveReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.distributemorningresultdetails.vo.DistributeMorningResultScaleRespVO;
import cn.iocoder.yudao.module.pss.controller.admin.distributepackageplan.vo.DistributePackagePlanReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.distributepackageplan.vo.DistributePackagePlanRespVO;
import cn.iocoder.yudao.module.pss.dal.dataobject.distributemorningresult.DistributeMorningResultDO;
import cn.iocoder.yudao.module.pss.dal.mysql.distributemorningresult.DistributeMorningResultMapper;
import cn.iocoder.yudao.module.pss.service.distributemorningresultdetails.DistributeMorningResultDetailsService;
import cn.iocoder.yudao.module.pss.service.distributepackageplan.DistributePackagePlanService;
import cn.iocoder.yudao.module.pss.utils.CommonUtils;
import cn.iocoder.yudao.module.pss.utils.ExcelExporter;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.method.annotation.StreamingResponseBody;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

import static cn.iocoder.yudao.framework.apilog.core.enums.OperateTypeEnum.EXPORT;
import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;
import static cn.iocoder.yudao.framework.common.pojo.PageParam.PAGE_SIZE_NONE;
import static cn.iocoder.yudao.module.pss.constants.ErrorCodeConstants.DISTRIBUTE_RESULT_EXPORT_FAILED;

/**
 * @author Administrator
 */
@Tag(name = "管理后台 - 早配结果明细")
@RestController
@RequestMapping("/pss/distribute-morning-result-details")
@Validated
@Slf4j
public class DistributeMorningResultDetailsController {

    @Resource
    private DistributeMorningResultDetailsService distributeMorningResultDetailsService;

    @Resource
    private DistributePackagePlanService distributePackagePlanService;

    @Resource
    private DistributeMorningResultMapper distributeMorningResultMapper;

    @PostMapping("/create")
    @Operation(summary = "创建早配结果明细")
    @PreAuthorize("@ss.hasPermission('pss:distribute-morning-result-details:create')")
    public CommonResult<Integer> createDistributeMorningResultDetails(@RequestBody DistributeMorningResultDetailsSaveReqVO createReqVO) {
        return success(distributeMorningResultDetailsService.createDistributeMorningResultDetails(createReqVO));
    }

    @PostMapping("/update")
    @Operation(summary = "更新早配结果明细")
    @PreAuthorize("@ss.hasPermission('pss:distribute-morning-result-details:update')")
    public CommonResult<Boolean> updateDistributeMorningResultDetails(@RequestBody DistributeMorningResultDetailsSaveReqVO updateReqVO) {
        distributeMorningResultDetailsService.updateDistributeMorningResultDetails(updateReqVO);
        return success(true);
    }

    @GetMapping("/delete")
    @Operation(summary = "删除早配结果明细")
    @PreAuthorize("@ss.hasPermission('pss:distribute-morning-result-details:delete')")
    public CommonResult<Boolean> deleteDistributeMorningResultDetails(@RequestParam("id") Integer id) {
        distributeMorningResultDetailsService.deleteDistributeMorningResultDetails(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得早配结果明细")
    @PreAuthorize("@ss.hasPermission('pss:distribute-morning-result-details:query')")
    public CommonResult<DistributeMorningResultDetailsRespVO> getDistributeMorningResultDetails(@RequestParam("id") Integer id) {
        DistributeMorningResultDetailsRespVO distributeMorningResultDetails = distributeMorningResultDetailsService.getDistributeMorningResultDetails(id);
        return success(distributeMorningResultDetails);
    }

    @GetMapping("/list")
    @Operation(summary = "获得早配结果明细列表")
    @PreAuthorize("@ss.hasPermission('pss:distribute-morning-result-details:query')")
    public ResponseEntity<StreamingResponseBody> getDistributeMorningResultDetailsList(DistributeMorningResultDetailsReqVO reqVO) {
        return ResponseEntity.ok()
                .contentType(MediaType.APPLICATION_JSON)
                .body(outputStream -> {
                    List<DistributeMorningResultDetailsRespVO> data = distributeMorningResultDetailsService.getDistributeMorningResultDetailsList(reqVO);
                    CommonResult<List<DistributeMorningResultDetailsRespVO>> result = CommonResult.success(data);

                    try (JsonGenerator generator = new ObjectMapper().getFactory().createGenerator(outputStream)) {
                        generator.writeObject(result);
                    }
                });
    }

    @GetMapping("/page")
    @Operation(summary = "获得早配称重返回分页")
    @PreAuthorize("@ss.hasPermission('pss:distribute-morning-result-details:page')")
    public CommonResult<PageResult<DistributeMorningResultScaleRespVO>> getDistributeMorningResultDetailsPage(DistributeMorningResultDetailsReqVO reqVO) {
        PageResult<DistributeMorningResultScaleRespVO> result = distributeMorningResultDetailsService.getDistributeMorningResultDetailsPage(reqVO);
        return success(result);
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出早配结果明细 Excel")
    @PreAuthorize("@ss.hasPermission('pss:distribute-morning-result-details:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportDistributeMorningResultDetailsExcel(DistributeMorningResultDetailsReqVO reqVO, HttpServletResponse response) {
        try {
            log.info("开始导出早配结果详情 Excel，请求参数：{}", reqVO);
            DistributeMorningResultDO result = distributeMorningResultMapper.selectOne(DistributeMorningResultDO::getResultNo, reqVO.getResultNo());
            if (Objects.isNull(result)) {
                return;
            }
            List<DistributeMorningResultDetailsRespVO> detailsRespVOList = distributeMorningResultDetailsService.getDistributeMorningResultDetailsList(reqVO);
            List<DistributePackagePlanRespVO> planRespVOList = distributePackagePlanService.getDistributePackagePlanList(new DistributePackagePlanReqVO().setMorningResultNo(reqVO.getResultNo()));

            Map<String, Map<String, Object>> dataMap = new HashMap<>();
            Map<String, Object> dataSheet1 = new HashMap<>();
            dataSheet1.put("date", result.getResultDate());
            dataSheet1.put("allDayPlan", result.getAllDayPlanTotalAmount());
            dataSheet1.put("morningPlan", result.getMorningPlanTotalAmount());
            dataSheet1.put("storeStock", result.getStoreStockTotalAmount());
            dataSheet1.put("morningPlanExcludeStock", result.getMorningPlanExcludeStockTotalAmount());
            dataSheet1.put("planModify", result.getPlanModifyTotalAmount());
            dataSheet1.put("nextDayOrder", result.getNextDayOrderTotalAmount());
            dataSheet1.put("morningPlanIncludeOrder", result.getMorningPlanIncludeOrderTotalAmount());
            dataSheet1.put("rows", CommonUtils.convertToMapListWithSchemaDescription(detailsRespVOList));
            dataMap.put("早配结果", dataSheet1);

            Map<String, Object> dataSheet2 = new HashMap<>();
            dataSheet2.put("date", result.getResultDate());
            dataSheet2.put("rows", CommonUtils.convertToMapListWithSchemaDescription(planRespVOList));
            dataMap.put("包装计划表", dataSheet2);

            String templatePath = "/templates/早配结果.xlsx";
            Map<String, Integer> headerRowMap = new HashMap<>();
            headerRowMap.put("早配结果", 0);
            headerRowMap.put("包装计划表", 0);

            Map<String, Integer> headerRowCountMap = new HashMap<>();
            headerRowCountMap.put("早配结果", 3);
            headerRowCountMap.put("包装计划表", 2);

            Map<String, Integer> startRowMap = new HashMap<>();
            startRowMap.put("早配结果", 3);
            startRowMap.put("包装计划表", 2);

            Map<String, Integer> startColMap = new HashMap<>();
            startColMap.put("早配结果", 0);
            startColMap.put("包装计划表", 4);

            ExcelExporter.exportExcelWithStartRowAndCol(
                    templatePath,
                    dataMap,
                    headerRowMap,
                    headerRowCountMap,
                    startRowMap,
                    startColMap,
                    "早配结果",
                    "早配结果.xlsx",
                    response
            );
            log.info("早配结果详情 Excel 导出完成");
        } catch (Exception e) {
            log.error("导出早配结果详情 Excel 异常", e);
            throw exception(DISTRIBUTE_RESULT_EXPORT_FAILED);
        }
    }

    @GetMapping("/export-scale-excel")
    @Operation(summary = "导出早配称重返回 Excel")
    @PreAuthorize("@ss.hasPermission('pss:distribute-morning-result-details:export-scale-excel')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportDistributeMorningResultScaleExcel(DistributeMorningResultDetailsReqVO reqVO, HttpServletResponse response) {
        try {
            log.info("开始导出早配称重返回 Excel，请求参数：{}", reqVO);
            DistributeMorningResultDO result = distributeMorningResultMapper.selectOne(DistributeMorningResultDO::getResultDate, reqVO.getResultDate());
            if (Objects.isNull(result)) {
                return;
            }
            reqVO.setPageSize(PAGE_SIZE_NONE);
            reqVO.setResultNo(result.getResultNo());
            List<DistributeMorningResultScaleRespVO> list = distributeMorningResultDetailsService.getDistributeMorningResultDetailsPage(reqVO).getList();
            Map<String, Object> dataMap = new HashMap<>();
            String salesDate = result.getResultDate();
            // 解析为日期对象并计算前一天
            dataMap.put("curDate",  DateUtil.format(DateUtil.parse(salesDate).toLocalDateTime().minusDays(1), "yyyy-MM-dd"));
            dataMap.put("salesDate", result.getResultDate());
            dataMap.put("rows", CommonUtils.convertToMapListWithSchemaDescription(list));
            ExcelExporter.exportExcel(
                    "/templates/早配称重返回.xlsx",
                    "早配称重返回",
                    dataMap,
                    4,
                    1,
                    5,
                    1,
                    "早配称重返回.xlsx",
                    response
            );
            log.info("早配称重返回 Excel 导出完成");
        } catch (Exception e) {
            log.error("导出早配称重返回 Excel 异常", e);
            throw exception(DISTRIBUTE_RESULT_EXPORT_FAILED);
        }
    }

}