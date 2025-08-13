package cn.iocoder.yudao.module.erp.controller.admin.forecastSales;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.erp.controller.admin.forecastSales.vo.staticSales.*;
import cn.iocoder.yudao.module.erp.service.forecastSales.ErpForecastSalesService;
import cn.iocoder.yudao.module.erp.service.forecastSales.ErpStaticSalesService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.annotation.security.PermitAll;
import jakarta.validation.Valid;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

@Tag(name = "销售模型预测 - ERP 数据分析")
@RestController
@RequestMapping("/erp/forecast")
@Validated
public class ErpForecastSalesController {

    @Resource
    private ErpStaticSalesService erpStaticSalesService;
    @Resource
    private ErpForecastSalesService erpForecastSalesService;

    @GetMapping("/queryShop")
    @Operation(summary = "查询门店列表")
    // @PreAuthorize("@ss.hasPermission('erp:account:create')")
    @PermitAll
    public CommonResult<List<ErpShopOrItemRespVO>> queryShopList() {
        return success(erpStaticSalesService.getShopList());
    }

    @GetMapping("/queryItem")
    @Operation(summary = "查询商品列表")
    // @PreAuthorize("@ss.hasPermission('erp:account:create')")
    @PermitAll
    public CommonResult<List<ErpShopOrItemRespVO>> queryItemList() {
        return success(erpStaticSalesService.getItemList());
    }

    @PostMapping("/query")
    @Operation(summary = "查询历史门店商品销售数据 -- 各维度汇总")
    // @PreAuthorize("@ss.hasPermission('erp:account:create')")
    @PermitAll
    public CommonResult<PageResult<ErpForecastHisShopItemRespVO>> queryHisSalesData(@Valid @RequestBody ErpForecastHisShopItemReqVO queryReqVO) {
        if (queryReqVO.getPaginationDisabledFlag() != null && queryReqVO.getPaginationDisabledFlag()) {
            queryReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        }

        return success(erpStaticSalesService.getHisSalesDataListPage(queryReqVO));
    }

    @PostMapping("/queryPeriodSales")
    @Operation(summary = "查询历史门店商品销售数据 -- 同期销售数据")
    // @PreAuthorize("@ss.hasPermission('erp:account:create')")
    @PermitAll
    public CommonResult<List<ErpForecastHisShopItemRespVO>> querySamePeriodSales(@Valid @RequestBody ErpForecastHisShopItemReqVO queryReqVO) {
        if (queryReqVO.getPaginationDisabledFlag() != null && queryReqVO.getPaginationDisabledFlag()) {
            queryReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        }
        return success(erpStaticSalesService.getSamePeriodSalesList(queryReqVO));
    }

    @PostMapping("/queryDistributeAndSales")
    @Operation(summary = "查询门店商品配送销售数据 -- 按日/周/月汇总")
    // @PreAuthorize("@ss.hasPermission('erp:account:create')")
    @PermitAll
    public CommonResult<List<ErpDistributeAndSalesRespVO>> queryDistributeAndSales(@Valid @RequestBody ErpForecastHisShopItemReqVO queryReqVO) {
        return success(erpStaticSalesService.getDistributeAndSalesList(queryReqVO));
    }

    @PostMapping("/queryTimeSales")
    @Operation(summary = "查询时点销售")
    // @PreAuthorize("@ss.hasPermission('erp:account:create')")
    @PermitAll
    public CommonResult<List<ErpForecastHisShopItemRespVO>> queryTimeSales(@Valid @RequestBody ErpForecastHisShopItemReqVO queryReqVO) {
        return success(erpStaticSalesService.queryTimeSales(queryReqVO));
    }

    @PostMapping("/forecastDailySaleAmount")
    @Operation(summary = "预测全天销售总额 -- prophet拟合")
    // @PreAuthorize("@ss.hasPermission('erp:account:create')")
    @PermitAll
    public CommonResult<List<ErpForecastDetailRespVO>> forecastDailySaleAmount(@Valid @RequestBody ErpForecastSalesReqVO reqVO) {
        return success(erpForecastSalesService.forecastDailySaleAmount(reqVO));
    }

    @GetMapping("/queryHoliday")
    @Operation(summary = "查询节假日")
    // @PreAuthorize("@ss.hasPermission('erp:account:create')")
    @PermitAll
    public CommonResult<List<ErpShopOrItemRespVO>> queryHolidayList() {
        return success(erpStaticSalesService.getItemList());
    }
}
