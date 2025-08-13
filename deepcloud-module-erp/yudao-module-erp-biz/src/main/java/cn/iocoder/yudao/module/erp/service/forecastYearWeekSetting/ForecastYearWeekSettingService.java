package cn.iocoder.yudao.module.erp.service.forecastYearWeekSetting;

import jakarta.validation.*;
import cn.iocoder.yudao.module.erp.controller.admin.forecastYearWeekSetting.vo.*;
import cn.iocoder.yudao.module.erp.dal.dataobject.forecastYearWeekSetting.ForecastYearWeekSettingDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;

/**
 * ERP 预测模型-年周起始日期记录 Service 接口
 *
 * @author zong peng
 */
public interface ForecastYearWeekSettingService {

    /**
     * 创建ERP 预测模型-年周起始日期记录
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createForecastYearWeekSetting(@Valid ForecastYearWeekSettingSaveReqVO createReqVO);

    /**
     * 更新ERP 预测模型-年周起始日期记录
     *
     * @param updateReqVO 更新信息
     */
    void updateForecastYearWeekSetting(@Valid ForecastYearWeekSettingSaveReqVO updateReqVO);

    /**
     * 删除ERP 预测模型-年周起始日期记录
     *
     * @param id 编号
     */
    void deleteForecastYearWeekSetting(Long id);

    /**
     * 获得ERP 预测模型-年周起始日期记录
     *
     * @param id 编号
     * @return ERP 预测模型-年周起始日期记录
     */
    ForecastYearWeekSettingDO getForecastYearWeekSetting(Long id);

    /**
     * 获得ERP 预测模型-年周起始日期记录分页
     *
     * @param pageReqVO 分页查询
     * @return ERP 预测模型-年周起始日期记录分页
     */
    PageResult<ForecastYearWeekSettingDO> getForecastYearWeekSettingPage(ForecastYearWeekSettingPageReqVO pageReqVO);

}