package cn.iocoder.yudao.module.pss.controller.admin.inventorydaysnapshot;

import cn.iocoder.yudao.framework.apilog.core.annotation.ApiAccessLog;
import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.excel.core.util.ExcelUtils;
import cn.iocoder.yudao.module.pss.controller.admin.inventorydaysnapshot.vo.*;
import cn.iocoder.yudao.module.pss.dal.mysql.inventorydaysnapshot.InventoryDaySnapshotMapper;
import cn.iocoder.yudao.module.pss.service.inventorydaysnapshot.InventoryDaySnapshotService;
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
 * @author cheng
 */
@Tag(name = "管理后台 - 物料日盘库存量快照明细")
@RestController
@RequestMapping("/pss/inventory-day-snapshot")
@Validated
public class InventoryDaySnapshotController {

    @Resource
    private InventoryDaySnapshotService inventoryDaySnapshotService;

    @Resource
    private InventoryDaySnapshotMapper inventoryDaySnapshotMapper;

    @GetMapping("/page")
    @Operation(summary = "获得物料日盘库存量快照明细")
    @PreAuthorize("@ss.hasPermission('pss:inventory-day-snapshot:query')")
    public CommonResult<InventoryDaySnapshotRespVO> getInventoryDaySnapshot(@Valid InventoryDaySnapshotReqVO pageReqVO) {
        InventoryDaySnapshotRespVO result = inventoryDaySnapshotService.getInventoryDaySnapshot(pageReqVO);
        return success(result);
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出物料日盘库存量快照明细 Excel")
    @PreAuthorize("@ss.hasPermission('pss:inventory-day-snapshot:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportInventoryDaySnapshotExcel(@Valid InventoryDaySnapshotReqVO pageReqVO,
                                                HttpServletResponse response) throws IOException {
        List<InventoryDaySnapshotRespInfoVO> inventoryDaySnapshotInfoList = inventoryDaySnapshotService.getInventoryDaySnapshotInfoList(pageReqVO);
        // 导出 Excel
        ExcelUtils.write(response, "物料日盘库存量快照明细.xls", "数据", InventoryDaySnapshotRespInfoVO.class,
                inventoryDaySnapshotInfoList);
    }

    @PostMapping("/update")
    @Operation(summary = "更新节点库存盘点明细详情")
    @PreAuthorize("@ss.hasPermission('pss:inventory-day-count-details:update')")
    public CommonResult<Boolean> updateInventoryDaySnapshot(@RequestBody InventoryDaySnapshotUpdateReqVO updateReqVO) {
        inventoryDaySnapshotService.updateInventoryDaySnapshot(updateReqVO);
        return success(true);
    }

    @GetMapping("/list")
    @Operation(summary = "获得节点库存盘点明细详情")
    @PreAuthorize("@ss.hasPermission('pss:inventory-day-snapshot:query')")
    public CommonResult<List<InventoryDayCountDetailsRespVO>> getInventoryDayCountDetailsList(@Valid InventoryDaySnapshotReqVO pageReqVO) {
        List<InventoryDayCountDetailsRespVO> result = inventoryDaySnapshotMapper.selectByInfo(pageReqVO);
        return success(result);
    }

    @GetMapping("/export-day-count-excel")
    @Operation(summary = "导出节点库存盘点明细 Excel")
    @PreAuthorize("@ss.hasPermission('pss:inventory-day-snapshot:export-day-count-excel')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportInventoryDayCountDetailsExcel(@Valid InventoryDaySnapshotReqVO reqVO, HttpServletResponse response) throws IOException {
        List<InventoryDayCountDetailsRespVO> respVOList = inventoryDaySnapshotMapper.selectByInfo(reqVO);
        // 导出 Excel
        ExcelUtils.write(response, "节点库存盘点明细.xls", "数据", InventoryDayCountDetailsRespVO.class, respVOList);
    }

}