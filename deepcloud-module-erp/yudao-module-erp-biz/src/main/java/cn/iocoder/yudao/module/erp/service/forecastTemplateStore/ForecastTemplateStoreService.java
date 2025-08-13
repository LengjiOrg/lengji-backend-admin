package cn.iocoder.yudao.module.erp.service.forecastTemplateStore;

import java.util.*;
import jakarta.validation.*;
import cn.iocoder.yudao.module.erp.controller.admin.forecastTemplateStore.vo.*;
import cn.iocoder.yudao.module.erp.dal.dataobject.forecastTemplateStore.ForecastTemplateStoreDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;

/**
 * ERP 预测模型-模板门店配置 Service 接口
 *
 * @author zong peng
 */
public interface ForecastTemplateStoreService {

    /**
     * 创建ERP 预测模型-模板门店配置
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createForecastTemplateStore(@Valid ForecastTemplateStoreSaveReqVO createReqVO);

    /**
     * 更新ERP 预测模型-模板门店配置
     *
     * @param updateReqVO 更新信息
     */
    void updateForecastTemplateStore(@Valid ForecastTemplateStoreSaveReqVO updateReqVO);

    /**
     * 删除ERP 预测模型-模板门店配置
     *
     * @param id 编号
     */
    void deleteForecastTemplateStore(Long id);

    /**
     * 获得ERP 预测模型-模板门店配置
     *
     * @param id 编号
     * @return ERP 预测模型-模板门店配置
     */
    ForecastTemplateStoreDO getForecastTemplateStore(Long id);

    /**
     * 获得ERP 预测模型-模板门店配置分页
     *
     * @param pageReqVO 分页查询
     * @return ERP 预测模型-模板门店配置分页
     */
    PageResult<ForecastTemplateStoreDO> getForecastTemplateStorePage(ForecastTemplateStorePageReqVO pageReqVO);

}