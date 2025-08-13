package cn.iocoder.yudao.module.erp.service.forecastSales;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.erp.controller.admin.forecastSales.vo.staticSales.*;

import java.util.List;

/**
 * ERP 销售模型预测 Service 接口
 *
 * @author zone peng
 */
public interface ErpStaticSalesService {

    /**
     * 查询门店列表
     *
     * @return 门店列表
     */
    List<ErpShopOrItemRespVO> getShopList();

    /**
     * 查询商品列表
     *
     * @return 商品列表
     */
    List<ErpShopOrItemRespVO> getItemList();

    /**
     * 获取历史销量 -- 查询条件包含 是否统计参与模型商品、门店或商品编码、统计日期范围、统计应计或实际销售数据等
     *
     * @param reqVO 查询条件
     * @return 历史销售数据
     */
    PageResult<ErpForecastHisShopItemRespVO> getHisSalesDataListPage(ErpForecastHisShopItemReqVO reqVO);

    /**
     * 获取历史销量 -- 查询条件包含 是否统计参与模型商品、门店或商品编码、日期范围、同期统计周几、统计应计或实际销售数据等
     *
     * @param reqVO 查询条件
     * @return 历史同期的销售数据
     */
    List<ErpForecastHisShopItemRespVO> getSamePeriodSalesList(ErpForecastHisShopItemReqVO reqVO);

    /**
     * 查询门店商品配送销售数据 按日汇总
     *
     * @param reqVO 查询条件
     * @return 汇总配送销售数据
     */
    List<ErpDistributeAndSalesRespVO> getDistributeAndSalesList(ErpForecastHisShopItemReqVO reqVO);

    /**
     * 查询门店商品时点销售
     *
     * @param reqVO 查询条件
     */
    List<ErpForecastHisShopItemRespVO> queryTimeSales(ErpForecastHisShopItemReqVO reqVO);
}
