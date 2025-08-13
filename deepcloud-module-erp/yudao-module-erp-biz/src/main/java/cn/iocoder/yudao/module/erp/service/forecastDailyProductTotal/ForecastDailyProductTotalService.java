package cn.iocoder.yudao.module.erp.service.forecastDailyProductTotal;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.erp.api.forecastSales.dto.ForecastDailyProductSalesDto;
import cn.iocoder.yudao.module.erp.controller.admin.forecastDailyProductTotal.vo.ForecastDailyProductTotalPageReqVO;
import cn.iocoder.yudao.module.erp.controller.admin.forecastDailyProductTotal.vo.ForecastDailyProductTotalRespVO;
import cn.iocoder.yudao.module.erp.controller.admin.forecastDailyProductTotal.vo.ForecastDailyProductTotalSaveReqVO;
import cn.iocoder.yudao.module.erp.controller.admin.forecastDailyTotal.vo.ForecastDailyTotalPageReqVO;
import cn.iocoder.yudao.module.erp.dal.dataobject.forecastDailyProductTotal.ForecastDailyProductTotalDO;
import jakarta.validation.Valid;
import java.util.List;

/**
 * ERP 预测模型-每日商品预测总量 Service 接口
 *
 * @author zong peng
 */
public interface ForecastDailyProductTotalService {

    /**
     * 创建ERP 预测模型-每日商品预测总量
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createForecastDailyProductTotal(@Valid ForecastDailyProductTotalSaveReqVO createReqVO);

    /**
     * 更新ERP 预测模型-每日商品预测总量
     *
     * @param updateReqVO 更新信息
     */
    void updateForecastDailyProductTotal(@Valid ForecastDailyProductTotalSaveReqVO updateReqVO);

    /**
     * 删除ERP 预测模型-每日商品预测总量
     *
     * @param id 编号
     */
    void deleteForecastDailyProductTotal(Long id);

    /**
     * 获得ERP 预测模型-每日商品预测总量
     *
     * @param id 编号
     * @return ERP 预测模型-每日商品预测总量
     */
    ForecastDailyProductTotalDO getForecastDailyProductTotal(Long id);

    /**
     * 获得ERP 预测模型-每日商品预测总量分页
     *
     * @param pageReqVO 分页查询
     * @return ERP 预测模型-每日商品预测总量分页
     */
    PageResult<ForecastDailyProductTotalDO> getForecastDailyProductTotalPage(ForecastDailyProductTotalPageReqVO pageReqVO);

    /**
     * 获得ERP 预测模型-每日商品预测总量分页
     *
     * @param pageReqVO 分页查询
     * @return ERP 预测模型-每日商品预测总量分页
     */
    List<ForecastDailyProductTotalRespVO> getForecastDailyProductTotalAmount(ForecastDailyProductTotalPageReqVO pageReqVO);


    /**
     * 根据传入的预测天数范围生成预测数据
     *
     * @param pageReqVO 预测条件
     */
    String generateForecastDailyTotal(ForecastDailyTotalPageReqVO pageReqVO);

    List<ForecastDailyProductSalesDto> getDailyProductSalesList(
        String beginDateStr, String endDateStr,List<String> productCodeList);

}