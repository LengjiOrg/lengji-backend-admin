package cn.iocoder.yudao.module.erp.api.forecastSales;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.module.erp.api.forecastSales.dto.ForecastDailyProductSalesDto;
import cn.iocoder.yudao.module.erp.api.forecastSales.dto.ForecastMorningDistributeDto;
import cn.iocoder.yudao.module.erp.enums.ApiConstants;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import java.time.LocalDate;
import java.util.Collections;
import java.util.List;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

/**
 * @author zong peng
 * @since 2025-08-01
 */
@FeignClient(name = ApiConstants.NAME, primary = false)
@Tag(name = "RPC 服务 - 预测销售数据")
public interface ForecastSalesPlanApi {

  /**
   * 查询每日商品预测销量数据
   *
   * @return 每日商品销量数据
   */
  @GetMapping(ApiConstants.PREFIX + "/forecast/daily-product-sales")
  @Operation(summary = "获取预测每日商品销量数据")
  CommonResult<List<ForecastDailyProductSalesDto>> getDailyProductSalesList(
      @RequestParam("beginDateStr") String beginDateStr,
      @RequestParam("endDateStr") String endDateStr,
      @RequestParam(value = "productCodeList", required = false, defaultValue = "") List<String> productCodeList);

  // 重载每日商品预测销量数据的查询参数，简化商品编码列表传参
  default CommonResult<List<ForecastDailyProductSalesDto>> getDailyProductSalesList(
      @RequestParam("beginDateStr") String beginDateStr,
      @RequestParam("endDateStr") String endDateStr) {
    return getDailyProductSalesList(beginDateStr, endDateStr, Collections.emptyList());
  }

  /**
   * 按日期查询预测门店商品早配量
   *
   * @return 门店商品早配量
   */
  @GetMapping(ApiConstants.PREFIX + "/forecast/morning-distribute")
  @Operation(summary = "按日期查询预测门店商品早配量")
  CommonResult<List<ForecastMorningDistributeDto>> getMorningDistributeList(
      @RequestParam("date") LocalDate date);
}
