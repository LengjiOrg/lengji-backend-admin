package cn.iocoder.yudao.module.erp.controller.admin.forecastInfluence;

import static cn.iocoder.yudao.framework.apilog.core.enums.OperateTypeEnum.EXPORT;
import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

import cn.iocoder.yudao.framework.apilog.core.annotation.ApiAccessLog;
import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.excel.core.util.ExcelUtils;
import cn.iocoder.yudao.module.erp.controller.admin.forecastInfluence.vo.ForecastInfluencePageReqVO;
import cn.iocoder.yudao.module.erp.controller.admin.forecastInfluence.vo.ForecastInfluenceRespVO;
import cn.iocoder.yudao.module.erp.controller.admin.forecastInfluence.vo.ForecastInfluenceSaveReqVO;
import cn.iocoder.yudao.module.erp.dal.dataobject.forecastInfluence.ForecastInfluenceDO;
import cn.iocoder.yudao.module.erp.service.forecastInfluence.ForecastInfluenceService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import java.io.IOException;
import java.util.List;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@Tag(name = "管理后台 - ERP 预测模型-环境影响量")
@RestController
@RequestMapping("/erp/forecast-influence")
@Validated
public class ForecastInfluenceController {

    @Resource
    private ForecastInfluenceService forecastInfluenceService;

    @PostMapping("/create")
    @Operation(summary = "创建ERP 预测模型-环境影响量")
    @PreAuthorize("@ss.hasPermission('erp:forecast-influence:create')")
    public CommonResult<Long> createForecastInfluence(@Valid @RequestBody ForecastInfluenceSaveReqVO createReqVO) {
        return success(forecastInfluenceService.createForecastInfluence(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新ERP 预测模型-环境影响量")
    @PreAuthorize("@ss.hasPermission('erp:forecast-influence:update')")
    public CommonResult<Boolean> updateForecastInfluence(@Valid @RequestBody ForecastInfluenceSaveReqVO updateReqVO) {
        forecastInfluenceService.updateForecastInfluence(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除ERP 预测模型-环境影响量")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('erp:forecast-influence:delete')")
    public CommonResult<Boolean> deleteForecastInfluence(@RequestParam("id") Long id) {
        forecastInfluenceService.deleteForecastInfluence(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得ERP 预测模型-环境影响量")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('erp:forecast-influence:query')")
    public CommonResult<ForecastInfluenceRespVO> getForecastInfluence(@RequestParam("id") Long id) {
        ForecastInfluenceDO forecastInfluence = forecastInfluenceService.getForecastInfluence(id);
        return success(BeanUtils.toBean(forecastInfluence, ForecastInfluenceRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得ERP 预测模型-环境影响量分页")
    @PreAuthorize("@ss.hasPermission('erp:forecast-influence:query')")
    public CommonResult<PageResult<ForecastInfluenceRespVO>> getForecastInfluencePage(@Valid ForecastInfluencePageReqVO pageReqVO) {
        PageResult<ForecastInfluenceDO> pageResult = forecastInfluenceService.getForecastInfluencePage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, ForecastInfluenceRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出ERP 预测模型-环境影响量 Excel")
    @PreAuthorize("@ss.hasPermission('erp:forecast-influence:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportForecastInfluenceExcel(@Valid ForecastInfluencePageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<ForecastInfluenceDO> list = forecastInfluenceService.getForecastInfluencePage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "ERP 预测模型-环境影响量.xls", "数据", ForecastInfluenceRespVO.class,
                        BeanUtils.toBean(list, ForecastInfluenceRespVO.class));
    }

}