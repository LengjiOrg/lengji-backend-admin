package cn.iocoder.yudao.module.erp.service.clickhouseDataSource;

import cn.iocoder.yudao.module.erp.controller.admin.forecastSales.vo.staticSales.ErpForecastHisShopItemRespVO;
import java.time.LocalDate;
import java.util.List;

/**
 * clickhouse通过JDBC直接交互
 *
 * @author zong peng
 * @since 2025-07-11
 */
public interface ClickhouseDataSourceService {

  /**
   * 批量插入空盘修正数据
   *
   * @param batchInsertList 批量插入集合
   */
  void executeBatchInsert(List<ErpForecastHisShopItemRespVO> batchInsertList);

  /**
   * 查询历史时点销售数据 - 起始和截止日期范围
   *
   * @param productCode      商品编码
   * @param historyDateList 查询日期列表
   * @return 历史时点销售数据集合
   */
  List<ErpForecastHisShopItemRespVO> fetchHistoricalDateRangeSalesWithJdbc(String productCode,
      List<LocalDate> historyDateList);

  /**
   * 批量删除空盘修正数据
   *
   * @param startDate 删除开始日期
   * @param endDate   删除截止日期
   * @param itemCode  删除商品编码
   */
  void executeBatchDelete(LocalDate startDate, LocalDate endDate, String itemCode);
}
