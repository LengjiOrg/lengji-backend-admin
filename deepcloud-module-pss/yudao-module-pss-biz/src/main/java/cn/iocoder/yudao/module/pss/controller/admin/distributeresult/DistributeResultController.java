package cn.iocoder.yudao.module.pss.controller.admin.distributeresult;

import cn.iocoder.yudao.framework.apilog.core.annotation.ApiAccessLog;
import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.module.pss.controller.admin.distributeresult.vo.*;
import cn.iocoder.yudao.module.pss.service.disributeresult.DistributeResultService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static cn.iocoder.yudao.framework.apilog.core.enums.OperateTypeEnum.GET;
import static cn.iocoder.yudao.framework.apilog.core.enums.OperateTypeEnum.UPDATE;
import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

/**
 * @author Administrator
 */
@Tag(name = "管理后台 - 分拣")
@RestController
@RequestMapping("/pss/distribute-result")
@Validated
@Slf4j
public class DistributeResultController {

    @Resource
    private DistributeResultService distributeResultService;

    @GetMapping("/getDistributeBranchLine")
    @Operation(summary = "获取分拣线路")
    @PreAuthorize("@ss.hasRole('scale')")
    @ApiAccessLog(operateType = GET)
    public CommonResult<List<DistributeBranchLineVO>> getDistributeBranchLine() {
        List<DistributeBranchLineVO> result = distributeResultService.getDistributeBranchLine();
        return success(result);
    }

    @PostMapping("/queryDistributeResultSummary")
    @Operation(summary = "分拣数据总览")
    @PreAuthorize("@ss.hasRole('scale')")
    @ApiAccessLog(operateType = GET)
    public CommonResult<List<DistributeResultScaleSummaryRespVO>> queryDistributeResultSummary(@Valid @RequestBody DistributeResultScaleSummaryReqVO reqVO) {
        List<DistributeResultScaleSummaryRespVO> result = distributeResultService.queryDistributeResultSummary(reqVO);
        return success(result);
    }

    @PostMapping("/queryDistributeDetails")
    @Operation(summary = "分拣详情列表")
    @PreAuthorize("@ss.hasRole('scale')")
    @ApiAccessLog(operateType = GET)
    public CommonResult<List<DistributeResultDetailsScaleRespVO>> queryDistributeDetails(@Valid @RequestBody DistributeResultDetailsScaleReqVO reqVO) {
        List<DistributeResultDetailsScaleRespVO> result = distributeResultService.queryDistributeDetails(reqVO);
        return success(result);
    }

    @PostMapping("/commitDistributeResult")
    @Operation(summary = "提交分拣结果")
    @PreAuthorize("@ss.hasRole('scale')")
    @ApiAccessLog(operateType = UPDATE)
    public CommonResult<Boolean> commitDistributeResult(@Valid @RequestBody DistributeResultScaleReqVO reqVO) {
        distributeResultService.commitDistributeResult(reqVO);
        return success(true);
    }

    @PostMapping("/endDistributeResult")
    @Operation(summary = "分拣完毕")
    @PreAuthorize("@ss.hasRole('scale')")
    @ApiAccessLog(operateType = UPDATE)
    public CommonResult<Boolean> endDistributeResult(@RequestBody DistributeResultScaleReqVO reqVO) {
        distributeResultService.endDistributeResult(reqVO);
        return success(true);
    }

}