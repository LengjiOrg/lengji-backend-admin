package cn.iocoder.yudao.module.erp.controller.admin.forecastSales.vo.forecastHoliday;

import static cn.iocoder.yudao.framework.apilog.core.enums.OperateTypeEnum.EXPORT;
import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;
import static cn.iocoder.yudao.module.erp.enums.DictTypeConstants.STATCIS_HOLIDAY_SET;

import cn.iocoder.yudao.framework.apilog.core.annotation.ApiAccessLog;
import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.dict.core.DictFrameworkUtils;
import cn.iocoder.yudao.framework.excel.core.util.ExcelUtils;
import cn.iocoder.yudao.module.erp.controller.admin.forecastSales.vo.forecastHoliday.vo.ForecastHolidayPageReqVO;
import cn.iocoder.yudao.module.erp.controller.admin.forecastSales.vo.forecastHoliday.vo.ForecastHolidayRespVO;
import cn.iocoder.yudao.module.erp.controller.admin.forecastSales.vo.forecastHoliday.vo.ForecastHolidaySaveReqVO;
import cn.iocoder.yudao.module.erp.dal.dataobject.forecastHoliday.ForecastHolidayDO;
import cn.iocoder.yudao.module.erp.service.forecastHoliday.ForecastHolidayService;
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

@Tag(name = "管理后台 - ERP 预测模型-节假日维护")
@RestController
@RequestMapping("/erp/forecast-holiday")
@Validated
public class ForecastHolidayController {

    @Resource
    private ForecastHolidayService forecastHolidayService;

    @PostMapping("/create")
    @Operation(summary = "创建ERP 预测模型-节假日维护")
    @PreAuthorize("@ss.hasPermission('erp:forecast-holiday:create')")
    public CommonResult<Long> createForecastHoliday(@Valid @RequestBody ForecastHolidaySaveReqVO createReqVO) {
        return success(forecastHolidayService.createForecastHoliday(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新ERP 预测模型-节假日维护")
    @PreAuthorize("@ss.hasPermission('erp:forecast-holiday:update')")
    public CommonResult<Boolean> updateForecastHoliday(@Valid @RequestBody ForecastHolidaySaveReqVO updateReqVO) {
        forecastHolidayService.updateForecastHoliday(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除ERP 预测模型-节假日维护")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('erp:forecast-holiday:delete')")
    public CommonResult<Boolean> deleteForecastHoliday(@RequestParam("id") Long id) {
        forecastHolidayService.deleteForecastHoliday(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得ERP 预测模型-节假日维护")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('erp:forecast-holiday:query')")
    public CommonResult<ForecastHolidayRespVO> getForecastHoliday(@RequestParam("id") Long id) {
        ForecastHolidayDO forecastHoliday = forecastHolidayService.getForecastHoliday(id);
        return success(BeanUtils.toBean(forecastHoliday, ForecastHolidayRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得ERP 预测模型-节假日维护分页")
    @PreAuthorize("@ss.hasPermission('erp:forecast-holiday:query')")
    public CommonResult<PageResult<ForecastHolidayRespVO>> getForecastHolidayPage(@Valid ForecastHolidayPageReqVO pageReqVO) {
        PageResult<ForecastHolidayDO> pageResult = forecastHolidayService.getForecastHolidayPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, ForecastHolidayRespVO.class, recordVO ->
            recordVO.setHolidayName(DictFrameworkUtils.parseDictDataLabel(STATCIS_HOLIDAY_SET, recordVO.getHolidayId()))));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出ERP 预测模型-节假日维护 Excel")
    @PreAuthorize("@ss.hasPermission('erp:forecast-holiday:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportForecastHolidayExcel(@Valid ForecastHolidayPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<ForecastHolidayDO> list = forecastHolidayService.getForecastHolidayPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "ERP 预测模型-节假日维护.xls", "数据", ForecastHolidayRespVO.class,
                        BeanUtils.toBean(list, ForecastHolidayRespVO.class));
    }

}