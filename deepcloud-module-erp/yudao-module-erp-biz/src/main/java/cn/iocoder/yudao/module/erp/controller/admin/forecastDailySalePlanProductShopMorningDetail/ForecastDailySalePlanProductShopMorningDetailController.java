package cn.iocoder.yudao.module.erp.controller.admin.forecastDailySalePlanProductShopMorningDetail;

import static cn.iocoder.yudao.framework.apilog.core.enums.OperateTypeEnum.EXPORT;
import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

import cn.iocoder.yudao.framework.apilog.core.annotation.ApiAccessLog;
import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.excel.core.util.ExcelUtils;
import cn.iocoder.yudao.module.erp.controller.admin.forecastDailySalePlanProductShopMorningDetail.vo.ForecastDailySalePlanProductShopMorningDetailPageReqVO;
import cn.iocoder.yudao.module.erp.controller.admin.forecastDailySalePlanProductShopMorningDetail.vo.ForecastDailySalePlanProductShopMorningDetailRespVO;
import cn.iocoder.yudao.module.erp.controller.admin.forecastDailySalePlanProductShopMorningDetail.vo.ForecastDailySalePlanProductShopMorningDetailSaveReqVO;
import cn.iocoder.yudao.module.erp.dal.dataobject.forecastDailySalePlanProductShopMorningDetail.ForecastDailySalePlanProductShopMorningDetailDO;
import cn.iocoder.yudao.module.erp.service.forecastDailySalePlanProductShopMorningDetail.ForecastDailySalePlanProductShopMorningDetailService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import java.io.IOException;
import java.time.LocalDate;
import java.util.Collections;
import java.util.List;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@Tag(name = "管理后台 - ERP 预测模型-每日各商品各门店早配计划记录")
@RestController
@RequestMapping("/erp/forecast-daily-sale-plan-product-shop-morning-detail")
@Validated
public class ForecastDailySalePlanProductShopMorningDetailController {

    @Resource
    private ForecastDailySalePlanProductShopMorningDetailService forecastDailySalePlanProductShopMorningDetailService;

    @PostMapping("/create")
    @Operation(summary = "创建ERP 预测模型-每日各商品各门店早配计划记录")
    @PreAuthorize("@ss.hasPermission('erp:forecast-daily-sale-plan-product-shop-morning-detail:create')")
    public CommonResult<Long> createForecastDailySalePlanProductShopMorningDetail(@Valid @RequestBody ForecastDailySalePlanProductShopMorningDetailSaveReqVO createReqVO) {
        return success(forecastDailySalePlanProductShopMorningDetailService.createForecastDailySalePlanProductShopMorningDetail(createReqVO));
    }

    @PostMapping("/update-batch")
    @Operation(summary = "更新ERP 预测模型-每日各商品各门店早配计划记录")
    @PreAuthorize("@ss.hasPermission('erp:forecast-daily-sale-plan-product-shop-morning-detail:update')")
    public CommonResult<List<ForecastDailySalePlanProductShopMorningDetailRespVO>> updateForecastDailySalePlanProductShopMorningDetail(@RequestParam("planId") Long planId,
        @RequestParam("hisSalesDateList") LocalDate[] hisSalesDateList,@Valid @RequestBody List<ForecastDailySalePlanProductShopMorningDetailSaveReqVO> updateReqVO) {
        return success(forecastDailySalePlanProductShopMorningDetailService.updateForecastDailySalePlanProductShopMorningDetail(planId, hisSalesDateList,
            Collections.emptyList(),updateReqVO));
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除ERP 预测模型-每日各商品各门店早配计划记录")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('erp:forecast-daily-sale-plan-product-shop-morning-detail:delete')")
    public CommonResult<Boolean> deleteForecastDailySalePlanProductShopMorningDetail(@RequestParam("id") Long id) {
        forecastDailySalePlanProductShopMorningDetailService.deleteForecastDailySalePlanProductShopMorningDetail(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得ERP 预测模型-每日各商品各门店早配计划记录")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('erp:forecast-daily-sale-plan-product-shop-morning-detail:query')")
    public CommonResult<ForecastDailySalePlanProductShopMorningDetailRespVO> getForecastDailySalePlanProductShopMorningDetail(@RequestParam("id") Long id) {
        ForecastDailySalePlanProductShopMorningDetailDO forecastDailySalePlanProductShopMorningDetail = forecastDailySalePlanProductShopMorningDetailService.getForecastDailySalePlanProductShopMorningDetail(id);
        return success(BeanUtils.toBean(forecastDailySalePlanProductShopMorningDetail, ForecastDailySalePlanProductShopMorningDetailRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得ERP 预测模型-每日各商品各门店早配计划记录分页")
    @PreAuthorize("@ss.hasPermission('erp:forecast-daily-sale-plan-product-shop-morning-detail:query')")
    public CommonResult<PageResult<ForecastDailySalePlanProductShopMorningDetailRespVO>> getForecastDailySalePlanProductShopMorningDetailPage(@Valid ForecastDailySalePlanProductShopMorningDetailPageReqVO pageReqVO) {
        PageResult<ForecastDailySalePlanProductShopMorningDetailDO> pageResult = forecastDailySalePlanProductShopMorningDetailService.getForecastDailySalePlanProductShopMorningDetailPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, ForecastDailySalePlanProductShopMorningDetailRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出ERP 预测模型-每日各商品各门店早配计划记录 Excel")
    @PreAuthorize("@ss.hasPermission('erp:forecast-daily-sale-plan-product-shop-morning-detail:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportForecastDailySalePlanProductShopMorningDetailExcel(@Valid ForecastDailySalePlanProductShopMorningDetailPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<ForecastDailySalePlanProductShopMorningDetailDO> list = forecastDailySalePlanProductShopMorningDetailService.getForecastDailySalePlanProductShopMorningDetailPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "ERP 预测模型-每日各商品各门店早配计划记录.xls", "数据", ForecastDailySalePlanProductShopMorningDetailRespVO.class,
                        BeanUtils.toBean(list, ForecastDailySalePlanProductShopMorningDetailRespVO.class));
    }

}