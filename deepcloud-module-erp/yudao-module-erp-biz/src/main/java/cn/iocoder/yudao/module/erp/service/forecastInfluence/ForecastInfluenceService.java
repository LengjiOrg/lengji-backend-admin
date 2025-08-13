package cn.iocoder.yudao.module.erp.service.forecastInfluence;

import jakarta.validation.*;
import cn.iocoder.yudao.module.erp.controller.admin.forecastInfluence.vo.*;
import cn.iocoder.yudao.module.erp.dal.dataobject.forecastInfluence.ForecastInfluenceDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;

/**
 * ERP 预测模型-环境影响量 Service 接口
 *
 * @author zong peng
 */
public interface ForecastInfluenceService {

    /**
     * 创建ERP 预测模型-环境影响量
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createForecastInfluence(@Valid ForecastInfluenceSaveReqVO createReqVO);

    /**
     * 更新ERP 预测模型-环境影响量
     *
     * @param updateReqVO 更新信息
     */
    void updateForecastInfluence(@Valid ForecastInfluenceSaveReqVO updateReqVO);

    /**
     * 删除ERP 预测模型-环境影响量
     *
     * @param id 编号
     */
    void deleteForecastInfluence(Long id);

    /**
     * 获得ERP 预测模型-环境影响量
     *
     * @param id 编号
     * @return ERP 预测模型-环境影响量
     */
    ForecastInfluenceDO getForecastInfluence(Long id);

    /**
     * 获得ERP 预测模型-环境影响量分页
     *
     * @param pageReqVO 分页查询
     * @return ERP 预测模型-环境影响量分页
     */
    PageResult<ForecastInfluenceDO> getForecastInfluencePage(ForecastInfluencePageReqVO pageReqVO);

}