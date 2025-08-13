package cn.iocoder.yudao.module.pss.controller.admin.productionrequisitionplan;

import cn.iocoder.yudao.framework.apilog.core.annotation.ApiAccessLog;
import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.excel.core.util.ExcelUtils;
import cn.iocoder.yudao.module.pss.controller.admin.productionrequisitionplan.vo.ProductionRequisitionPlanExportVO;
import cn.iocoder.yudao.module.pss.controller.admin.productionrequisitionplan.vo.ProductionRequisitionPlanPageReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.productionrequisitionplan.vo.ProductionRequisitionPlanRespVO;
import cn.iocoder.yudao.module.pss.controller.admin.productionrequisitionplan.vo.ProductionRequisitionPlanSaveReqVO;
import cn.iocoder.yudao.module.pss.service.productionrequisitionplan.ProductionRequisitionPlanService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.util.List;

import static cn.iocoder.yudao.framework.apilog.core.enums.OperateTypeEnum.EXPORT;
import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

/**
 * @author Administrator
 */
@Tag(name = "管理后台 - 原材料领用计划")
@RestController
@RequestMapping("/pss/production-requisition-plan")
@Validated
public class ProductionRequisitionPlanController {

    @Resource
    private ProductionRequisitionPlanService productionRequisitionPlanService;

    @PostMapping("/create")
    @Operation(summary = "创建原材料领用计划")
    @PreAuthorize("@ss.hasPermission('pss:production-requisition-plan:create')")
    public CommonResult<Integer> createProductionRequisitionPlan(@Valid @RequestBody ProductionRequisitionPlanSaveReqVO createReqVO) {
        return success(productionRequisitionPlanService.createProductionRequisitionPlan(createReqVO));
    }

    @PostMapping("/update")
    @Operation(summary = "更新原材料领用计划")
    @PreAuthorize("@ss.hasPermission('pss:production-requisition-plan:update')")
    public CommonResult<Boolean> updateProductionRequisitionPlan(@Valid @RequestBody ProductionRequisitionPlanSaveReqVO updateReqVO) {
        productionRequisitionPlanService.updateProductionRequisitionPlan(updateReqVO);
        return success(true);
    }

    @GetMapping("/delete")
    @Operation(summary = "删除原材料领用计划")
    @PreAuthorize("@ss.hasPermission('pss:production-requisition-plan:delete')")
    public CommonResult<Boolean> deleteProductionRequisitionPlan(@RequestParam("id") Integer id) {
        productionRequisitionPlanService.deleteProductionRequisitionPlan(id);
        return success(true);
    }

    @GetMapping("/submit")
    @Operation(summary = "提交原材料领用计划")
    @PreAuthorize("@ss.hasPermission('pss:production-pot:submit')")
    public CommonResult<Boolean> submitProductionRequisitionPlan(@RequestParam("id") Integer id) {
        productionRequisitionPlanService.submitProductionRequisitionPlan(id);
        return success(true);
    }

    @GetMapping("/recall")
    @Operation(summary = "撤销原材料领用计划")
    @PreAuthorize("@ss.hasPermission('pss:production-pot:recall')")
    public CommonResult<Boolean> recallProductionRequisitionPlan(@RequestParam("id") Integer id) {
        productionRequisitionPlanService.recallProductionRequisitionPlan(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得原材料领用计划")
    @PreAuthorize("@ss.hasPermission('pss:production-requisition-plan:query')")
    public CommonResult<ProductionRequisitionPlanRespVO> getProductionRequisitionPlan(@RequestParam("id") Integer id) {
        ProductionRequisitionPlanRespVO productionRequisitionPlan = productionRequisitionPlanService.getProductionRequisitionPlan(id);
        return success(productionRequisitionPlan);
    }

    @GetMapping("/page")
    @Operation(summary = "获得原材料领用计划分页")
    @PreAuthorize("@ss.hasPermission('pss:production-requisition-plan:query')")
    public CommonResult<PageResult<ProductionRequisitionPlanRespVO>> getProductionRequisitionPlanPage(@Valid ProductionRequisitionPlanPageReqVO pageReqVO) {
        PageResult<ProductionRequisitionPlanRespVO> pageResult = productionRequisitionPlanService.getProductionRequisitionPlanPage(pageReqVO);
        return success(pageResult);
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出原材料领用计划 Excel")
    @PreAuthorize("@ss.hasPermission('pss:production-requisition-plan:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportProductionRequisitionPlanExcel(@Valid ProductionRequisitionPlanPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<ProductionRequisitionPlanRespVO> list = productionRequisitionPlanService.getProductionRequisitionPlanPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "原材料领用计划.xls", "数据", ProductionRequisitionPlanExportVO.class,
                        BeanUtils.toBean(list, ProductionRequisitionPlanExportVO.class));
    }

}