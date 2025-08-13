package cn.iocoder.yudao.module.pss.controller.admin.otherrequisitionplandetail;

import cn.iocoder.yudao.framework.apilog.core.annotation.ApiAccessLog;
import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.excel.core.util.ExcelUtils;
import cn.iocoder.yudao.module.pss.controller.admin.otherrequisitionplandetail.vo.OtherRequisitionPlanDetailReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.otherrequisitionplandetail.vo.OtherRequisitionPlanDetailRespVO;
import cn.iocoder.yudao.module.pss.controller.admin.otherrequisitionplandetail.vo.OtherRequisitionPlanDetailSaveReqVO;
import cn.iocoder.yudao.module.pss.dal.dataobject.otherrequisitionplandetail.OtherRequisitionPlanDetailDO;
import cn.iocoder.yudao.module.pss.service.otherrequisitionplandetail.OtherRequisitionPlanDetailService;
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
@Tag(name = "管理后台 - 出库申请详情")
@RestController
@RequestMapping("/pss/other-requisition-plan-detail")
@Validated
public class OtherRequisitionPlanDetailController {

    @Resource
    private OtherRequisitionPlanDetailService otherRequisitionPlanDetailService;

    @PostMapping("/create")
    @Operation(summary = "创建出库申请详情")
    @PreAuthorize("@ss.hasPermission('pss:other-requisition-plan-detail:create')")
    public CommonResult<Integer> createOtherRequisitionPlanDetail(@Valid @RequestBody OtherRequisitionPlanDetailSaveReqVO createReqVO) {
        return success(otherRequisitionPlanDetailService.createOtherRequisitionPlanDetail(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新出库申请详情")
    @PreAuthorize("@ss.hasPermission('pss:other-requisition-plan-detail:update')")
    public CommonResult<Boolean> updateOtherRequisitionPlanDetail(@Valid @RequestBody OtherRequisitionPlanDetailSaveReqVO updateReqVO) {
        otherRequisitionPlanDetailService.updateOtherRequisitionPlanDetail(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除出库申请详情")
    @PreAuthorize("@ss.hasPermission('pss:other-requisition-plan-detail:delete')")
    public CommonResult<Boolean> deleteOtherRequisitionPlanDetail(@RequestParam("id") Integer id) {
        otherRequisitionPlanDetailService.deleteOtherRequisitionPlanDetail(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得出库申请详情")
    @PreAuthorize("@ss.hasPermission('pss:other-requisition-plan-detail:get')")
    public CommonResult<OtherRequisitionPlanDetailRespVO> getOtherRequisitionPlanDetail(@RequestParam("id") Integer id) {
        OtherRequisitionPlanDetailDO otherRequisitionPlanDetail = otherRequisitionPlanDetailService.getOtherRequisitionPlanDetail(id);
        return success(BeanUtils.toBean(otherRequisitionPlanDetail, OtherRequisitionPlanDetailRespVO.class));
    }

    @GetMapping("/list")
    @Operation(summary = "获得出库申请详情")
    @PreAuthorize("@ss.hasPermission('pss:other-requisition-plan-detail:list')")
    public CommonResult<List<OtherRequisitionPlanDetailRespVO>> getOtherRequisitionPlanDetailList(@Valid OtherRequisitionPlanDetailReqVO pageReqVO) {
        List<OtherRequisitionPlanDetailRespVO> result = otherRequisitionPlanDetailService.getOtherRequisitionPlanDetailList(pageReqVO);
        return success(result);
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出出库申请详情 Excel")
    @PreAuthorize("@ss.hasPermission('pss:other-requisition-plan-detail:export-excel')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportOtherRequisitionPlanDetailExcel(@Valid OtherRequisitionPlanDetailReqVO reqVO,
              HttpServletResponse response) throws IOException {
        List<OtherRequisitionPlanDetailRespVO> list = otherRequisitionPlanDetailService.getOtherRequisitionPlanDetailList(reqVO);
        // 导出 Excel
        ExcelUtils.write(response, "出库申请详情.xls", "数据", OtherRequisitionPlanDetailRespVO.class,
                        BeanUtils.toBean(list, OtherRequisitionPlanDetailRespVO.class));
    }

}