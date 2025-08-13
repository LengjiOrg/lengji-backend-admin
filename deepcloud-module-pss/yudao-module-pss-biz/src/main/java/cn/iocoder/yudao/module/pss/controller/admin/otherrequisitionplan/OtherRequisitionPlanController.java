package cn.iocoder.yudao.module.pss.controller.admin.otherrequisitionplan;

import cn.iocoder.yudao.framework.apilog.core.annotation.ApiAccessLog;
import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.excel.core.util.ExcelUtils;
import cn.iocoder.yudao.module.pss.controller.admin.otherrequisitionplan.vo.*;
import cn.iocoder.yudao.module.pss.service.otherrequisitionplan.OtherRequisitionPlanService;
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
@Tag(name = "管理后台 - 出库申请")
@RestController
@RequestMapping("/pss/other-requisition")
@Validated
public class OtherRequisitionPlanController {

    @Resource
    private OtherRequisitionPlanService otherRequisitionPlanService;

    @PostMapping("/create")
    @Operation(summary = "创建出库申请")
    @PreAuthorize("@ss.hasPermission('pss:other-requisition-plan:create')")
    public CommonResult<Integer> createOtherRequisitionPlan(@RequestBody OtherRequisitionPlanSaveReqVO createReqVO) {
        return success(otherRequisitionPlanService.createOtherRequisitionPlan(createReqVO));
    }

    @PostMapping("/update")
    @Operation(summary = "更新出库申请")
    @PreAuthorize("@ss.hasPermission('pss:other-requisition-plan:update')")
    public CommonResult<Boolean> updateOtherRequisitionPlan(@RequestBody OtherRequisitionPlanSaveReqVO updateReqVO) {
        otherRequisitionPlanService.updateOtherRequisitionPlan(updateReqVO);
        return success(true);
    }

    @GetMapping("/delete")
    @Operation(summary = "删除出库申请")
    @PreAuthorize("@ss.hasPermission('pss:other-requisition-plan:delete')")
    public CommonResult<Boolean> deleteOtherRequisitionPlan(@RequestParam("id") Integer id) {
        otherRequisitionPlanService.deleteOtherRequisitionPlan(id);
        return success(true);
    }

    @GetMapping("/distribute")
    @Operation(summary = "下发出库申请")
    @PreAuthorize("@ss.hasPermission('pss:other-requisition-plan:distribute')")
    public CommonResult<Boolean> distributeOtherRequisitionPlan(@RequestParam("id") Integer id) {
        otherRequisitionPlanService.distributeOtherRequisitionPlan(id);
        return success(true);
    }

    @GetMapping("/recall")
    @Operation(summary = "撤销出库申请")
    @PreAuthorize("@ss.hasPermission('pss:other-requisition-plan:recall')")
    public CommonResult<Boolean> recallOtherRequisitionPlan(@RequestParam("id") Integer id) {
        otherRequisitionPlanService.recallOtherRequisitionPlan(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得出库申请")
    @PreAuthorize("@ss.hasPermission('pss:other-requisition-plan:get')")
    public CommonResult<OtherRequisitionPlanRespVO> getOtherRequisitionPlan(@RequestParam("id") Integer id) {
        OtherRequisitionPlanRespVO otherRequisitionPlan = otherRequisitionPlanService.getOtherRequisitionPlan(id);
        return success(otherRequisitionPlan);
    }

    @GetMapping("/page")
    @Operation(summary = "获得出库申请分页")
    @PreAuthorize("@ss.hasPermission('pss:other-requisition-plan:page')")
    public CommonResult<PageResult<OtherRequisitionPlanRespVO>> getOtherRequisitionPlanPage(@Valid OtherRequisitionPlanPageReqVO pageReqVO) {
        PageResult<OtherRequisitionPlanRespVO> pageResult = otherRequisitionPlanService.getOtherRequisitionPlanPage(pageReqVO);
        return success(pageResult);
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出出库申请 Excel")
    @PreAuthorize("@ss.hasPermission('pss:other-requisition-plan:export-excel')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportOtherRequisitionPlanExcel(@Valid OtherRequisitionPlanPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<OtherRequisitionPlanRespVO> list = otherRequisitionPlanService.getOtherRequisitionPlanPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "出库申请.xls", "数据", OtherRequisitionPlanExportVO.class,
                        BeanUtils.toBean(list, OtherRequisitionPlanExportVO.class));
    }

    @GetMapping("/queryRequisition")
    @Operation(summary = "查询出库申请")
    @PreAuthorize("@ss.hasRole('scale')")
    @ApiAccessLog(operateType = GET)
    public CommonResult<Map<String, Object>> getRecentPlans() {
        Map<String, Object> map = new HashMap<>();
        map.put("dataList", otherRequisitionPlanService.getRecentOtherRequisitionPlans());
        return success(map);
    }

    @PostMapping("/commitRequisition")
    @Operation(summary = "提交出库申请数据")
    @PreAuthorize("@ss.hasRole('scale')")
    @ApiAccessLog(operateType = UPDATE)
    public CommonResult<String> commitWeight(@RequestBody OtherRequisitionScaleBO data) {
        otherRequisitionPlanService.commitRequisitionWeight(data);
        return success("success");
    }
}