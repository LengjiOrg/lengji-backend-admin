package cn.iocoder.yudao.module.erp.controller.admin.forecastDailyProductTotal;

import static cn.iocoder.yudao.framework.apilog.core.enums.OperateTypeEnum.EXPORT;
import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

import cn.iocoder.yudao.framework.apilog.core.annotation.ApiAccessLog;
import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.excel.core.util.ExcelUtils;
import cn.iocoder.yudao.module.erp.controller.admin.forecastDailyProductTotal.vo.ForecastDailyProductTotalPageReqVO;
import cn.iocoder.yudao.module.erp.controller.admin.forecastDailyProductTotal.vo.ForecastDailyProductTotalRespVO;
import cn.iocoder.yudao.module.erp.controller.admin.forecastDailyProductTotal.vo.ForecastDailyProductTotalSaveReqVO;
import cn.iocoder.yudao.module.erp.controller.admin.forecastDailyTotal.vo.ForecastDailyTotalPageReqVO;
import cn.iocoder.yudao.module.erp.dal.dataobject.forecastDailyProductTotal.ForecastDailyProductTotalDO;
import cn.iocoder.yudao.module.erp.service.forecastDailyProductTotal.ForecastDailyProductTotalService;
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

@Tag(name = "管理后台 - ERP 预测模型-每日商品预测总量")
@RestController
@RequestMapping("/erp/forecast-daily-product-total")
@Validated
public class ForecastDailyProductTotalController {

    @Resource
    private ForecastDailyProductTotalService forecastDailyProductTotalService;

    @PostMapping("/create")
    @Operation(summary = "创建 预测模型-每日商品预测总量")
    @PreAuthorize("@ss.hasPermission('erp:forecast-daily-product-total:create')")
    public CommonResult<Long> createForecastDailyProductTotal(@Valid @RequestBody ForecastDailyProductTotalSaveReqVO createReqVO) {
        return success(forecastDailyProductTotalService.createForecastDailyProductTotal(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新 预测模型-每日商品预测总量")
    @PreAuthorize("@ss.hasPermission('erp:forecast-daily-product-total:update')")
    public CommonResult<Boolean> updateForecastDailyProductTotal(@Valid @RequestBody ForecastDailyProductTotalSaveReqVO updateReqVO) {
        forecastDailyProductTotalService.updateForecastDailyProductTotal(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除 预测模型-每日商品预测总量")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('erp:forecast-daily-product-total:delete')")
    public CommonResult<Boolean> deleteForecastDailyProductTotal(@RequestParam("id") Long id) {
        forecastDailyProductTotalService.deleteForecastDailyProductTotal(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得 预测模型-每日商品预测总量")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('erp:forecast-daily-product-total:query')")
    public CommonResult<ForecastDailyProductTotalRespVO> getForecastDailyProductTotal(@RequestParam("id") Long id) {
        ForecastDailyProductTotalDO forecastDailyProductTotal = forecastDailyProductTotalService.getForecastDailyProductTotal(id);
        return success(BeanUtils.toBean(forecastDailyProductTotal, ForecastDailyProductTotalRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得 预测模型-每日商品预测总量")
//    @PreAuthorize("@ss.hasPermission('erp:forecast-daily-product-total:query')")
    @PermitAll
    public CommonResult<PageResult<ForecastDailyProductTotalRespVO>> getForecastDailyProductTotalPage(@Valid ForecastDailyProductTotalPageReqVO pageReqVO) {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE); // 不分页
        PageResult<ForecastDailyProductTotalDO> pageResult = forecastDailyProductTotalService.getForecastDailyProductTotalPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, ForecastDailyProductTotalRespVO.class));
    }

    @GetMapping("/page-amount")
    @Operation(summary = "获得 预测模型-每日商品预测总金额")
//    @PreAuthorize("@ss.hasPermission('erp:forecast-daily-product-total:query')")
    @PermitAll
    public CommonResult<List<ForecastDailyProductTotalRespVO>> getForecastDailyProductTotalAmount(@Valid ForecastDailyProductTotalPageReqVO pageReqVO) {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE); // 不分页
        return success(forecastDailyProductTotalService.getForecastDailyProductTotalAmount(pageReqVO));
    }


    @GetMapping("/generate")
    @Operation(summary = "根据传入的预测天数范围生成预测数据")
//    @PreAuthorize("@ss.hasPermission('erp:forecast-daily-total:query')")
    @PermitAll
    public CommonResult<String> generateForecastDailyTotal(@Valid ForecastDailyTotalPageReqVO pageReqVO) {
        return success(forecastDailyProductTotalService.generateForecastDailyTotal(pageReqVO));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出 预测模型-每日商品预测总量 Excel")
    @PreAuthorize("@ss.hasPermission('erp:forecast-daily-product-total:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportForecastDailyProductTotalExcel(@Valid ForecastDailyProductTotalPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<ForecastDailyProductTotalDO> list = forecastDailyProductTotalService.getForecastDailyProductTotalPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "ERP 预测模型-每日商品预测总量.xls", "数据", ForecastDailyProductTotalRespVO.class,
                        BeanUtils.toBean(list, ForecastDailyProductTotalRespVO.class));
    }

}