package cn.iocoder.yudao.module.erp.service.forecastDailySalePlan;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.erp.controller.admin.forecastDailySalePlan.vo.ForecastDailySalePlanPageReqVO;
import cn.iocoder.yudao.module.erp.controller.admin.forecastDailySalePlan.vo.ForecastDailySalePlanSaveReqVO;
import cn.iocoder.yudao.module.erp.dal.dataobject.forecastDailySalePlan1.ForecastDailySalePlanDO;
import jakarta.validation.Valid;

/**
 * ERP 预测模型-每日销售计划记录 Service 接口
 *
 * @author zong peng
 */
public interface ForecastDailySalePlanService {

    /**
     * 创建ERP 预测模型-每日销售计划记录
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createForecastDailySalePlan(@Valid ForecastDailySalePlanSaveReqVO createReqVO);

    /**
     * 更新ERP 预测模型-每日销售计划记录
     *
     * @param updateReqVO 更新信息
     */
    void updateForecastDailySalePlan(@Valid ForecastDailySalePlanSaveReqVO updateReqVO);

    /**
     * 删除ERP 预测模型-每日销售计划记录
     *
     * @param id 编号
     */
    void deleteForecastDailySalePlan(Long id);

    /**
     * 获得ERP 预测模型-每日销售计划记录
     *
     * @param id 编号
     * @return ERP 预测模型-每日销售计划记录
     */
    ForecastDailySalePlanDO getForecastDailySalePlan(Long id);

    /**
     * 获得ERP 预测模型-每日销售计划记录分页
     *
     * @param pageReqVO 分页查询
     * @return ERP 预测模型-每日销售计划记录分页
     */
    PageResult<ForecastDailySalePlanDO> getForecastDailySalePlanPage(ForecastDailySalePlanPageReqVO pageReqVO);

}