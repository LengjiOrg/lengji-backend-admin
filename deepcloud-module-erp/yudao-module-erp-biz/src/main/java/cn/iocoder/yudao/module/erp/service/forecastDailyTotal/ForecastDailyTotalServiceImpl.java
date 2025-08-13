package cn.iocoder.yudao.module.erp.service.forecastDailyTotal;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.erp.enums.ErrorCodeConstants.FORECAST_DAILY_TOTAL_NOT_EXISTS;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.module.erp.controller.admin.forecastDailyTotal.vo.ForecastDailyTotalPageReqVO;
import cn.iocoder.yudao.module.erp.controller.admin.forecastDailyTotal.vo.ForecastDailyTotalSaveReqVO;
import cn.iocoder.yudao.module.erp.dal.dataobject.forecastDailyTotal.ForecastDailyTotalDO;
import cn.iocoder.yudao.module.erp.dal.mysql.forecastDailyTotal.ForecastDailyTotalMapper;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

/**
 * ERP 预测模型-每日全天预测总量 Service 实现类
 *
 * @author zong peng
 */
@Service
@Validated
@Slf4j
public class ForecastDailyTotalServiceImpl implements ForecastDailyTotalService {

  @Resource
  private ForecastDailyTotalMapper forecastDailyTotalMapper;

  @Override
  public Long createForecastDailyTotal(ForecastDailyTotalSaveReqVO createReqVO) {
    // 插入
    ForecastDailyTotalDO forecastDailyTotal = BeanUtils.toBean(createReqVO,
        ForecastDailyTotalDO.class);
    forecastDailyTotalMapper.insert(forecastDailyTotal);
    // 返回
    return forecastDailyTotal.getId();
  }

  @Override
  public void updateForecastDailyTotal(ForecastDailyTotalSaveReqVO updateReqVO) {
    // 校验存在
    validateForecastDailyTotalExists(updateReqVO.getId());
    // 更新
    ForecastDailyTotalDO updateObj = BeanUtils.toBean(updateReqVO, ForecastDailyTotalDO.class);
    forecastDailyTotalMapper.updateById(updateObj);
  }

  @Override
  public void deleteForecastDailyTotal(Long id) {
    // 校验存在
    validateForecastDailyTotalExists(id);
    // 删除
    forecastDailyTotalMapper.deleteById(id);
  }

  private void validateForecastDailyTotalExists(Long id) {
    if (forecastDailyTotalMapper.selectById(id) == null) {
      throw exception(FORECAST_DAILY_TOTAL_NOT_EXISTS);
    }
  }

  @Override
  public ForecastDailyTotalDO getForecastDailyTotal(Long id) {
    return forecastDailyTotalMapper.selectById(id);
  }

  @Override
  public PageResult<ForecastDailyTotalDO> getForecastDailyTotalPage(
      ForecastDailyTotalPageReqVO pageReqVO) {
    return forecastDailyTotalMapper.selectPage(pageReqVO);
  }

}