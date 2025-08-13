package cn.iocoder.yudao.module.pss.controller.admin.deliveryplan;

import cn.iocoder.yudao.framework.apilog.core.annotation.ApiAccessLog;
import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.excel.core.util.ExcelUtils;
import cn.iocoder.yudao.module.pss.controller.admin.deliveryplan.vo.DeliveryPlanPageReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.deliveryplan.vo.DeliveryPlanRespVO;
import cn.iocoder.yudao.module.pss.service.deliveryplan.DeliveryPlanService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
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
@Tag(name = "管理后台 - 配送方案")
@RestController
@RequestMapping("/pss/delivery-plan")
@Validated
public class DeliveryPlanController {

    @Resource
    private DeliveryPlanService deliveryPlanService;

    @GetMapping("/delete")
    @Operation(summary = "删除配送方案")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('pss:delivery-plan:delete')")
    public CommonResult<Boolean> deleteDeliveryPlan(@RequestParam("id") Integer id) {
        deliveryPlanService.deleteDeliveryPlan(id);
        return success(true);
    }

    @GetMapping("/page")
    @Operation(summary = "获得配送方案分页")
    @PreAuthorize("@ss.hasPermission('pss:delivery-plan:query')")
    public CommonResult<PageResult<DeliveryPlanRespVO>> getDeliveryPlanPage(@Valid DeliveryPlanPageReqVO pageReqVO) {
        PageResult<DeliveryPlanRespVO> pageResult = deliveryPlanService.getDeliveryPlanPage(pageReqVO);
        return success(pageResult);
    }

    @GetMapping("/effect-plan")
    @Operation(summary = "生效方案")
    @PreAuthorize("@ss.hasPermission('pss:delivery-plan:query')")
    public CommonResult<Boolean> effectPlan(@Valid @RequestParam("id") Integer id) {
        Boolean result = deliveryPlanService.effectPlan(id);
        return success(result);
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出配送方案 Excel")
    @PreAuthorize("@ss.hasPermission('pss:delivery-plan:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportDeliveryPlanExcel(@Valid DeliveryPlanPageReqVO pageReqVO,
                                        HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<DeliveryPlanRespVO> list = deliveryPlanService.getDeliveryPlanPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "配送方案.xls", "数据", DeliveryPlanRespVO.class,
                list);
    }

}