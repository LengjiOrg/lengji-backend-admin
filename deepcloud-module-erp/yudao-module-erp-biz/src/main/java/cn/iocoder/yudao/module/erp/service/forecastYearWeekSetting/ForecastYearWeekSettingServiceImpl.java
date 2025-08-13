package cn.iocoder.yudao.module.erp.service.forecastYearWeekSetting;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.module.erp.controller.admin.forecastYearWeekSetting.vo.ForecastYearWeekSettingPageReqVO;
import cn.iocoder.yudao.module.erp.controller.admin.forecastYearWeekSetting.vo.ForecastYearWeekSettingSaveReqVO;
import cn.iocoder.yudao.module.erp.dal.dataobject.forecastYearWeekSetting.ForecastYearWeekSettingDO;
import cn.iocoder.yudao.module.erp.dal.mysql.forecastYearWeekSetting.ForecastYearWeekSettingMapper;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.erp.enums.ErrorCodeConstants.FORECAST_YEAR_WEEK_SETTING_NOT_EXISTS;

/**
 * ERP 预测模型-年周起始日期记录 Service 实现类
 *
 * @author zong peng
 */
@Service
@Validated
public class ForecastYearWeekSettingServiceImpl implements ForecastYearWeekSettingService {

    @Resource
    private ForecastYearWeekSettingMapper forecastYearWeekSettingMapper;

    @Override
    public Long createForecastYearWeekSetting(ForecastYearWeekSettingSaveReqVO createReqVO) {
        // 插入
        ForecastYearWeekSettingDO forecastYearWeekSetting = BeanUtils.toBean(createReqVO, ForecastYearWeekSettingDO.class);
        forecastYearWeekSettingMapper.insert(forecastYearWeekSetting);
        // 返回
        return forecastYearWeekSetting.getId();
    }

    @Override
    public void updateForecastYearWeekSetting(ForecastYearWeekSettingSaveReqVO updateReqVO) {
        // 校验存在
        validateForecastYearWeekSettingExists(updateReqVO.getId());
        // 更新
        ForecastYearWeekSettingDO updateObj = BeanUtils.toBean(updateReqVO, ForecastYearWeekSettingDO.class);
        forecastYearWeekSettingMapper.updateById(updateObj);
    }

    @Override
    public void deleteForecastYearWeekSetting(Long id) {
        // 校验存在
        validateForecastYearWeekSettingExists(id);
        // 删除
        forecastYearWeekSettingMapper.deleteById(id);
    }

    private void validateForecastYearWeekSettingExists(Long id) {
        if (forecastYearWeekSettingMapper.selectById(id) == null) {
            throw exception(FORECAST_YEAR_WEEK_SETTING_NOT_EXISTS);
        }
    }

    @Override
    public ForecastYearWeekSettingDO getForecastYearWeekSetting(Long id) {
        return forecastYearWeekSettingMapper.selectById(id);
    }

    @Override
    public PageResult<ForecastYearWeekSettingDO> getForecastYearWeekSettingPage(ForecastYearWeekSettingPageReqVO pageReqVO) {
        return forecastYearWeekSettingMapper.selectPage(pageReqVO);
    }

}