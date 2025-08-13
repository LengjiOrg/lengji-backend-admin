package cn.iocoder.yudao.module.pss.controller.admin.inventory;

import cn.iocoder.yudao.framework.apilog.core.annotation.ApiAccessLog;
import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.excel.core.util.ExcelUtils;
import cn.iocoder.yudao.module.pss.controller.admin.inventory.vo.*;
import cn.iocoder.yudao.module.pss.service.inventory.InventoryService;
import io.swagger.v3.oas.annotations.Operation;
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

import static cn.iocoder.yudao.framework.apilog.core.enums.OperateTypeEnum.EXPORT;
import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

/**
 * @author Administrator
 */
@Tag(name = "管理后台 - 物料库存")
@RestController
@RequestMapping("/pss/inventory")
@Validated
public class InventoryController {

    @Resource
    private InventoryService inventoryService;

    @GetMapping("/list")
    @Operation(summary = "获得物料库存")
    @PreAuthorize("@ss.hasPermission('pss:inventory:list')")
    public CommonResult<List<InventoryRespVO>> getInventoryList(@Valid InventoryReqVO reqVO) {
        List<InventoryRespVO> result = inventoryService.getInventoryList(reqVO);
        return success(result);
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出物料库存 Excel")
    @PreAuthorize("@ss.hasPermission('pss:inventory:export-excel')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportInventoryExcel(@Valid InventoryReqVO reqVO,
                                     HttpServletResponse response) throws IOException {
        List<InventoryRespVO> list = inventoryService.getInventoryList(reqVO);
        // 导出 Excel
        ExcelUtils.write(response, "物料库存.xls", "数据", InventoryExportVO.class,
                BeanUtils.toBean(list, InventoryExportVO.class));
    }

    @PostMapping("/material/query")
    @Operation(summary = "查询物料实时库存")
    @PreAuthorize("@ss.hasRole('scale')")
    public CommonResult<Map<String, Object>> getMaterialInventory(@RequestBody InventoryScaleReqVO inventoryScaleReqVO) {
        List<InventoryScaleVO> list = inventoryService.getMaterialInventory(inventoryScaleReqVO);
        Map<String, Object> map = new HashMap<>(16);
        map.put("warehouseNo", inventoryScaleReqVO.getWarehouseNo());
        map.put("dataList", list);
        return success(map);
    }
}