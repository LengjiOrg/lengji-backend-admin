package cn.iocoder.yudao.module.pss.controller.admin.weightdetails;

import cn.iocoder.yudao.framework.apilog.core.annotation.ApiAccessLog;
import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.excel.core.util.ExcelUtils;
import cn.iocoder.yudao.module.pss.controller.admin.weightdetails.vo.WeightDetailsPageReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.weightdetails.vo.WeightDetailsRespVO;
import cn.iocoder.yudao.module.pss.controller.admin.weightdetails.vo.WeightDetailsSaveReqVO;
import cn.iocoder.yudao.module.pss.dal.dataobject.weightdetails.WeightDetailsDO;
import cn.iocoder.yudao.module.pss.service.weightdetails.WeightDetailsService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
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

@Tag(name = "管理后台 - 称重明细")
@RestController
@RequestMapping("/pss/weight-details")
@Validated
public class WeightDetailsController {

    @Resource
    private WeightDetailsService weightDetailsService;

    @PostMapping("/create")
    @Operation(summary = "创建称重明细")
    @PreAuthorize("@ss.hasPermission('pss:weight-details:create')")
    public CommonResult<Integer> createWeightDetails(@Valid @RequestBody WeightDetailsSaveReqVO createReqVO) {
        return success(weightDetailsService.createWeightDetails(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新称重明细")
    @PreAuthorize("@ss.hasPermission('pss:weight-details:update')")
    public CommonResult<Boolean> updateWeightDetails(@Valid @RequestBody WeightDetailsSaveReqVO updateReqVO) {
        weightDetailsService.updateWeightDetails(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除称重明细")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('pss:weight-details:delete')")
    public CommonResult<Boolean> deleteWeightDetails(@RequestParam("id") Integer id) {
        weightDetailsService.deleteWeightDetails(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得称重明细")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('pss:weight-details:query')")
    public CommonResult<WeightDetailsRespVO> getWeightDetails(@RequestParam("id") Integer id) {
        WeightDetailsDO weightDetails = weightDetailsService.getWeightDetails(id);
        return success(BeanUtils.toBean(weightDetails, WeightDetailsRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得称重明细分页")
    @PreAuthorize("@ss.hasPermission('pss:weight-details:query')")
    public CommonResult<PageResult<WeightDetailsRespVO>> getWeightDetailsPage(@Valid WeightDetailsPageReqVO pageReqVO) {
        PageResult<WeightDetailsDO> pageResult = weightDetailsService.getWeightDetailsPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, WeightDetailsRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出称重明细 Excel")
    @PreAuthorize("@ss.hasPermission('pss:weight-details:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportWeightDetailsExcel(@Valid WeightDetailsPageReqVO pageReqVO,
                                         HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<WeightDetailsDO> list = weightDetailsService.getWeightDetailsPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "称重明细.xls", "数据", WeightDetailsRespVO.class,
                BeanUtils.toBean(list, WeightDetailsRespVO.class));
    }

}