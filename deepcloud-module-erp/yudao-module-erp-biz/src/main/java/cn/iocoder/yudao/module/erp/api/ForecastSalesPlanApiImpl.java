package cn.iocoder.yudao.module.erp.api;

import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.module.erp.api.forecastSales.ForecastSalesPlanApi;
import cn.iocoder.yudao.module.erp.api.forecastSales.dto.ForecastDailyProductSalesDto;
import cn.iocoder.yudao.module.erp.api.forecastSales.dto.ForecastMorningDistributeDto;
import cn.iocoder.yudao.module.erp.service.forecastDailyProductTotal.ForecastDailyProductTotalService;
import cn.iocoder.yudao.module.erp.service.forecastDailySalePlanProductShopMorningDetail.ForecastDailySalePlanProductShopMorningDetailService;
import jakarta.annotation.Resource;
import java.time.LocalDate;
import java.util.List;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RestController;

/**
 * @author zong peng
 * @since 2025-08-01
 */
@Slf4j
@RestController // 提供 RESTful API 接口，给 Feign 调用
@Validated
public class ForecastSalesPlanApiImpl implements ForecastSalesPlanApi {
  @Resource
  private ForecastDailyProductTotalService forecastDailyProductTotalService;
  @Resource
  private ForecastDailySalePlanProductShopMorningDetailService forecastDailySalePlanProductShopMorningDetailService;

  @Override
  public CommonResult<List<ForecastDailyProductSalesDto>> getDailyProductSalesList(
      String beginDateStr, String endDateStr,List<String> productCodeList) {

    return success(forecastDailyProductTotalService.getDailyProductSalesList(beginDateStr,endDateStr,productCodeList));
  }

  @Override
  public CommonResult<List<ForecastMorningDistributeDto>> getMorningDistributeList(LocalDate date) {

    return success(forecastDailySalePlanProductShopMorningDetailService.getMorningDistributeList(date));
  }
}
