package cn.iocoder.yudao.module.erp.service.forecastDailySalePlanProductShopMorningDetail;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.erp.api.forecastSales.dto.ForecastMorningDistributeDto;
import cn.iocoder.yudao.module.erp.controller.admin.forecastDailySalePlanProductShopMorningDetail.vo.ForecastDailySalePlanProductShopMorningDetailPageReqVO;
import cn.iocoder.yudao.module.erp.controller.admin.forecastDailySalePlanProductShopMorningDetail.vo.ForecastDailySalePlanProductShopMorningDetailRespVO;
import cn.iocoder.yudao.module.erp.controller.admin.forecastDailySalePlanProductShopMorningDetail.vo.ForecastDailySalePlanProductShopMorningDetailSaveReqVO;
import cn.iocoder.yudao.module.erp.dal.dataobject.forecastDailySalePlanProductShopDetail.ForecastDailySalePlanProductShopDetailDO;
import cn.iocoder.yudao.module.erp.dal.dataobject.forecastDailySalePlanProductShopMorningDetail.ForecastDailySalePlanProductShopMorningDetailDO;
import jakarta.validation.Valid;
import java.time.LocalDate;
import java.util.List;

/**
 * ERP 预测模型-每日各商品各门店早配计划记录 Service 接口
 *
 * @author zong peng
 */
public interface ForecastDailySalePlanProductShopMorningDetailService {

    /**
     * 创建ERP 预测模型-每日各商品各门店早配计划记录
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createForecastDailySalePlanProductShopMorningDetail(@Valid ForecastDailySalePlanProductShopMorningDetailSaveReqVO createReqVO);

    /**
     * 更新ERP 预测模型-每日各商品各门店早配计划记录
     *
     * @param updateReqVO 更新信息
     */
    List<ForecastDailySalePlanProductShopMorningDetailRespVO> updateForecastDailySalePlanProductShopMorningDetail(Long planId, LocalDate[] hisSalesDateList,
        List<ForecastDailySalePlanProductShopDetailDO> forecastProductShopDetailList,
        @Valid List<ForecastDailySalePlanProductShopMorningDetailSaveReqVO> updateReqVO);

    /**
     * 删除ERP 预测模型-每日各商品各门店早配计划记录
     *
     * @param id 编号
     */
    void deleteForecastDailySalePlanProductShopMorningDetail(Long id);

    /**
     * 获得ERP 预测模型-每日各商品各门店早配计划记录
     *
     * @param id 编号
     * @return ERP 预测模型-每日各商品各门店早配计划记录
     */
    ForecastDailySalePlanProductShopMorningDetailDO getForecastDailySalePlanProductShopMorningDetail(Long id);

    /**
     * 获得ERP 预测模型-每日各商品各门店早配计划记录分页
     *
     * @param pageReqVO 分页查询
     * @return ERP 预测模型-每日各商品各门店早配计划记录分页
     */
    PageResult<ForecastDailySalePlanProductShopMorningDetailDO> getForecastDailySalePlanProductShopMorningDetailPage(ForecastDailySalePlanProductShopMorningDetailPageReqVO pageReqVO);

    /**
     * 根据计划主表的id，查询每日门店商品全天总量计划记录条数
     * @param planId 计划主表id
     * @return 记录条数
     */
    Long queryForecastMorningDistributeDetailCountByPlanId(Long planId);

    List<ForecastMorningDistributeDto> getMorningDistributeList(LocalDate date);
}