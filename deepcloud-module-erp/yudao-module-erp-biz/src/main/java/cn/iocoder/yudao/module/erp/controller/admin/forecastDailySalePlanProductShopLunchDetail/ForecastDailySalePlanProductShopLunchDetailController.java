package cn.iocoder.yudao.module.erp.controller.admin.forecastDailySalePlanProductShopLunchDetail;

import static cn.iocoder.yudao.framework.apilog.core.enums.OperateTypeEnum.EXPORT;
import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

import cn.iocoder.yudao.framework.apilog.core.annotation.ApiAccessLog;
import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.excel.core.util.ExcelUtils;
import cn.iocoder.yudao.module.erp.controller.admin.forecastDailySalePlanProductShopLunchDetail.vo.ForecastDailySalePlanProductShopLunchDetailPageReqVO;
import cn.iocoder.yudao.module.erp.controller.admin.forecastDailySalePlanProductShopLunchDetail.vo.ForecastDailySalePlanProductShopLunchDetailRespVO;
import cn.iocoder.yudao.module.erp.controller.admin.forecastDailySalePlanProductShopLunchDetail.vo.ForecastDailySalePlanProductShopLunchDetailSaveReqVO;
import cn.iocoder.yudao.module.erp.dal.dataobject.forecastDailySalePlanProductShopLunchDetail.ForecastDailySalePlanProductShopLunchDetailDO;
import cn.iocoder.yudao.module.erp.service.forecastDailySalePlanProductShopLunchDetail.ForecastDailySalePlanProductShopLunchDetailService;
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

@Tag(name = "管理后台 - ERP 预测模型-每日各商品各门店午配计划记录")
@RestController
@RequestMapping("/erp/forecast-daily-sale-plan-product-shop-lunch-detail")
@Validated
public class ForecastDailySalePlanProductShopLunchDetailController {

    @Resource
    private ForecastDailySalePlanProductShopLunchDetailService forecastDailySalePlanProductShopLunchDetailService;

    @PostMapping("/create")
    @Operation(summary = "创建ERP 预测模型-每日各商品各门店午配计划记录")
    @PreAuthorize("@ss.hasPermission('erp:forecast-daily-sale-plan-product-shop-lunch-detail:create')")
    public CommonResult<Long> createForecastDailySalePlanProductShopLunchDetail(@Valid @RequestBody ForecastDailySalePlanProductShopLunchDetailSaveReqVO createReqVO) {
        return success(forecastDailySalePlanProductShopLunchDetailService.createForecastDailySalePlanProductShopLunchDetail(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新ERP 预测模型-每日各商品各门店午配计划记录")
    @PreAuthorize("@ss.hasPermission('erp:forecast-daily-sale-plan-product-shop-lunch-detail:update')")
    public CommonResult<Boolean> updateForecastDailySalePlanProductShopLunchDetail(@Valid @RequestBody List<ForecastDailySalePlanProductShopLunchDetailSaveReqVO> updateReqVO) {
        forecastDailySalePlanProductShopLunchDetailService.updateForecastDailySalePlanProductShopLunchDetail(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除ERP 预测模型-每日各商品各门店午配计划记录")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('erp:forecast-daily-sale-plan-product-shop-lunch-detail:delete')")
    public CommonResult<Boolean> deleteForecastDailySalePlanProductShopLunchDetail(@RequestParam("id") Long id) {
        forecastDailySalePlanProductShopLunchDetailService.deleteForecastDailySalePlanProductShopLunchDetail(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得ERP 预测模型-每日各商品各门店午配计划记录")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('erp:forecast-daily-sale-plan-product-shop-lunch-detail:query')")
    public CommonResult<ForecastDailySalePlanProductShopLunchDetailRespVO> getForecastDailySalePlanProductShopLunchDetail(@RequestParam("id") Long id) {
        ForecastDailySalePlanProductShopLunchDetailDO forecastDailySalePlanProductShopLunchDetail = forecastDailySalePlanProductShopLunchDetailService.getForecastDailySalePlanProductShopLunchDetail(id);
        return success(BeanUtils.toBean(forecastDailySalePlanProductShopLunchDetail, ForecastDailySalePlanProductShopLunchDetailRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得ERP 预测模型-每日各商品各门店午配计划记录分页")
    @PreAuthorize("@ss.hasPermission('erp:forecast-daily-sale-plan-product-shop-lunch-detail:query')")
    public CommonResult<PageResult<ForecastDailySalePlanProductShopLunchDetailRespVO>> getForecastDailySalePlanProductShopLunchDetailPage(@Valid ForecastDailySalePlanProductShopLunchDetailPageReqVO pageReqVO) {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        PageResult<ForecastDailySalePlanProductShopLunchDetailDO> pageResult = forecastDailySalePlanProductShopLunchDetailService.getForecastDailySalePlanProductShopLunchDetailPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, ForecastDailySalePlanProductShopLunchDetailRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出ERP 预测模型-每日各商品各门店午配计划记录 Excel")
    @PreAuthorize("@ss.hasPermission('erp:forecast-daily-sale-plan-product-shop-lunch-detail:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportForecastDailySalePlanProductShopLunchDetailExcel(@Valid ForecastDailySalePlanProductShopLunchDetailPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<ForecastDailySalePlanProductShopLunchDetailDO> list = forecastDailySalePlanProductShopLunchDetailService.getForecastDailySalePlanProductShopLunchDetailPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "ERP 预测模型-每日各商品各门店午配计划记录.xls", "数据", ForecastDailySalePlanProductShopLunchDetailRespVO.class,
                        BeanUtils.toBean(list, ForecastDailySalePlanProductShopLunchDetailRespVO.class));
    }

}