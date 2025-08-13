package cn.iocoder.yudao.module.pss.controller.admin.inventorylinesetting;

import cn.iocoder.yudao.framework.apilog.core.annotation.ApiAccessLog;
import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.excel.core.util.ExcelUtils;
import cn.iocoder.yudao.module.pss.controller.admin.inventorylinesetting.vo.InventoryLineSettingPageReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.inventorylinesetting.vo.InventoryLineSettingRespVO;
import cn.iocoder.yudao.module.pss.controller.admin.inventorylinesetting.vo.InventoryLineSettingSaveReqVO;
import cn.iocoder.yudao.module.pss.service.inventorylinesetting.InventoryLineSettingService;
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
@Tag(name = "管理后台 - 库存红黄线设置")
@RestController
@RequestMapping("/pss/inventory-line-setting")
@Validated
public class InventoryLineSettingController {

    @Resource
    private InventoryLineSettingService inventoryLineSettingService;

    @PostMapping("/create")
    @Operation(summary = "创建库存红黄线设置")
    @PreAuthorize("@ss.hasPermission('pss:inventory-line-setting:create')")
    public CommonResult<Boolean> createInventoryLineSetting(@Valid @RequestBody InventoryLineSettingSaveReqVO createReqVO) {
        inventoryLineSettingService.createInventoryLineSetting(createReqVO);
        return success(true);
    }

    @PostMapping("/update")
    @Operation(summary = "更新库存红黄线设置")
    @PreAuthorize("@ss.hasPermission('pss:inventory-line-setting:update')")
    public CommonResult<Boolean> updateInventoryLineSetting(@Valid @RequestBody InventoryLineSettingSaveReqVO updateReqVO) {
        inventoryLineSettingService.updateInventoryLineSetting(updateReqVO);
        return success(true);
    }

    @GetMapping("/delete")
    @Operation(summary = "删除库存红黄线设置")
    @PreAuthorize("@ss.hasPermission('pss:inventory-line-setting:delete')")
    public CommonResult<Boolean> deleteInventoryLineSetting(@RequestParam("id") Integer id) {
        inventoryLineSettingService.deleteInventoryLineSetting(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得库存红黄线设置")
    @PreAuthorize("@ss.hasPermission('pss:inventory-line-setting:query')")
    public CommonResult<InventoryLineSettingRespVO> getInventoryLineSetting(@RequestParam("id") Integer id) {
        InventoryLineSettingRespVO inventoryLineSetting = inventoryLineSettingService.getInventoryLineSetting(id);
        return success(inventoryLineSetting);
    }

    @GetMapping("/page")
    @Operation(summary = "获得库存红黄线设置分页")
    @PreAuthorize("@ss.hasPermission('pss:inventory-line-setting:query')")
    public CommonResult<PageResult<InventoryLineSettingRespVO>> getInventoryLineSettingPage(@Valid InventoryLineSettingPageReqVO pageReqVO) {
        PageResult<InventoryLineSettingRespVO> pageResult = inventoryLineSettingService.getInventoryLineSettingPage(pageReqVO);
        return success(pageResult);
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出库存红黄线设置 Excel")
    @PreAuthorize("@ss.hasPermission('pss:inventory-line-setting:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportInventoryLineSettingExcel(@Valid InventoryLineSettingPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<InventoryLineSettingRespVO> list = inventoryLineSettingService.getInventoryLineSettingPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "库存红黄线设置.xls", "数据", InventoryLineSettingRespVO.class, list);
    }

}