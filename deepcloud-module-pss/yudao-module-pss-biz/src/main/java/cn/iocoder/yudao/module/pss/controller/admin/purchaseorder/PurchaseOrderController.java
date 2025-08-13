package cn.iocoder.yudao.module.pss.controller.admin.purchaseorder;

import cn.iocoder.yudao.framework.apilog.core.annotation.ApiAccessLog;
import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.excel.core.util.ExcelUtils;
import cn.iocoder.yudao.module.pss.controller.admin.purchaseorder.vo.*;
import cn.iocoder.yudao.module.pss.service.purchaseorder.PurchaseOrderService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.util.List;
import java.util.Map;

import static cn.iocoder.yudao.framework.apilog.core.enums.OperateTypeEnum.EXPORT;
import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

/**
 * @author Administrator
 * @date 2025/5/19 11:11
 */
@Tag(name = "管理后台 - 采购订单管理")
@RestController
@RequestMapping("/pss/order")
@Validated
public class PurchaseOrderController {

    @Autowired
    private PurchaseOrderService purchaseOrderService;

    @PostMapping("create")
    @Operation(summary = "创建订单")
    @PreAuthorize("@ss.hasPermission('pss:order:create')")
    public CommonResult<Long> createOrder(@Valid @RequestBody PurchaseOrderAddBO purchaseOrderAddBO) {
        return success(purchaseOrderService.createOrder(purchaseOrderAddBO));
    }

    @PostMapping("submit")
    @Operation(summary = "提交订单")
    @PreAuthorize("@ss.hasPermission('pss:order:submit')")
    public CommonResult<Boolean> submit(@RequestParam("id") Long id) {
        purchaseOrderService.submit(id);
        return success(true);
    }

    @PostMapping("update")
    @Operation(summary = "编辑订单")
    @PreAuthorize("@ss.hasPermission('pss:order:update')")
    public CommonResult<Boolean> updateOrder(@Valid @RequestBody PurchaseOrderUpdateBO purchaseOrderUpdateBO) {
        purchaseOrderService.updateOrder(purchaseOrderUpdateBO);
        return success(true);
    }

    @GetMapping("delete")
    @Operation(summary = "删除订单")
    @PreAuthorize("@ss.hasPermission('pss:order:delete')")
    public CommonResult<Boolean> delete(@RequestParam("id") Long id) {
        purchaseOrderService.delete(id);
        return success(true);
    }

    @GetMapping("getOrderDetails")
    @Operation(summary = "查看订单详情")
    @PreAuthorize("@ss.hasPermission('pss:order:getOrderDetails')")
    public CommonResult<PurchaseOrderVO> getOrderDetails(@RequestParam("id") Long id) {
        PurchaseOrderVO purchaseOrderVO = purchaseOrderService.getOrderDetails(id);
        return success(purchaseOrderVO);
    }

    @PostMapping("page")
    @Operation(summary = "订单分页")
    @PreAuthorize("@ss.hasPermission('pss:order:page')")
    public CommonResult<PageResult<PurchaseOrderDetailsVO>> getPurchaseOrderPage(@RequestBody PurchaseOrderQuery purchaseOrderQuery) {
        return success(purchaseOrderService.getPurchaseOrderVOPage(purchaseOrderQuery));
    }

    @PostMapping("endOrder")
    @Operation(summary = "订单完结")
    @PreAuthorize("@ss.hasPermission('pss:order:endOrder')")
    public CommonResult<Boolean> endOrder(@RequestBody PurchaseOrderBO purchaseOrderBO) {
        purchaseOrderService.endOrder(purchaseOrderBO.getIdList());
        return success(true);
    }

    @GetMapping("export-excel")
    @Operation(summary = "导出Excel")
    @PreAuthorize("@ss.hasPermission('pss:order:export-excel')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportProductExcel(PurchaseOrderQuery purchaseOrderQuery,
                                   HttpServletResponse response) throws IOException {
        List<PurchaseOrderDetailsVO> result = purchaseOrderService.getPurchaseOrderVOList(purchaseOrderQuery);
        // 导出 Excel
        ExcelUtils.write(response, "采购订单.xlsx", "数据", PurchaseOrderExportVO.class, BeanUtils.toBean(result, PurchaseOrderExportVO.class));
    }

    @GetMapping("arrived")
    @Operation(summary = "到货")
    @PreAuthorize("@ss.hasPermission('pss:order:arrived')")
    public CommonResult<Boolean> arrived(@RequestParam("id") Long id, @RequestParam(value = "warehouseNo", required = false) String warehouseNo) {
        purchaseOrderService.arrived(id, warehouseNo);
        return success(true);
    }

    @GetMapping("getApproveStatistics")
    @Operation(summary = "获取审批统计")
    @PreAuthorize("@ss.hasPermission('pss:order:getApproveStatistics')")
    public CommonResult<Map<String, Long>> getApproveStatistics() {
        Map<String, Long> result = purchaseOrderService.getApproveStatistics();
        return success(result);
    }

    @GetMapping("getPurchasePlanList")
    @Operation(summary = "主料采购计划")
    @PreAuthorize("@ss.hasPermission('pss:order:getPurchasePlanList')")
    public CommonResult<List<PurchasePlanRespVO>> getPurchasePlanList(PurchasePlanReqVO reqVO) {
        List<PurchasePlanRespVO> result = purchaseOrderService.getPurchasePlanList(reqVO);
        return success(result);
    }

    @GetMapping("export-plan-excel")
    @Operation(summary = "导出主料采购计划Excel")
    @PreAuthorize("@ss.hasPermission('pss:order:export-plan-excel')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportPurchasePlanExcel(PurchasePlanReqVO reqVO, HttpServletResponse response) throws IOException {
        List<PurchasePlanRespVO> result = purchaseOrderService.getPurchasePlanList(reqVO);
        // 导出 Excel
        ExcelUtils.write(response, "主料采购计划.xlsx", "数据", PurchasePlanRespVO.class, result);
    }

}
