package cn.iocoder.yudao.module.pss.controller.admin.distributeafternooninventory;

import cn.iocoder.yudao.framework.apilog.core.annotation.ApiAccessLog;
import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.excel.core.util.ExcelUtils;
import cn.iocoder.yudao.module.pss.controller.admin.distributeafternooninventory.vo.DistributeAfternoonInventoryPageReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.distributeafternooninventory.vo.DistributeAfternoonInventoryRespVO;
import cn.iocoder.yudao.module.pss.controller.admin.distributeafternooninventory.vo.DistributeAfternoonInventorySaveReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.distributeafternooninventorydetails.vo.DistributeAfternoonInventoryDetailsReqVO;
import cn.iocoder.yudao.module.pss.service.distributeafternooninventory.DistributeAfternoonInventoryService;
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
@Tag(name = "管理后台 - 午配库存")
@RestController
@RequestMapping("/pss/distribute-afternoon-inventory")
@Validated
public class DistributeAfternoonInventoryController {

    @Resource
    private DistributeAfternoonInventoryService distributeAfternoonInventoryService;

    @PostMapping("/create")
    @Operation(summary = "创建午配库存")
    @PreAuthorize("@ss.hasPermission('pss:distribute-afternoon-inventory:create')")
    public CommonResult<Integer> createDistributeAfternoonInventory(@RequestBody DistributeAfternoonInventorySaveReqVO createReqVO) {
        return success(distributeAfternoonInventoryService.createDistributeAfternoonInventory(createReqVO));
    }

    @PostMapping("/update")
    @Operation(summary = "更新午配库存")
    @PreAuthorize("@ss.hasPermission('pss:distribute-afternoon-inventory:update')")
    public CommonResult<Boolean> updateDistributeAfternoonInventory(@RequestBody DistributeAfternoonInventorySaveReqVO updateReqVO) {
        distributeAfternoonInventoryService.updateDistributeAfternoonInventory(updateReqVO);
        return success(true);
    }

    @GetMapping("/delete")
    @Operation(summary = "删除午配库存")
    @PreAuthorize("@ss.hasPermission('pss:distribute-afternoon-inventory:delete')")
    public CommonResult<Boolean> deleteDistributeAfternoonInventory(@RequestParam("id") Integer id) {
        distributeAfternoonInventoryService.deleteDistributeAfternoonInventory(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得午配库存")
    @PreAuthorize("@ss.hasPermission('pss:distribute-afternoon-inventory:query')")
    public CommonResult<DistributeAfternoonInventoryRespVO> getDistributeAfternoonInventory(DistributeAfternoonInventoryDetailsReqVO reqVO) {
        DistributeAfternoonInventoryRespVO distributeAfternoonInventory = distributeAfternoonInventoryService.getDistributeAfternoonInventory(reqVO);
        return success(distributeAfternoonInventory);
    }

    @GetMapping("/page")
    @Operation(summary = "获得午配库存分页")
    @PreAuthorize("@ss.hasPermission('pss:distribute-afternoon-inventory:query')")
    public CommonResult<PageResult<DistributeAfternoonInventoryRespVO>> getDistributeAfternoonInventoryPage(@Valid DistributeAfternoonInventoryPageReqVO pageReqVO) {
        PageResult<DistributeAfternoonInventoryRespVO> pageResult = distributeAfternoonInventoryService.getDistributeAfternoonInventoryPage(pageReqVO);
        return success(pageResult);
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出午配库存 Excel")
    @PreAuthorize("@ss.hasPermission('pss:distribute-afternoon-inventory:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportDistributeAfternoonInventoryExcel(@Valid DistributeAfternoonInventoryPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<DistributeAfternoonInventoryRespVO> list = distributeAfternoonInventoryService.getDistributeAfternoonInventoryPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "午配库存.xls", "数据", DistributeAfternoonInventoryRespVO.class, list);
    }

}