package cn.iocoder.yudao.module.erp.service.forecastSales;

import cn.iocoder.yudao.module.erp.controller.admin.forecastSales.vo.staticSales.*;

import java.util.List;

/**
 * ERP 销售模型预测 Service 接口
 *
 * @author zone peng
 */
public interface ErpForecastSalesService {

    /**
     * 查询门店商品配送销售数据 按日汇总
     *
     * @param reqVO 查询条件
     */
    List<ErpForecastDetailRespVO> forecastDailySaleAmount(ErpForecastSalesReqVO reqVO);

}
