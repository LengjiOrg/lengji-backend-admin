package cn.iocoder.yudao.module.pss.controller.admin.inventorycount;

import cn.iocoder.yudao.framework.apilog.core.annotation.ApiAccessLog;
import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.excel.core.util.ExcelUtils;
import cn.iocoder.yudao.module.pss.controller.admin.inventorycount.vo.InventoryCountPageReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.inventorycount.vo.InventoryCountRespVO;
import cn.iocoder.yudao.module.pss.controller.admin.inventorycount.vo.InventoryCountSaveReqVO;
import cn.iocoder.yudao.module.pss.dal.dataobject.inventorycount.InventoryCountDO;
import cn.iocoder.yudao.module.pss.service.inventorycount.InventoryCountService;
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
@Tag(name = "管理后台 - 仓库盘点任务")
@RestController
@RequestMapping("/pss/inventory-count")
@Validated
public class InventoryCountController {

    @Resource
    private InventoryCountService inventoryCountService;

    @PostMapping("/create")
    @Operation(summary = "创建仓库盘点任务")
    @PreAuthorize("@ss.hasPermission('pss:inventory-count:create')")
    public CommonResult<Long> createInventoryCount(@Valid @RequestBody InventoryCountSaveReqVO createReqVO) {
        return success(inventoryCountService.createInventoryCount(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新仓库盘点任务")
    @PreAuthorize("@ss.hasPermission('pss:inventory-count:update')")
    public CommonResult<Boolean> updateInventoryCount(@Valid @RequestBody InventoryCountSaveReqVO updateReqVO) {
        inventoryCountService.updateInventoryCount(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除仓库盘点任务")
    @PreAuthorize("@ss.hasPermission('pss:inventory-count:delete')")
    public CommonResult<Boolean> deleteInventoryCount(@RequestParam("id") Long id) {
        inventoryCountService.deleteInventoryCount(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得仓库盘点任务")
    @PreAuthorize("@ss.hasPermission('pss:inventory-count:get')")
    public CommonResult<InventoryCountRespVO> getInventoryCount(@RequestParam("id") Long id) {
        InventoryCountDO inventoryCount = inventoryCountService.getInventoryCount(id);
        return success(BeanUtils.toBean(inventoryCount, InventoryCountRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得仓库盘点任务分页")
    @PreAuthorize("@ss.hasPermission('pss:inventory-count:page')")
    public CommonResult<PageResult<InventoryCountRespVO>> getInventoryCountPage(@Valid InventoryCountPageReqVO pageReqVO) {
        PageResult<InventoryCountDO> pageResult = inventoryCountService.getInventoryCountPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, InventoryCountRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出仓库盘点任务 Excel")
    @PreAuthorize("@ss.hasPermission('pss:inventory-count:export-excel')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportInventoryCountExcel(@Valid InventoryCountPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<InventoryCountDO> list = inventoryCountService.getInventoryCountPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "仓库盘点任务.xls", "数据", InventoryCountRespVO.class,
                        BeanUtils.toBean(list, InventoryCountRespVO.class));
    }

}