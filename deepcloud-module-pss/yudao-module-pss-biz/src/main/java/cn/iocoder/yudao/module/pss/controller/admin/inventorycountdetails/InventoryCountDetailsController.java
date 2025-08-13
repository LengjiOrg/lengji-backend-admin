package cn.iocoder.yudao.module.pss.controller.admin.inventorycountdetails;

import cn.iocoder.yudao.framework.apilog.core.annotation.ApiAccessLog;
import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.excel.core.util.ExcelUtils;
import cn.iocoder.yudao.module.pss.controller.admin.inventorycountdetails.vo.InventoryCountDetailsExportVO;
import cn.iocoder.yudao.module.pss.controller.admin.inventorycountdetails.vo.InventoryCountDetailsReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.inventorycountdetails.vo.InventoryCountDetailsRespVO;
import cn.iocoder.yudao.module.pss.controller.admin.inventorycountdetails.vo.InventoryCountDetailsSaveReqVO;
import cn.iocoder.yudao.module.pss.service.inventorycountdetails.InventoryCountDetailsService;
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
@Tag(name = "管理后台 - 仓库盘点物料明细")
@RestController
@RequestMapping("/pss/inventory-count-details")
@Validated
public class InventoryCountDetailsController {

    @Resource
    private InventoryCountDetailsService inventoryCountDetailsService;

    @PostMapping("/update")
    @Operation(summary = "更新仓库盘点物料明细")
    @PreAuthorize("@ss.hasPermission('pss:inventory-count-details:update')")
    public CommonResult<Boolean> updateInventoryCountDetails(@RequestBody InventoryCountDetailsSaveReqVO updateReqVO) {
        inventoryCountDetailsService.updateInventoryCountDetails(updateReqVO);
        return success(true);
    }

    @GetMapping("/delete")
    @Operation(summary = "删除仓库盘点物料明细")
    @PreAuthorize("@ss.hasPermission('pss:inventory-count-details:delete')")
    public CommonResult<Boolean> deleteInventoryCountDetails(@RequestParam("id") Long id) {
        inventoryCountDetailsService.deleteInventoryCountDetails(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得仓库盘点物料明细")
    @PreAuthorize("@ss.hasPermission('pss:inventory-count-details:get')")
    public CommonResult<InventoryCountDetailsRespVO> getInventoryCountDetails(@RequestParam("id") Long id) {
        InventoryCountDetailsRespVO respVO = inventoryCountDetailsService.getInventoryCountDetails(id);
        return success(respVO);
    }

    @GetMapping("/list")
    @Operation(summary = "获得仓库盘点物料明细列表")
    @PreAuthorize("@ss.hasPermission('pss:inventory-count-details:list')")
    public CommonResult<List<InventoryCountDetailsRespVO>> getInventoryCountDetailsList(@Valid InventoryCountDetailsReqVO reqVO) {
        List<InventoryCountDetailsRespVO> result = inventoryCountDetailsService.getInventoryCountDetailsList(reqVO);
        return success(result);
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出仓库盘点物料明细 Excel")
    @PreAuthorize("@ss.hasPermission('pss:inventory-count-details:export-excel')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportInventoryCountDetailsExcel(@Valid InventoryCountDetailsReqVO reqVO,
              HttpServletResponse response) throws IOException {
        List<InventoryCountDetailsRespVO> list = inventoryCountDetailsService.getInventoryCountDetailsList(reqVO);
        // 导出 Excel
        ExcelUtils.write(response, "仓库盘点物料明细.xls", "数据", InventoryCountDetailsExportVO.class, BeanUtils.toBean(list, InventoryCountDetailsExportVO.class));
    }

}