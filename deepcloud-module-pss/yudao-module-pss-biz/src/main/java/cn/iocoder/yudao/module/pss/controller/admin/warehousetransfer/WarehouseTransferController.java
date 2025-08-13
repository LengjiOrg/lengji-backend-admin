package cn.iocoder.yudao.module.pss.controller.admin.warehousetransfer;

import cn.iocoder.yudao.framework.apilog.core.annotation.ApiAccessLog;
import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.excel.core.util.ExcelUtils;
import cn.iocoder.yudao.module.pss.controller.admin.warehousetransfer.vo.*;
import cn.iocoder.yudao.module.pss.service.warehousetransfer.WarehouseTransferService;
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

import static cn.iocoder.yudao.framework.apilog.core.enums.OperateTypeEnum.*;
import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

/**
 * @author Administrator
 */
@Tag(name = "管理后台 - 调拨计划单")
@RestController
@RequestMapping("/pss/warehouse-transfer")
@Validated
public class WarehouseTransferController {

    @Resource
    private WarehouseTransferService warehouseTransferService;

    @PostMapping("/create")
    @Operation(summary = "创建调拨计划单")
    @PreAuthorize("@ss.hasPermission('pss:warehouse-transfer:create')")
    public CommonResult<Integer> createWarehouseTransfer(@RequestBody WarehouseTransferSaveReqVO createReqVO) {
        return success(warehouseTransferService.createWarehouseTransfer(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新调拨计划单")
    @PreAuthorize("@ss.hasPermission('pss:warehouse-transfer:update')")
    public CommonResult<Boolean> updateWarehouseTransfer(@RequestBody WarehouseTransferSaveReqVO updateReqVO) {
        warehouseTransferService.updateWarehouseTransfer(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除调拨计划单")
    @PreAuthorize("@ss.hasPermission('pss:warehouse-transfer:delete')")
    public CommonResult<Boolean> deleteWarehouseTransfer(@RequestParam("id") Integer id) {
        warehouseTransferService.deleteWarehouseTransfer(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得调拨计划单")
    @PreAuthorize("@ss.hasPermission('pss:warehouse-transfer:get')")
    public CommonResult<WarehouseTransferRespVO> getWarehouseTransfer(@RequestParam("id") Integer id) {
        WarehouseTransferRespVO result = warehouseTransferService.getWarehouseTransfer(id);
        return success(result);
    }

    @GetMapping("/page")
    @Operation(summary = "获得调拨计划单分页")
    @PreAuthorize("@ss.hasPermission('pss:warehouse-transfer:query')")
    public CommonResult<PageResult<WarehouseTransferRespVO>> getWarehouseTransferPage(@Valid WarehouseTransferPageReqVO pageReqVO) {
        PageResult<WarehouseTransferRespVO> pageResult = warehouseTransferService.getWarehouseTransferPage(pageReqVO);
        return success(pageResult);
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出调拨计划单 Excel")
    @PreAuthorize("@ss.hasPermission('pss:warehouse-transfer:export-excel')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportWarehouseTransferExcel(@Valid WarehouseTransferPageReqVO pageReqVO,
                                             HttpServletResponse response) throws IOException {
        List<WarehouseTransferRespVO> list = warehouseTransferService.getWarehouseTransferPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "调拨计划单.xls", "数据", WarehouseTransferExportVO.class,
                BeanUtils.toBean(list, WarehouseTransferExportVO.class));
    }

    @GetMapping("/queryTransfer")
    @Operation(summary = "查询调拨计划单")
    @PreAuthorize("@ss.hasRole('scale')")
    @ApiAccessLog(operateType = GET)
    public CommonResult<Map<String, Object>> queryTransfer(@RequestParam("warehouseNo") String warehouseNo) {
        var result = new HashMap<String, Object>(8);
        List<WarehouseTransferScaleVO> transferDOList = warehouseTransferService.queryByWarehouse(warehouseNo);
        result.put("dataList", transferDOList);
        return success(result);
    }

    @PostMapping("/commitTransfer")
    @Operation(summary = "提交调拨称重入库数据")
    @PreAuthorize("@ss.hasRole('scale')")
    @ApiAccessLog(operateType = UPDATE)
    public CommonResult<String> commitDelivery(@RequestBody TransferScaleBO data) {
        warehouseTransferService.commitTransferWeight(data);
        return success("success");
    }
}