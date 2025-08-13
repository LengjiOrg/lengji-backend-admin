package cn.iocoder.yudao.module.pss.controller.admin.distributeafternoonresultdetails;

import cn.hutool.core.date.DateUtil;
import cn.iocoder.yudao.framework.apilog.core.annotation.ApiAccessLog;
import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.pss.controller.admin.distributeafternoonresultdetails.vo.DistributeAfternoonResultDetailsReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.distributeafternoonresultdetails.vo.DistributeAfternoonResultDetailsRespVO;
import cn.iocoder.yudao.module.pss.controller.admin.distributeafternoonresultdetails.vo.DistributeAfternoonResultDetailsSaveReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.distributeafternoonresultdetails.vo.DistributeAfternoonResultScaleRespVO;
import cn.iocoder.yudao.module.pss.dal.dataobject.distributeafternoonresult.DistributeAfternoonResultDO;
import cn.iocoder.yudao.module.pss.dal.mysql.distributeafternoonresult.DistributeAfternoonResultMapper;
import cn.iocoder.yudao.module.pss.service.distributeafternoonresultdetails.DistributeAfternoonResultDetailsService;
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
@Tag(name = "管理后台 - 午配结果明细")
@RestController
@RequestMapping("/pss/distribute-afternoon-result-details")
@Validated
@Slf4j
public class DistributeAfternoonResultDetailsController {

    @Resource
    private DistributeAfternoonResultDetailsService distributeAfternoonResultDetailsService;

    @Resource
    private DistributeAfternoonResultMapper distributeAfternoonResultMapper;

    @PostMapping("/create")
    @Operation(summary = "创建午配结果明细")
    @PreAuthorize("@ss.hasPermission('pss:distribute-afternoon-result-details:create')")
    public CommonResult<Integer> createDistributeAfternoonResultDetails(@Valid @RequestBody DistributeAfternoonResultDetailsSaveReqVO createReqVO) {
        return success(distributeAfternoonResultDetailsService.createDistributeAfternoonResultDetails(createReqVO));
    }

    @PostMapping("/update")
    @Operation(summary = "更新午配结果明细")
    @PreAuthorize("@ss.hasPermission('pss:distribute-afternoon-result-details:update')")
    public CommonResult<Boolean> updateDistributeAfternoonResultDetails(@Valid @RequestBody DistributeAfternoonResultDetailsSaveReqVO updateReqVO) {
        distributeAfternoonResultDetailsService.updateDistributeAfternoonResultDetails(updateReqVO);
        return success(true);
    }

    @GetMapping("/delete")
    @Operation(summary = "删除午配结果明细")
    @PreAuthorize("@ss.hasPermission('pss:distribute-afternoon-result-details:delete')")
    public CommonResult<Boolean> deleteDistributeAfternoonResultDetails(@RequestParam("id") Integer id) {
        distributeAfternoonResultDetailsService.deleteDistributeAfternoonResultDetails(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得午配结果明细")
    @PreAuthorize("@ss.hasPermission('pss:distribute-afternoon-result-details:query')")
    public CommonResult<DistributeAfternoonResultDetailsRespVO> getDistributeAfternoonResultDetails(@RequestParam("id") Integer id) {
        DistributeAfternoonResultDetailsRespVO result = distributeAfternoonResultDetailsService.getDistributeAfternoonResultDetails(id);
        return success(result);
    }

    @GetMapping("/list")
    @Operation(summary = "获得午配结果明细列表")
    @PreAuthorize("@ss.hasPermission('pss:distribute-afternoon-result-details:query')")
    public ResponseEntity<StreamingResponseBody> getDistributeAfternoonResultDetailsList(@Valid DistributeAfternoonResultDetailsReqVO reqVO) {
        return ResponseEntity.ok()
                .contentType(MediaType.APPLICATION_JSON)
                .body(outputStream -> {
                    List<DistributeAfternoonResultDetailsRespVO> data = distributeAfternoonResultDetailsService.getDistributeAfternoonResultDetailsList(reqVO);
                    CommonResult<List<DistributeAfternoonResultDetailsRespVO>> result = CommonResult.success(data);

                    try (JsonGenerator generator = new ObjectMapper().getFactory().createGenerator(outputStream)) {
                        generator.writeObject(result);
                    }
                });
    }

    @GetMapping("/page")
    @Operation(summary = "获得午配称重返回分页")
    @PreAuthorize("@ss.hasPermission('pss:distribute-afternoon-result-details:page')")
    public CommonResult<PageResult<DistributeAfternoonResultScaleRespVO>> getDistributeAfternoonResultDetailsPage(@Valid DistributeAfternoonResultDetailsReqVO reqVO) {
        PageResult<DistributeAfternoonResultScaleRespVO> result = distributeAfternoonResultDetailsService.getDistributeAfternoonResultDetailsPage(reqVO);
        return success(result);
    }



    @GetMapping("/export-excel")
    @Operation(summary = "导出午配结果明细 Excel")
    @PreAuthorize("@ss.hasPermission('pss:distribute-afternoon-result-details:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportDistributeAfternoonResultDetailsExcel(@Valid DistributeAfternoonResultDetailsReqVO reqVO, HttpServletResponse response) {
        try {
            log.info("开始导出午配结果详情 Excel，请求参数：{}", reqVO);
            DistributeAfternoonResultDO result = distributeAfternoonResultMapper.selectOne(DistributeAfternoonResultDO::getResultNo, reqVO.getResultNo());
            if (Objects.isNull(result)) {
                return;
            }
            List<DistributeAfternoonResultDetailsRespVO> detailsRespVOList = distributeAfternoonResultDetailsService.getDistributeAfternoonResultDetailsList(reqVO);

            Map<String, Map<String, Object>> dataMap = new HashMap<>();
            Map<String, Object> dataSheet = new HashMap<>();
            dataSheet.put("date", result.getResultDate());
            dataSheet.put("afternoonPlan", result.getAfternoonPlanTotalAmount());
            dataSheet.put("planModify", result.getPlanModifyTotalAmount());
            dataSheet.put("afternoonOrder", result.getAfternoonOrderTotalAmount());
            dataSheet.put("afternoonPlanIncludeOrder", result.getAfternoonPlanIncludeOrderTotalAmount());
            dataSheet.put("rows", CommonUtils.convertToMapListWithSchemaDescription(detailsRespVOList));
            dataMap.put("午配结果", dataSheet);

            String templatePath = "/templates/午配结果.xlsx";
            Map<String, Integer> headerRowMap = new HashMap<>();
            headerRowMap.put("午配结果", 0);

            Map<String, Integer> headerRowCountMap = new HashMap<>();
            headerRowCountMap.put("午配结果", 3);

            Map<String, Integer> startRowMap = new HashMap<>();
            startRowMap.put("午配结果", 3);

            Map<String, Integer> startColMap = new HashMap<>();
            startColMap.put("午配结果", 0);

            ExcelExporter.exportExcelWithStartRowAndCol(
                    templatePath,
                    dataMap,
                    headerRowMap,
                    headerRowCountMap,
                    startRowMap,
                    startColMap,
                    "午配结果",
                    "午配结果.xlsx",
                    response
            );
            log.info("午配结果详情 Excel 导出完成");
        } catch (Exception e) {
            log.error("导出午配结果详情 Excel 异常", e);
            throw exception(DISTRIBUTE_RESULT_EXPORT_FAILED);
        }
    }

    @GetMapping("/export-scale-excel")
    @Operation(summary = "导出午配称重返回 Excel")
    @PreAuthorize("@ss.hasPermission('pss:distribute-morning-result-details:export-scale-excel')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportDistributeAfternoonResultScaleExcel(DistributeAfternoonResultDetailsReqVO reqVO, HttpServletResponse response) {
        try {
            log.info("开始导出午配称重返回 Excel，请求参数：{}", reqVO);
            DistributeAfternoonResultDO result = distributeAfternoonResultMapper.selectOne(DistributeAfternoonResultDO::getResultDate, reqVO.getResultDate());
            if (Objects.isNull(result)) {
                return;
            }
            reqVO.setPageSize(PAGE_SIZE_NONE);
            reqVO.setResultNo(result.getResultNo());
            List<DistributeAfternoonResultScaleRespVO> list = distributeAfternoonResultDetailsService.getDistributeAfternoonResultDetailsPage(reqVO).getList();
            Map<String, Object> dataMap = new HashMap<>();
            String salesDate = result.getResultDate();
            // 解析为日期对象并计算前一天
            dataMap.put("curDate",  DateUtil.format(DateUtil.parse(salesDate).toLocalDateTime().minusDays(1), "yyyy-MM-dd"));
            dataMap.put("salesDate", result.getResultDate());
            dataMap.put("rows", CommonUtils.convertToMapListWithSchemaDescription(list));
            ExcelExporter.exportExcel(
                    "/templates/午配称重返回.xlsx",
                    "午配称重返回",
                    dataMap,
                    4,
                    1,
                    5,
                    1,
                    "午配称重返回.xlsx",
                    response
            );
            log.info("午配称重返回 Excel 导出完成");
        } catch (Exception e) {
            log.error("导出午配称重返回 Excel 异常", e);
            throw exception(DISTRIBUTE_RESULT_EXPORT_FAILED);
        }
    }

}