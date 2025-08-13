package cn.iocoder.yudao.module.erp.service.forecastHoliday;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.erp.enums.DictTypeConstants.STATCIS_HOLIDAY_SET;
import static cn.iocoder.yudao.module.erp.enums.ErrorCodeConstants.FORECAST_HOLIDAY_NOT_EXISTS;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.dict.core.DictFrameworkUtils;
import cn.iocoder.yudao.module.erp.controller.admin.forecastSales.vo.forecastHoliday.vo.ForecastHolidayPageReqVO;
import cn.iocoder.yudao.module.erp.controller.admin.forecastSales.vo.forecastHoliday.vo.ForecastHolidaySaveReqVO;
import cn.iocoder.yudao.module.erp.dal.dataobject.forecastHoliday.ForecastHolidayDO;
import cn.iocoder.yudao.module.erp.dal.mysql.forecastHoliday.ForecastHolidayMapper;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

/**
 * ERP 预测模型-节假日维护 Service 实现类
 *
 * @author zong peng
 */
@Service
@Validated
public class ForecastHolidayServiceImpl implements ForecastHolidayService {

    @Resource
    private ForecastHolidayMapper forecastHolidayMapper;

    @Override
    public Long createForecastHoliday(ForecastHolidaySaveReqVO createReqVO) {
        // 插入
        ForecastHolidayDO forecastHoliday = BeanUtils.toBean(createReqVO, ForecastHolidayDO.class);
        forecastHoliday.setHolidayName(DictFrameworkUtils.parseDictDataLabel(STATCIS_HOLIDAY_SET,
            forecastHoliday.getHolidayId()));
        forecastHolidayMapper.insert(forecastHoliday);
        // 返回
        return forecastHoliday.getId();
    }

    @Override
    public void updateForecastHoliday(ForecastHolidaySaveReqVO updateReqVO) {
        // 校验存在
        validateForecastHolidayExists(updateReqVO.getId());
        // 更新
        ForecastHolidayDO updateObj = BeanUtils.toBean(updateReqVO, ForecastHolidayDO.class);
        forecastHolidayMapper.updateById(updateObj);
    }

    @Override
    public void deleteForecastHoliday(Long id) {
        // 校验存在
        validateForecastHolidayExists(id);
        // 删除
        forecastHolidayMapper.deleteById(id);
    }

    private void validateForecastHolidayExists(Long id) {
        if (forecastHolidayMapper.selectById(id) == null) {
            throw exception(FORECAST_HOLIDAY_NOT_EXISTS);
        }
    }

    @Override
    public ForecastHolidayDO getForecastHoliday(Long id) {
        ForecastHolidayDO forecastHolidayDO = forecastHolidayMapper.selectById(id);
        forecastHolidayDO.setHolidayName(DictFrameworkUtils.parseDictDataLabel(STATCIS_HOLIDAY_SET,forecastHolidayDO.getHolidayId()));
        return forecastHolidayMapper.selectById(id);
    }

    @Override
    public PageResult<ForecastHolidayDO> getForecastHolidayPage(ForecastHolidayPageReqVO pageReqVO) {
        return forecastHolidayMapper.selectPage(pageReqVO);
    }

}