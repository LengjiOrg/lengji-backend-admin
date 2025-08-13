package cn.iocoder.yudao.module.erp.service.forecastDailyTotal;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.erp.controller.admin.forecastDailyTotal.vo.ForecastDailyTotalPageReqVO;
import cn.iocoder.yudao.module.erp.controller.admin.forecastDailyTotal.vo.ForecastDailyTotalSaveReqVO;
import cn.iocoder.yudao.module.erp.dal.dataobject.forecastDailyTotal.ForecastDailyTotalDO;
import jakarta.validation.Valid;

/**
 * ERP 预测模型-每日全天预测总量 Service 接口
 *
 * @author zong peng
 */
public interface ForecastDailyTotalService {

    /**
     * 创建ERP 预测模型-每日全天预测总量
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createForecastDailyTotal(@Valid ForecastDailyTotalSaveReqVO createReqVO);

    /**
     * 更新ERP 预测模型-每日全天预测总量
     *
     * @param updateReqVO 更新信息
     */
    void updateForecastDailyTotal(@Valid ForecastDailyTotalSaveReqVO updateReqVO);

    /**
     * 删除ERP 预测模型-每日全天预测总量
     *
     * @param id 编号
     */
    void deleteForecastDailyTotal(Long id);

    /**
     * 获得ERP 预测模型-每日全天预测总量
     *
     * @param id 编号
     * @return ERP 预测模型-每日全天预测总量
     */
    ForecastDailyTotalDO getForecastDailyTotal(Long id);

    /**
     * 获得ERP 预测模型-每日全天预测总量分页
     *
     * @param pageReqVO 分页查询
     * @return ERP 预测模型-每日全天预测总量分页
     */
    PageResult<ForecastDailyTotalDO> getForecastDailyTotalPage(ForecastDailyTotalPageReqVO pageReqVO);
}