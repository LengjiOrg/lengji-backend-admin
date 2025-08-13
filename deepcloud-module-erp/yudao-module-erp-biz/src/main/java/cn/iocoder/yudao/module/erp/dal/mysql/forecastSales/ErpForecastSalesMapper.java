package cn.iocoder.yudao.module.erp.dal.mysql.forecastSales;

import cn.iocoder.yudao.module.erp.controller.admin.forecastSales.vo.staticSales.ErpDistributeAndSalesRespVO;
import cn.iocoder.yudao.module.erp.controller.admin.forecastSales.vo.staticSales.ErpForecastDetailRespVO;
import cn.iocoder.yudao.module.erp.controller.admin.forecastSales.vo.staticSales.ErpForecastHisShopItemReqVO;
import cn.iocoder.yudao.module.erp.controller.admin.forecastSales.vo.staticSales.ErpForecastHisShopItemRespVO;
import cn.iocoder.yudao.module.erp.controller.admin.forecastSales.vo.staticSales.ErpForecastSalesReqVO;
import cn.iocoder.yudao.module.erp.controller.admin.forecastSales.vo.staticSales.ErpItemPriceVO;
import cn.iocoder.yudao.module.erp.controller.admin.forecastSales.vo.staticSales.ErpShopOrItemRespVO;
import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import java.time.LocalDate;
import java.util.List;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

/**
 * ERP 历史销售数据 Mapper
 *
 * @author zong peng
 */
@Mapper
@DS("clickhouse")
public interface ErpForecastSalesMapper {

  List<ErpShopOrItemRespVO> selectShopList();

  List<ErpShopOrItemRespVO> selectItemList();

  List<ErpItemPriceVO> selectItemPriceList();

  /**
   * 根据条件查询原始应计销量记录
   *
   * @param reqVO 查询条件
   * @return 包含日期、商品的配送和销售情况
   */
  List<ErpForecastHisShopItemRespVO> selectSalesDataListByReqVO(
      @Param("reqVO") ErpForecastHisShopItemReqVO reqVO);

  /**
   * 根据条件查询原始应计销量记录
   *
   * @param reqVO 查询条件
   * @return 包含日期、商品的配送和销售情况
   */
  List<ErpForecastHisShopItemRespVO> selectSalesDetailByReqVO(
      @Param("reqVO") ErpForecastHisShopItemReqVO reqVO);

  /**
   * 根据条件查询原始应计销量记录
   *
   * @param reqVO 查询条件
   * @return 包含日期、商品的配送和销售情况
   */
  List<ErpForecastHisShopItemRespVO> selectSalesDetailByReqVOPaged(
      @Param("reqVO") ErpForecastHisShopItemReqVO reqVO);

  long countSalesData(@Param("reqVO") ErpForecastHisShopItemReqVO reqVO);

  /**
   * 根据条件查询应计销量 日期-门店-商品
   *
   * @param reqVO 查询条件
   * @return 包含日期、门店、商品的配送和销售情况
   */
  IPage<ErpForecastHisShopItemRespVO> selectAccruedListPageByReqVO(
      Page<ErpForecastHisShopItemRespVO> page, @Param("reqVO") ErpForecastHisShopItemReqVO reqVO);

  /**
   * 根据条件查询应计销量 【日期-门店】 或 【日期-商品】
   *
   * @param reqVO 查询条件
   * @return 包含日期、商品的配送和销售情况
   */
  IPage<ErpForecastHisShopItemRespVO> selectAccruedGroupByShopOrItemListPageByReqVO(
      Page<ErpForecastHisShopItemRespVO> page, @Param("reqVO") ErpForecastHisShopItemReqVO reqVO);

  /**
   * 根据条件查询实际销量 日期-门店-商品
   *
   * @param reqVO 查询条件
   * @return 包含日期、门店、商品的配送和销售情况
   */
  IPage<ErpForecastHisShopItemRespVO> selectActualListPageByReqVO(
      Page<ErpForecastHisShopItemRespVO> page, @Param("reqVO") ErpForecastHisShopItemReqVO reqVO);

  /**
   * 根据条件查询实际销量 【日期-门店】 或 【日期-商品】
   *
   * @param reqVO 查询条件
   * @return 包含日期、门店的配送和销售情况
   */
  IPage<ErpForecastHisShopItemRespVO> selectActualGroupByShopOrItemListPageByReqVO(
      Page<ErpForecastHisShopItemRespVO> page, @Param("reqVO") ErpForecastHisShopItemReqVO reqVO);

  /**
   * 按周查询应计销售 根据 【周-门店】 或 【周-商品】 汇总配送销售情况
   *
   * @param reqVO 查询条件
   * @return 包含周数、门店的配送和销售情况
   */
  IPage<ErpForecastHisShopItemRespVO> selectWeekAccruedGroupByShopOrItemListPageByReqVO(
      Page<ErpForecastHisShopItemRespVO> page, @Param("reqVO") ErpForecastHisShopItemReqVO reqVO);

  /**
   * 按周查询实际销售 根据 周-门店 汇总配送销售情况
   *
   * @param reqVO 查询条件
   * @return 包含周数、门店的配送和销售情况
   */
  IPage<ErpForecastHisShopItemRespVO> selectWeekActualGroupByShopOrItemListPageByReqVO(
      Page<ErpForecastHisShopItemRespVO> page, @Param("reqVO") ErpForecastHisShopItemReqVO reqVO);

  /**
   * 按指定星期几查询同期实际销售 根据 周-商品 汇总， 按照选择的门店范围限制配送销售情况
   *
   * @param reqVO 查询条件
   * @return 包含周数、门店的配送和销售情况
   */
  List<ErpForecastHisShopItemRespVO> selectActualSamePeriodSalesItemListPageByReqVO(
      @Param("reqVO") ErpForecastHisShopItemReqVO reqVO);

  /**
   * 按指定星期几查询同期应计销售，包含早配晨配和库存数据 根据 周-商品 汇总， 按照选择的门店范围限制配送销售情况
   *
   * @param reqVO 查询条件
   * @return 包含周数、门店的配送和销售情况
   */
  List<ErpForecastHisShopItemRespVO> selectAccruedSamePeriodSalesItemListPageByReqVO(
      @Param("reqVO") ErpForecastHisShopItemReqVO reqVO);

  /**
   * 查询门店商品配送销售数据 -- 按日汇总
   *
   * @param reqVO 查询条件
   * @return 汇总数据
   */
  List<ErpDistributeAndSalesRespVO> selectDistributeAndSalesListByReqVO(
      @Param("reqVO") ErpForecastHisShopItemReqVO reqVO);

  /**
   * 查询每日预测销售数据
   *
   * @param reqVO 查询条件
   * @return 预测数据
   */
  List<ErpForecastDetailRespVO> getForecastDailySaleAmount(
      @Param("reqVO") ErpForecastSalesReqVO reqVO);

  /**
   * 获取时点销售数据
   *
   * @param reqVO 查询条件
   * @return 汇总数据
   */
  List<ErpForecastHisShopItemRespVO> getTimeSales(
      @Param("reqVO") ErpForecastHisShopItemReqVO reqVO);

  /**
   * 插入空盘修正数据
   *
   * @param dataList 空盘修正后的数据 包含：日期、门店、商品、上午销量、下午销量、全天总量
   */
  void insertEmptyRestoreSales(List<ErpForecastHisShopItemRespVO> dataList);

  /**
   * 批量删除空盘修正数据
   *
   * @param itemCode  商品编码
   * @param startDate 起始日期
   * @param endDate   截止日期
   */
  void batchDeleteEmptyRestoreSales(@Param("itemCode") String itemCode,
      @Param("startDate") LocalDate startDate, @Param("endDate") LocalDate endDate);

  /**
   * 查询修复空盘后的销售数据
   *
   * @param reqVO 查询条件
   * @return 修复空盘后的销售数据
   */
  List<ErpForecastHisShopItemRespVO> selectRestoreSalesDataListByReqVO(
      @Param("reqVO") ErpForecastHisShopItemReqVO reqVO);
}
