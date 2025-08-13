package cn.iocoder.yudao.module.erp.service.historySalesData;

import cn.iocoder.yudao.module.erp.controller.admin.forecastDailyTotal.vo.HistoryDailySalesVO;
import cn.iocoder.yudao.module.erp.controller.admin.forecastSales.vo.staticSales.ErpForecastHisShopItemRespVO;
import cn.iocoder.yudao.module.erp.dal.dataobject.forecastHoliday.ForecastHolidayDO;
import cn.iocoder.yudao.module.pss.api.productinfo.dto.ProductInfoDto;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;

/**
 * 历史销售数据相关服务
 *
 * @author zong peng
 * @since 2025-07-04
 */
public interface HistorySalesDataService {

  /**
   * 获取历史销售数据明细
   *
   * @param forecastStartDate 起始日期
   * @return 销售明细
   */
  List<ErpForecastHisShopItemRespVO> getHistoricalSalesDetailList(LocalDate forecastStartDate,
      Integer emptyRestoreFlag, List<ProductInfoDto> items);

  /**
   * 空盘修正
   *
   * @param startDate 起始日期
   * @param endDate 截止日期
   */
  void restoreEmptyPlate(LocalDate startDate, LocalDate endDate);

  /**
   * 构建历史销售数据结构
   *
   * @param historyItemSalesDataList 销售数据明细
   * @return 日期-销售情况 含商品明细的数据结构
   */
  List<HistoryDailySalesVO> buildHistoricalSalesData(
      List<ErpForecastHisShopItemRespVO> historyItemSalesDataList);

  /**
   * 计算商品温度关联系数
   *
   * @param salesData 每日商品销售情况
   * @return 商品 - 系数
   */
  Map<String, BigDecimal> calculateWeatherCoefficients(List<HistoryDailySalesVO> salesData, List<ForecastHolidayDO> festivalPeriods);

  List<ErpForecastHisShopItemRespVO> getChSaleForPercent(List<LocalDate> dateList, LocalDate businessDate);

}
