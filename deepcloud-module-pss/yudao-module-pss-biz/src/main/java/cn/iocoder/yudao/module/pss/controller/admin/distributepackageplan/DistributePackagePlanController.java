package cn.iocoder.yudao.module.pss.controller.admin.distributepackageplan;

import cn.iocoder.yudao.framework.apilog.core.annotation.ApiAccessLog;
import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.excel.core.util.ExcelUtils;
import cn.iocoder.yudao.module.pss.controller.admin.distributepackageplan.vo.DistributePackagePlanReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.distributepackageplan.vo.DistributePackagePlanRespVO;
import cn.iocoder.yudao.module.pss.controller.admin.distributepackageplan.vo.DistributePackagePlanSaveReqVO;
import cn.iocoder.yudao.module.pss.service.distributepackageplan.DistributePackagePlanService;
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
@Tag(name = "管理后台 - 早配结果包装计划")
@RestController
@RequestMapping("/pss/distribute-package-plan")
@Validated
public class DistributePackagePlanController {

    @Resource
    private DistributePackagePlanService distributePackagePlanService;

    @PostMapping("/create")
    @Operation(summary = "创建早配结果包装计划")
    @PreAuthorize("@ss.hasPermission('pss:distribute-package-plan:create')")
    public CommonResult<Integer> createDistributePackagePlan(@Valid @RequestBody DistributePackagePlanSaveReqVO createReqVO) {
        return success(distributePackagePlanService.createDistributePackagePlan(createReqVO));
    }

    @PostMapping("/update")
    @Operation(summary = "更新早配结果包装计划")
    @PreAuthorize("@ss.hasPermission('pss:distribute-package-plan:update')")
    public CommonResult<Boolean> updateDistributePackagePlan(@Valid @RequestBody DistributePackagePlanSaveReqVO updateReqVO) {
        distributePackagePlanService.updateDistributePackagePlan(updateReqVO);
        return success(true);
    }

    @GetMapping("/delete")
    @Operation(summary = "删除早配结果包装计划")
    @PreAuthorize("@ss.hasPermission('pss:distribute-package-plan:delete')")
    public CommonResult<Boolean> deleteDistributePackagePlan(@RequestParam("id") Integer id) {
        distributePackagePlanService.deleteDistributePackagePlan(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得早配结果包装计划")
    @PreAuthorize("@ss.hasPermission('pss:distribute-package-plan:query')")
    public CommonResult<DistributePackagePlanRespVO> getDistributePackagePlan(@RequestParam("id") Integer id) {
        DistributePackagePlanRespVO distributePackagePlan = distributePackagePlanService.getDistributePackagePlan(id);
        return success(distributePackagePlan);
    }

    @GetMapping("/list")
    @Operation(summary = "获得早配结果包装计划分页")
    @PreAuthorize("@ss.hasPermission('pss:distribute-package-plan:query')")
    public CommonResult<List<DistributePackagePlanRespVO>> getDistributePackagePlanList(@Valid DistributePackagePlanReqVO pageReqVO) {
        List<DistributePackagePlanRespVO> result = distributePackagePlanService.getDistributePackagePlanList(pageReqVO);
        return success(result);
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出早配结果包装计划 Excel")
    @PreAuthorize("@ss.hasPermission('pss:distribute-package-plan:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportDistributePackagePlanExcel(@Valid DistributePackagePlanReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<DistributePackagePlanRespVO> list = distributePackagePlanService.getDistributePackagePlanList(pageReqVO);
        // 导出 Excel
        ExcelUtils.write(response, "早配结果包装计划.xls", "数据", DistributePackagePlanRespVO.class,
                        BeanUtils.toBean(list, DistributePackagePlanRespVO.class));
    }

}