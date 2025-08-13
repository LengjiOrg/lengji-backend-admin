package cn.iocoder.yudao.module.pss.controller.admin.inventorydaycount;

import cn.iocoder.yudao.framework.apilog.core.annotation.ApiAccessLog;
import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.excel.core.util.ExcelUtils;
import cn.iocoder.yudao.module.pss.controller.admin.inventorydaycount.vo.InventoryDayCountPageReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.inventorydaycount.vo.InventoryDayCountRespVO;
import cn.iocoder.yudao.module.pss.controller.admin.inventorydaycount.vo.InventoryDayCountSaveReqVO;
import cn.iocoder.yudao.module.pss.dal.dataobject.inventorydaycount.InventoryDayCountDO;
import cn.iocoder.yudao.module.pss.service.inventorydaycount.InventoryDayCountService;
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
@Tag(name = "管理后台 - 节点库存盘点明细")
@RestController
@RequestMapping("/pss/inventory-day-count")
@Validated
public class InventoryDayCountController {

    @Resource
    private InventoryDayCountService inventoryDayCountService;

    @PostMapping("/create")
    @Operation(summary = "创建节点库存盘点明细")
    @PreAuthorize("@ss.hasPermission('pss:inventory-day-count:create')")
    public CommonResult<Integer> createInventoryDayCount(@Valid @RequestBody InventoryDayCountSaveReqVO createReqVO) {
        return success(inventoryDayCountService.createInventoryDayCount(createReqVO));
    }

    @PostMapping("/update")
    @Operation(summary = "更新节点库存盘点明细")
    @PreAuthorize("@ss.hasPermission('pss:inventory-day-count:update')")
    public CommonResult<Boolean> updateInventoryDayCount(@Valid @RequestBody InventoryDayCountSaveReqVO updateReqVO) {
        inventoryDayCountService.updateInventoryDayCount(updateReqVO);
        return success(true);
    }

    @GetMapping("/delete")
    @Operation(summary = "删除节点库存盘点明细")
    @PreAuthorize("@ss.hasPermission('pss:inventory-day-count:delete')")
    public CommonResult<Boolean> deleteInventoryDayCount(@RequestParam("id") Integer id) {
        inventoryDayCountService.deleteInventoryDayCount(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得节点库存盘点明细")
    @PreAuthorize("@ss.hasPermission('pss:inventory-day-count:query')")
    public CommonResult<InventoryDayCountRespVO> getInventoryDayCount(@RequestParam("id") Integer id) {
        InventoryDayCountDO inventoryDayCount = inventoryDayCountService.getInventoryDayCount(id);
        return success(BeanUtils.toBean(inventoryDayCount, InventoryDayCountRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得节点库存盘点明细分页")
    @PreAuthorize("@ss.hasPermission('pss:inventory-day-count:query')")
    public CommonResult<PageResult<InventoryDayCountRespVO>> getInventoryDayCountPage(@Valid InventoryDayCountPageReqVO pageReqVO) {
        PageResult<InventoryDayCountRespVO> pageResult = inventoryDayCountService.getInventoryDayCountPage(pageReqVO);
        return success(pageResult);
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出节点库存盘点明细 Excel")
    @PreAuthorize("@ss.hasPermission('pss:inventory-day-count:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportInventoryDayCountExcel(@Valid InventoryDayCountPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<InventoryDayCountRespVO> list = inventoryDayCountService.getInventoryDayCountPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "节点库存盘点明细.xls", "数据", InventoryDayCountRespVO.class, list);
    }

}