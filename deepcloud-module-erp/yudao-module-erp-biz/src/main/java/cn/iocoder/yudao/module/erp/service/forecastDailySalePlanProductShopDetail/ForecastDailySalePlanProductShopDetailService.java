package cn.iocoder.yudao.module.erp.service.forecastDailySalePlanProductShopDetail;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.erp.controller.admin.forecastDailySalePlanProductShopDetail.vo.ForecastDailySalePlanProductShopDetailPageReqVO;
import cn.iocoder.yudao.module.erp.controller.admin.forecastDailySalePlanProductShopDetail.vo.ForecastDailySalePlanProductShopDetailRespVO;
import cn.iocoder.yudao.module.erp.controller.admin.forecastDailySalePlanProductShopDetail.vo.ForecastDailySalePlanProductShopDetailSaveReqVO;
import cn.iocoder.yudao.module.erp.controller.admin.forecastDailySalePlanProductShopDetail.vo.ForecastDailySalePlanProductShopImportExcelVO;
import cn.iocoder.yudao.module.erp.dal.dataobject.forecastDailySalePlanProductDetail.ForecastDailySalePlanProductDetailDO;
import cn.iocoder.yudao.module.erp.dal.dataobject.forecastDailySalePlanProductShopDetail.ForecastDailySalePlanProductShopDetailDO;
import jakarta.validation.Valid;
import java.time.LocalDate;
import java.util.List;

/**
 * ERP 预测模型-每日各商品各门店销售总量计划记录 Service 接口
 *
 * @author zong peng
 */
public interface ForecastDailySalePlanProductShopDetailService {

    /**
     * 创建ERP 预测模型-每日各商品各门店销售总量计划记录
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createForecastDailySalePlanProductShopDetail(@Valid ForecastDailySalePlanProductShopDetailSaveReqVO createReqVO);

    /**
     * 更新ERP 预测模型-每日各商品各门店销售总量计划记录
     *
     * @param updateReqList 更新信息
     */
    List<ForecastDailySalePlanProductShopDetailRespVO> updateForecastDailySalePlanProductShopDetail(
        Long planId, LocalDate[] hisSalesDateList,List<ForecastDailySalePlanProductDetailDO> detailDOList,
        @Valid List<ForecastDailySalePlanProductShopDetailSaveReqVO> updateReqList);

    /**
     * @param date 计划日期
     * @return 单日门店商品的总计划销量
     */
    List<ForecastDailySalePlanProductShopDetailRespVO> getDailySalePlanProductShopDetailBySaleDate(LocalDate date);

    /**
     * 删除ERP 预测模型-每日各商品各门店销售总量计划记录
     *
     * @param id 编号
     */
    void deleteForecastDailySalePlanProductShopDetail(Long id);

    /**
     * 获得ERP 预测模型-每日各商品各门店销售总量计划记录
     *
     * @param id 编号
     * @return ERP 预测模型-每日各商品各门店销售总量计划记录
     */
    ForecastDailySalePlanProductShopDetailDO getForecastDailySalePlanProductShopDetail(Long id);

    /**
     * 获得ERP 预测模型-每日各商品各门店销售总量计划记录分页
     *
     * @param pageReqVO 分页查询
     * @return ERP 预测模型-每日各商品各门店销售总量计划记录分页
     */
    PageResult<ForecastDailySalePlanProductShopDetailDO> getForecastDailySalePlanProductShopDetailPage(ForecastDailySalePlanProductShopDetailPageReqVO pageReqVO);

    /**
     * 导入商品门店预测总量
     */
    void importDailyProduct(Long id, List<ForecastDailySalePlanProductShopImportExcelVO> list);

    /**
     * 根据计划主表的id，查询每日门店商品全天总量计划记录条数
     * @param planId 计划主表id
     * @return 记录条数
     */
    Long queryForecastProductShopDetailCountByPlanId(Long planId);
}