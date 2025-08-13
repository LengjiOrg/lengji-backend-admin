package cn.iocoder.yudao.module.erp.controller.admin.forecastDailyTotal;

import static cn.iocoder.yudao.framework.apilog.core.enums.OperateTypeEnum.EXPORT;
import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

import cn.iocoder.yudao.framework.apilog.core.annotation.ApiAccessLog;
import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.excel.core.util.ExcelUtils;
import cn.iocoder.yudao.module.erp.controller.admin.forecastDailyTotal.vo.ForecastDailyTotalPageReqVO;
import cn.iocoder.yudao.module.erp.controller.admin.forecastDailyTotal.vo.ForecastDailyTotalRespVO;
import cn.iocoder.yudao.module.erp.controller.admin.forecastDailyTotal.vo.ForecastDailyTotalSaveReqVO;
import cn.iocoder.yudao.module.erp.dal.dataobject.forecastDailyTotal.ForecastDailyTotalDO;
import cn.iocoder.yudao.module.erp.service.forecastDailyTotal.ForecastDailyTotalService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.annotation.security.PermitAll;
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

@Tag(name = "管理后台 - ERP 预测模型-每日全天预测总量")
@RestController
@RequestMapping("/erp/forecast-daily-total")
@Validated
public class ForecastDailyTotalController {

    @Resource
    private ForecastDailyTotalService forecastDailyTotalService;

    @PostMapping("/create")
    @Operation(summary = "创建ERP 预测模型-每日全天预测总量")
    @PreAuthorize("@ss.hasPermission('erp:forecast-daily-total:create')")
    public CommonResult<Long> createForecastDailyTotal(@Valid @RequestBody ForecastDailyTotalSaveReqVO createReqVO) {
        return success(forecastDailyTotalService.createForecastDailyTotal(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新ERP 预测模型-每日全天预测总量")
    @PreAuthorize("@ss.hasPermission('erp:forecast-daily-total:update')")
    public CommonResult<Boolean> updateForecastDailyTotal(@Valid @RequestBody ForecastDailyTotalSaveReqVO updateReqVO) {
        forecastDailyTotalService.updateForecastDailyTotal(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除ERP 预测模型-每日全天预测总量")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('erp:forecast-daily-total:delete')")
    public CommonResult<Boolean> deleteForecastDailyTotal(@RequestParam("id") Long id) {
        forecastDailyTotalService.deleteForecastDailyTotal(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得ERP 预测模型-每日全天预测总量")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('erp:forecast-daily-total:query')")
    public CommonResult<ForecastDailyTotalRespVO> getForecastDailyTotal(@RequestParam("id") Long id) {
        ForecastDailyTotalDO forecastDailyTotal = forecastDailyTotalService.getForecastDailyTotal(id);
        return success(BeanUtils.toBean(forecastDailyTotal, ForecastDailyTotalRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得ERP 预测模型-每日全天预测总量分页")
//    @PreAuthorize("@ss.hasPermission('erp:forecast-daily-total:query')")
    @PermitAll
    public CommonResult<PageResult<ForecastDailyTotalRespVO>> getForecastDailyTotalPage(@Valid ForecastDailyTotalPageReqVO pageReqVO) {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE); // 不分页
        PageResult<ForecastDailyTotalDO> pageResult = forecastDailyTotalService.getForecastDailyTotalPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, ForecastDailyTotalRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出ERP 预测模型-每日全天预测总量 Excel")
    @PreAuthorize("@ss.hasPermission('erp:forecast-daily-total:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportForecastDailyTotalExcel(@Valid ForecastDailyTotalPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<ForecastDailyTotalDO> list = forecastDailyTotalService.getForecastDailyTotalPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "ERP 预测模型-每日全天预测总量.xls", "数据", ForecastDailyTotalRespVO.class,
                        BeanUtils.toBean(list, ForecastDailyTotalRespVO.class));
    }

}