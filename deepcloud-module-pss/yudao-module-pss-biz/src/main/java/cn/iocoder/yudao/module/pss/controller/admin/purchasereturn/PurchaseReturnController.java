package cn.iocoder.yudao.module.pss.controller.admin.purchasereturn;

import cn.iocoder.yudao.framework.apilog.core.annotation.ApiAccessLog;
import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.excel.core.util.ExcelUtils;
import cn.iocoder.yudao.module.pss.controller.admin.purchasereturn.vo.*;
import cn.iocoder.yudao.module.pss.service.purchasereturn.PurchaseReturnService;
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
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static cn.iocoder.yudao.framework.apilog.core.enums.OperateTypeEnum.*;
import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

/**
 * @author Administrator
 */
@Tag(name = "管理后台 - 采购退货单")
@RestController
@RequestMapping("/pss/purchase-return")
@Validated
public class PurchaseReturnController {

    @Resource
    private PurchaseReturnService purchaseReturnService;

    @PostMapping("/create")
    @Operation(summary = "创建采购退货单")
    @PreAuthorize("@ss.hasPermission('pss:purchase-return:create')")
    public CommonResult<Integer> createPurchaseReturn(@RequestBody PurchaseReturnSaveReqVO createReqVO) {
        return success(purchaseReturnService.createPurchaseReturn(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新采购退货单")
    @PreAuthorize("@ss.hasPermission('pss:purchase-return:update')")
    public CommonResult<Boolean> updatePurchaseReturn(@RequestBody PurchaseReturnSaveReqVO updateReqVO) {
        purchaseReturnService.updatePurchaseReturn(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除采购退货单")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('pss:purchase-return:delete')")
    public CommonResult<Boolean> deletePurchaseReturn(@RequestParam("id") Integer id) {
        purchaseReturnService.deletePurchaseReturn(id);
        return success(true);
    }

    @GetMapping("/page")
    @Operation(summary = "获得采购退货单分页")
    @PreAuthorize("@ss.hasPermission('pss:purchase-return:page')")
    public CommonResult<PageResult<PurchaseReturnRespVO>> getPurchaseReturnPage(@Valid PurchaseReturnPageReqVO pageReqVO) {
        PageResult<PurchaseReturnRespVO> pageResult = purchaseReturnService.getPurchaseReturnPage(pageReqVO);
        return success(pageResult);
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出采购退货单 Excel")
    @PreAuthorize("@ss.hasPermission('pss:purchase-return:export-excel')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportPurchaseReturnExcel(@Valid PurchaseReturnPageReqVO pageReqVO,
                                          HttpServletResponse response) throws IOException {
        List<PurchaseReturnRespVO> list = purchaseReturnService.getPurchaseReturnWithoutPage(pageReqVO);
        // 导出 Excel
        ExcelUtils.write(response, "采购退货单.xls", "数据", PurchaseReturnExportVO.class,
                        BeanUtils.toBean(list, PurchaseReturnExportVO.class));
    }

    @GetMapping("/queryReturn")
    @Operation(summary = "查询仓库可出库退货单列表")
    @PreAuthorize("@ss.hasRole('scale')")
    @ApiAccessLog(operateType = GET)
    public CommonResult<Map<String, Object>> queryReturn(@RequestParam("warehouseNo") String warehouseNo) {
        var result = new HashMap<String, Object>(8);
        List<PurchaseReturnScaleVO> purchaseReturnList = purchaseReturnService.queryByWarehouse(warehouseNo);
        result.put("warehouseNo", warehouseNo);
        result.put("dataList", purchaseReturnList);
        return success(result);
    }

    @PostMapping("/commitReturn")
    @Operation(summary = "提交退货称重出库数据")
    @PreAuthorize("@ss.hasRole('scale')")
    @ApiAccessLog(operateType = UPDATE)
    public CommonResult<String> commitReturn(@RequestBody ReturnScaleBO data) {
        purchaseReturnService.commitReturnWeight(data);
        return success("success");
    }

    @GetMapping("/getReturnBatchInfo")
    @Operation(summary = "获取退货批次数据")
    @PreAuthorize("@ss.hasPermission('pss:purchase-return:getReturnBatchInfo')")
    @ApiAccessLog(operateType = GET)
    public CommonResult<List<PurchaseReturnBatchInfoVO>> getReturnBatchInfo(@RequestParam ("id") Long id) {
        List<PurchaseReturnBatchInfoVO> result = purchaseReturnService.getReturnBatchInfo(id);
        return success(result);
    }

    @PostMapping("/return")
    @Operation(summary = "退货")
    @PreAuthorize("@ss.hasPermission('pss:purchase-return:return')")
    public CommonResult<Boolean> returnGoods(@RequestBody PurchaseReturnSaveReqVO reqVO) {
        purchaseReturnService.returnGoods(reqVO);
        return success(true);
    }

    @GetMapping("getReturnDetails")
    @Operation(summary = "查看退货详情")
    @PreAuthorize("@ss.hasPermission('pss:purchase-return:getReturnDetails')")
    public CommonResult<PurchaseReturnRespVO> getReturnDetails(@RequestParam("id") Long id) {
        PurchaseReturnRespVO returnRespVO = purchaseReturnService.getReturnDetails(id);
        return success(returnRespVO);
    }
}