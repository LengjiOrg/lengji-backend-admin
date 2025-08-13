package cn.iocoder.yudao.module.pss.controller.admin.purchasedelivery;

import cn.iocoder.yudao.framework.apilog.core.annotation.ApiAccessLog;
import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.excel.core.util.ExcelUtils;
import cn.iocoder.yudao.module.pss.controller.admin.purchasedelivery.vo.*;
import cn.iocoder.yudao.module.pss.service.purchasedelivery.PurchaseDeliveryService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static cn.iocoder.yudao.framework.apilog.core.enums.OperateTypeEnum.*;
import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

/**
 * @author Administrator
 */
@Tag(name = "管理后台 - 到货单管理")
@RestController
@RequestMapping("/pss/delivery")
@Validated
public class PurchaseDeliveryController {

    @Resource
    private PurchaseDeliveryService purchaseDeliveryService;

    @GetMapping("/delete")
    @Operation(summary = "删除到货单")
    @PreAuthorize("@ss.hasPermission('pss:delivery:delete')")
    public CommonResult<Boolean> delete(@RequestParam("id") Long id) {
        purchaseDeliveryService.delete(id);
        return success(true);
    }

    @GetMapping("/getDeliveryDetails")
    @Operation(summary = "查看到货单详情")
    @PreAuthorize("@ss.hasPermission('pss:delivery:getDeliveryDetails')")
    public CommonResult<PurchaseDeliveryVO> getDeliveryDetails(@RequestParam("id") Long id) {
        PurchaseDeliveryVO result = purchaseDeliveryService.getDeliveryDetails(id);
        return success(result);
    }

    @GetMapping("/page")
    @Operation(summary = "到货单分页")
    @PreAuthorize("@ss.hasPermission('pss:delivery:page')")
    public CommonResult<PageResult<PurchaseDeliveryVO>> selectPage(PurchaseDeliveryQuery purchaseDeliveryQuery) {
        return success(purchaseDeliveryService.selectPage(purchaseDeliveryQuery));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出Excel")
    @PreAuthorize("@ss.hasPermission('pss:delivery:export-excel')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportDeliveryExcel(PurchaseDeliveryQuery purchaseDeliveryQuery, HttpServletResponse response) throws IOException {
        List<PurchaseDeliveryVO> result = purchaseDeliveryService.selectWithoutPage(purchaseDeliveryQuery);
        // 导出 Excel
        ExcelUtils.write(response, "到货单.xlsx", "数据", PurchaseDeliveryExportVO.class, BeanUtils.toBean(result, PurchaseDeliveryExportVO.class));
    }

    @GetMapping("/queryDelivery")
    @Operation(summary = "查询仓库可入库到货单列表")
    @PreAuthorize("@ss.hasRole('scale')")
    @ApiAccessLog(operateType = GET)
    public CommonResult<Map<String, Object>> queryDelivery(@RequestParam("warehouseNo") String warehouseNo) {
        Map<String, Object> result = new HashMap<>(8);
        result.put("warehouseNo", warehouseNo);
        List<PurchaseDeliveryScaleVO> purchaseDeliveryDOList = purchaseDeliveryService.queryByWarehouse(warehouseNo);
        result.put("dataList", purchaseDeliveryDOList);
        return success(result);
    }

    @PostMapping("/commitDelivery")
    @Operation(summary = "提交到货称重入库数据")
    @PreAuthorize("@ss.hasRole('scale')")
    @ApiAccessLog(operateType = UPDATE)
    public CommonResult<String> commitDelivery(@RequestBody DeliveryScaleBO data) {
        purchaseDeliveryService.commitDeliveryWeight(data);
        return success("success");
    }

    @GetMapping("/getStoreStatusStatistics")
    @Operation(summary = "获取完结状态统计")
    @PreAuthorize("@ss.hasPermission('pss:delivery:getStoreStatusStatistics')")
    @ApiAccessLog(operateType = GET)
    public CommonResult<Map<String, Long>> getStoreStatusStatistics() {
        Map<String, Long> result = purchaseDeliveryService.getStoreStatusStatistics();
        return success(result);
    }
}
