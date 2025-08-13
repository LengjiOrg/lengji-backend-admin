package cn.iocoder.yudao.module.erp.controller.admin.forecastYearWeekSetting;

import cn.iocoder.yudao.framework.apilog.core.annotation.ApiAccessLog;
import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.excel.core.util.ExcelUtils;
import cn.iocoder.yudao.module.erp.controller.admin.forecastYearWeekSetting.vo.ForecastYearWeekSettingPageReqVO;
import cn.iocoder.yudao.module.erp.controller.admin.forecastYearWeekSetting.vo.ForecastYearWeekSettingRespVO;
import cn.iocoder.yudao.module.erp.controller.admin.forecastYearWeekSetting.vo.ForecastYearWeekSettingSaveReqVO;
import cn.iocoder.yudao.module.erp.dal.dataobject.forecastYearWeekSetting.ForecastYearWeekSettingDO;
import cn.iocoder.yudao.module.erp.service.forecastYearWeekSetting.ForecastYearWeekSettingService;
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

@Tag(name = "管理后台 - ERP 预测模型-年周起始日期记录")
@RestController
@RequestMapping("/erp/forecast-year-week-setting")
@Validated
public class ForecastYearWeekSettingController {

    @Resource
    private ForecastYearWeekSettingService forecastYearWeekSettingService;

    @PostMapping("/create")
    @Operation(summary = "创建ERP 预测模型-年周起始日期记录")
    @PreAuthorize("@ss.hasPermission('erp:forecast-year-week-setting:create')")
    public CommonResult<Long> createForecastYearWeekSetting(@Valid @RequestBody ForecastYearWeekSettingSaveReqVO createReqVO) {
        return success(forecastYearWeekSettingService.createForecastYearWeekSetting(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新ERP 预测模型-年周起始日期记录")
    @PreAuthorize("@ss.hasPermission('erp:forecast-year-week-setting:update')")
    public CommonResult<Boolean> updateForecastYearWeekSetting(@Valid @RequestBody ForecastYearWeekSettingSaveReqVO updateReqVO) {
        forecastYearWeekSettingService.updateForecastYearWeekSetting(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除ERP 预测模型-年周起始日期记录")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('erp:forecast-year-week-setting:delete')")
    public CommonResult<Boolean> deleteForecastYearWeekSetting(@RequestParam("id") Long id) {
        forecastYearWeekSettingService.deleteForecastYearWeekSetting(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得ERP 预测模型-年周起始日期记录")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('erp:forecast-year-week-setting:query')")
    public CommonResult<ForecastYearWeekSettingRespVO> getForecastYearWeekSetting(@RequestParam("id") Long id) {
        ForecastYearWeekSettingDO forecastYearWeekSetting = forecastYearWeekSettingService.getForecastYearWeekSetting(id);
        return success(BeanUtils.toBean(forecastYearWeekSetting, ForecastYearWeekSettingRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得ERP 预测模型-年周起始日期记录分页")
    @PreAuthorize("@ss.hasPermission('erp:forecast-year-week-setting:query')")
    public CommonResult<PageResult<ForecastYearWeekSettingRespVO>> getForecastYearWeekSettingPage(@Valid ForecastYearWeekSettingPageReqVO pageReqVO) {
        PageResult<ForecastYearWeekSettingDO> pageResult = forecastYearWeekSettingService.getForecastYearWeekSettingPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, ForecastYearWeekSettingRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出ERP 预测模型-年周起始日期记录 Excel")
    @PreAuthorize("@ss.hasPermission('erp:forecast-year-week-setting:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportForecastYearWeekSettingExcel(@Valid ForecastYearWeekSettingPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<ForecastYearWeekSettingDO> list = forecastYearWeekSettingService.getForecastYearWeekSettingPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "ERP 预测模型-年周起始日期记录.xls", "数据", ForecastYearWeekSettingRespVO.class,
                        BeanUtils.toBean(list, ForecastYearWeekSettingRespVO.class));
    }

}