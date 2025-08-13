package cn.iocoder.yudao.module.erp.service.forecastDailySalePlanProductShopLunchDetail;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.erp.controller.admin.forecastDailySalePlanProductShopLunchDetail.vo.ForecastDailySalePlanProductShopLunchDetailPageReqVO;
import cn.iocoder.yudao.module.erp.controller.admin.forecastDailySalePlanProductShopLunchDetail.vo.ForecastDailySalePlanProductShopLunchDetailSaveReqVO;
import cn.iocoder.yudao.module.erp.dal.dataobject.forecastDailySalePlanProductShopLunchDetail.ForecastDailySalePlanProductShopLunchDetailDO;
import jakarta.validation.Valid;
import java.util.List;

/**
 * ERP 预测模型-每日各商品各门店午配计划记录 Service 接口
 *
 * @author zong peng
 */
public interface ForecastDailySalePlanProductShopLunchDetailService {

    /**
     * 创建ERP 预测模型-每日各商品各门店午配计划记录
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createForecastDailySalePlanProductShopLunchDetail(@Valid ForecastDailySalePlanProductShopLunchDetailSaveReqVO createReqVO);

    /**
     * 更新ERP 预测模型-每日各商品各门店午配计划记录
     *
     * @param updateReqVO 更新信息
     */
    void updateForecastDailySalePlanProductShopLunchDetail(@Valid List<ForecastDailySalePlanProductShopLunchDetailSaveReqVO> updateReqVO);

    /**
     * 删除ERP 预测模型-每日各商品各门店午配计划记录
     *
     * @param id 编号
     */
    void deleteForecastDailySalePlanProductShopLunchDetail(Long id);

    /**
     * 获得ERP 预测模型-每日各商品各门店午配计划记录
     *
     * @param id 编号
     * @return ERP 预测模型-每日各商品各门店午配计划记录
     */
    ForecastDailySalePlanProductShopLunchDetailDO getForecastDailySalePlanProductShopLunchDetail(Long id);

    /**
     * 获得ERP 预测模型-每日各商品各门店午配计划记录分页
     *
     * @param pageReqVO 分页查询
     * @return ERP 预测模型-每日各商品各门店午配计划记录分页
     */
    PageResult<ForecastDailySalePlanProductShopLunchDetailDO> getForecastDailySalePlanProductShopLunchDetailPage(ForecastDailySalePlanProductShopLunchDetailPageReqVO pageReqVO);

}