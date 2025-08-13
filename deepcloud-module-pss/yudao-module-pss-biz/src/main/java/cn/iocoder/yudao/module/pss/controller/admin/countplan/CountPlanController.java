package cn.iocoder.yudao.module.pss.controller.admin.countplan;

import cn.iocoder.yudao.framework.apilog.core.annotation.ApiAccessLog;
import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.excel.core.util.ExcelUtils;
import cn.iocoder.yudao.module.pss.controller.admin.countplan.vo.*;
import cn.iocoder.yudao.module.pss.controller.admin.inventorycountdetails.vo.InventoryCountScaleBO;
import cn.iocoder.yudao.module.pss.service.countplan.CountPlanService;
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
import java.util.Map;

import static cn.iocoder.yudao.framework.apilog.core.enums.OperateTypeEnum.*;
import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

/**
 * @author Administrator
 */
@Tag(name = "管理后台 - 仓库盘点管理")
@RestController
@RequestMapping("/pss/count-plan")
@Validated
public class CountPlanController {

    @Resource
    private CountPlanService countPlanService;

    @PostMapping("/create")
    @Operation(summary = "创建盘点计划")
    @PreAuthorize("@ss.hasPermission('pss:count-plan:create')")
    public CommonResult<Long> createCountPlan(@Valid @RequestBody CountPlanSaveReqVO createReqVO) {
        return success(countPlanService.createCountPlan(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新盘点计划")
    @PreAuthorize("@ss.hasPermission('pss:count-plan:update')")
    public CommonResult<Boolean> updateCountPlan(@Valid @RequestBody CountPlanSaveReqVO updateReqVO) {
        countPlanService.updateCountPlan(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除盘点计划")
    @PreAuthorize("@ss.hasPermission('pss:count-plan:delete')")
    public CommonResult<Boolean> deleteCountPlan(@RequestParam("id") Long id) {
        countPlanService.deleteCountPlan(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得盘点计划")
    @PreAuthorize("@ss.hasPermission('pss:count-plan:get')")
    public CommonResult<CountPlanRespVO> getCountPlan(@RequestParam("id") Long id) {
        CountPlanRespVO countPlan = countPlanService.getCountPlan(id);
        return success(countPlan);
    }

    @GetMapping("/page")
    @Operation(summary = "获得盘点计划分页")
    @PreAuthorize("@ss.hasPermission('pss:count-plan:page')")
    public CommonResult<PageResult<CountPlanRespVO>> getCountPlanPage(@Valid CountPlanPageReqVO pageReqVO) {
        PageResult<CountPlanRespVO> pageResult = countPlanService.getCountPlanPage(pageReqVO);
        return success(pageResult);
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出盘点计划 Excel")
    @PreAuthorize("@ss.hasPermission('pss:count-plan:export-excel')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportCountPlanExcel(@Valid CountPlanPageReqVO pageReqVO, HttpServletResponse response) throws IOException {
        List<CountPlanRespVO> list = countPlanService.getCountPlanWithoutPage(pageReqVO);
        // 导出 Excel
        ExcelUtils.write(response, "盘点计划.xls", "数据", CountPlanExportVO.class, BeanUtils.toBean(list, CountPlanExportVO.class));
    }

    @GetMapping("/start")
    @Operation(summary = "启动盘点计划")
    @PreAuthorize("@ss.hasPermission('pss:count-plan:start')")
    public CommonResult<Boolean> startCountPlan(@RequestParam("id") Long id) {
        countPlanService.startCountPlan(id);
        return success(true);
    }

    @GetMapping("/cancel")
    @Operation(summary = "取消盘点计划")
    @PreAuthorize("@ss.hasPermission('pss:count-plan:cancel')")
    public CommonResult<Boolean> cancelCountPlan(@RequestParam("id") Long id) {
        countPlanService.cancelCountPlan(id);
        return success(true);
    }

    @GetMapping("/queryCountingTask")
    @Operation(summary = "查询仓库盘点任务列表")
    @PreAuthorize("@ss.hasRole('scale')")
    @ApiAccessLog(operateType = GET)
    public CommonResult<Map<String, Object>> queryCountingTask(@RequestParam("warehouseNo") String warehouseNo) {
        Map<String, Object> result = countPlanService.queryCountingTask(warehouseNo);
        return success(result);
    }

    @PostMapping("/commitCounting")
    @Operation(summary = "提交物料盘点数据")
    @PreAuthorize("@ss.hasRole('scale')")
    @ApiAccessLog(operateType = UPDATE)
    public CommonResult<String> commitCounting(@RequestBody InventoryCountScaleBO data) {
        countPlanService.commitCounting(data);
        return success("success");
    }

    @PostMapping("/updateCountingTask")
    @Operation(summary = "更新仓库盘点任务状态")
    public CommonResult<Boolean> updateCountingTask(@RequestBody CountPlanUpdateReqVO updateReqVO) {
        countPlanService.updateCountingTask(updateReqVO);
        return success(true);
    }

}