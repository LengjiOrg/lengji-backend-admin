package cn.iocoder.yudao.module.pss.controller.admin.productionrequisitionplandetails;

import cn.hutool.core.collection.CollUtil;
import cn.iocoder.yudao.framework.apilog.core.annotation.ApiAccessLog;
import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.module.pss.controller.admin.productionrequisitionplandetails.vo.ProductionRequisitionPlanDetailsReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.productionrequisitionplandetails.vo.ProductionRequisitionPlanDetailsRespVO;
import cn.iocoder.yudao.module.pss.controller.admin.productionrequisitionplandetails.vo.ProductionRequisitionPlanDetailsSaveReqVO;
import cn.iocoder.yudao.module.pss.service.productionrequisitionplandetails.ProductionRequisitionPlanDetailsService;
import cn.iocoder.yudao.module.pss.utils.CommonUtils;
import cn.iocoder.yudao.module.pss.utils.ExcelExporter;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static cn.iocoder.yudao.framework.apilog.core.enums.OperateTypeEnum.EXPORT;
import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;
import static cn.iocoder.yudao.module.pss.constants.ErrorCodeConstants.DISTRIBUTE_RESULT_EXPORT_FAILED;

/**
 * @author Administrator
 */
@Tag(name = "管理后台 - 原材料领用计划详情")
@RestController
@RequestMapping("/pss/production-requisition-plan-details")
@Validated
@Slf4j
public class ProductionRequisitionPlanDetailsController {

    @Resource
    private ProductionRequisitionPlanDetailsService productionRequisitionPlanDetailsService;

    @PostMapping("/create")
    @Operation(summary = "创建原材料领用计划详情")
    @PreAuthorize("@ss.hasPermission('pss:production-requisition-plan-details:create')")
    public CommonResult<Integer> createProductionRequisitionPlanDetails(@Valid @RequestBody ProductionRequisitionPlanDetailsSaveReqVO createReqVO) {
        return success(productionRequisitionPlanDetailsService.createProductionRequisitionPlanDetails(createReqVO));
    }

    @PostMapping("/update")
    @Operation(summary = "更新原材料领用计划详情")
    @PreAuthorize("@ss.hasPermission('pss:production-requisition-plan-details:update')")
    public CommonResult<Boolean> updateProductionRequisitionPlanDetails(@Valid @RequestBody ProductionRequisitionPlanDetailsSaveReqVO updateReqVO) {
        productionRequisitionPlanDetailsService.updateProductionRequisitionPlanDetails(updateReqVO);
        return success(true);
    }

    @GetMapping("/delete")
    @Operation(summary = "删除原材料领用计划详情")
    @PreAuthorize("@ss.hasPermission('pss:production-requisition-plan-details:delete')")
    public CommonResult<Boolean> deleteProductionRequisitionPlanDetails(@RequestParam("id") Integer id) {
        productionRequisitionPlanDetailsService.deleteProductionRequisitionPlanDetails(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得原材料领用计划详情") @PreAuthorize("@ss.hasPermission('pss:production-requisition-plan-details:query')")
    public CommonResult<ProductionRequisitionPlanDetailsRespVO> getProductionRequisitionPlanDetails(@RequestParam("id") Integer id) {
        ProductionRequisitionPlanDetailsRespVO result = productionRequisitionPlanDetailsService.getProductionRequisitionPlanDetails(id);
        return success(result);
    }

    @GetMapping("/list")
    @Operation(summary = "获得原材料领用计划详情列表")
    @PreAuthorize("@ss.hasPermission('pss:production-requisition-plan-details:query')")
    public CommonResult<List<ProductionRequisitionPlanDetailsRespVO>> getProductionRequisitionPlanDetailsList(@Valid ProductionRequisitionPlanDetailsReqVO pageReqVO) {
        List<ProductionRequisitionPlanDetailsRespVO> result = productionRequisitionPlanDetailsService.getProductionRequisitionPlanDetailsList(pageReqVO);
        return success(result);
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出原材料领用计划详情 Excel")
    @PreAuthorize("@ss.hasPermission('pss:production-requisition-plan-details:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportProductionRequisitionPlanDetailsExcel(@Valid ProductionRequisitionPlanDetailsReqVO reqVO, HttpServletResponse response){
        try {
            log.info("开始导出原材料领用计划明细 Excel，请求参数：{}", reqVO);
            List<ProductionRequisitionPlanDetailsRespVO> list = productionRequisitionPlanDetailsService.getProductionRequisitionPlanDetailsList(reqVO);

            if (CollUtil.isEmpty(list)) {
                return;
            }

            Map<String, Map<String, Object>> dataMap = new HashMap<>();
            Map<String, Object> dataSheet = new HashMap<>();
            dataSheet.put("rows", CommonUtils.convertToMapListWithSchemaDescription(list));
            dataMap.put("数据", dataSheet);

            String templatePath = "/templates/原材料领用计划明细.xlsx";
            String sheetName = "数据";
            Map<String, Integer> headerRowMap = Map.of(sheetName, 0);
            Map<String, Integer> headerRowCountMap = Map.of(sheetName, 2);
            Map<String, Integer> startRowMap = Map.of(sheetName, 2);
            Map<String, Integer> startColMap = Map.of(sheetName, 0);

            ExcelExporter.exportExcelWithDynamicHeaderStartRowAndCol(
                    templatePath,
                    dataMap,
                    headerRowMap,
                    headerRowCountMap,
                    startRowMap,
                    startColMap,
                    "原材料领用计划明细.xlsx",
                    response
            );
            log.info("原材料领用计划明细 Excel 导出完成");
        } catch (Exception e) {
            log.error("原材料领用计划明细 Excel 异常", e);
            throw exception(DISTRIBUTE_RESULT_EXPORT_FAILED);
        }
    }

}