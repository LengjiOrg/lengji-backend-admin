package cn.iocoder.yudao.module.erp.service.forecastDailySalePlan;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.erp.enums.ErrorCodeConstants.FORECAST_DAILY_SALE_PLAN_DATE_EXIST;
import static cn.iocoder.yudao.module.erp.enums.ErrorCodeConstants.FORECAST_DAILY_SALE_PLAN_NOT_EXISTS;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.module.erp.controller.admin.forecastDailySalePlan.vo.ForecastDailySalePlanPageReqVO;
import cn.iocoder.yudao.module.erp.controller.admin.forecastDailySalePlan.vo.ForecastDailySalePlanSaveReqVO;
import cn.iocoder.yudao.module.erp.dal.dataobject.forecastDailySalePlan1.ForecastDailySalePlanDO;
import cn.iocoder.yudao.module.erp.dal.mysql.forecastDailySalePlan.ForecastDailySalePlanMapper;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

/**
 * ERP 预测模型-每日销售计划记录 Service 实现类
 *
 * @author zong peng
 */
@Service
@Validated
public class ForecastDailySalePlanServiceImpl implements ForecastDailySalePlanService {

    @Resource
    private ForecastDailySalePlanMapper forecastDailySalePlanMapper;

    @Override
//    @Lock4j(keys = "'createDailySalePlan:' + #createReqVO.getDate()", expire = 30)
    public Long createForecastDailySalePlan(ForecastDailySalePlanSaveReqVO createReqVO) {
        // 校验日期唯一性
        ForecastDailySalePlanDO existDO = forecastDailySalePlanMapper.selectFirstOne(
            ForecastDailySalePlanDO::getDate, createReqVO.getDate());
        if (existDO != null){
            throw exception(FORECAST_DAILY_SALE_PLAN_DATE_EXIST);
        }

        // 插入
        ForecastDailySalePlanDO forecastDailySalePlan = BeanUtils.toBean(createReqVO, ForecastDailySalePlanDO.class);
        forecastDailySalePlanMapper.insert(forecastDailySalePlan);
        // 返回
        return forecastDailySalePlan.getId();
    }

    @Override
    public void updateForecastDailySalePlan(ForecastDailySalePlanSaveReqVO updateReqVO) {
        // 校验存在
        validateForecastDailySalePlanExists(updateReqVO.getId());
        // 更新
        ForecastDailySalePlanDO updateObj = BeanUtils.toBean(updateReqVO, ForecastDailySalePlanDO.class);
        forecastDailySalePlanMapper.updateById(updateObj);
    }

    @Override
    public void deleteForecastDailySalePlan(Long id) {
        // 校验存在
        validateForecastDailySalePlanExists(id);
        // 删除
        forecastDailySalePlanMapper.deleteById(id);
    }

    private void validateForecastDailySalePlanExists(Long id) {
        if (forecastDailySalePlanMapper.selectById(id) == null) {
            throw exception(FORECAST_DAILY_SALE_PLAN_NOT_EXISTS);
        }
    }

    @Override
    public ForecastDailySalePlanDO getForecastDailySalePlan(Long id) {
        return forecastDailySalePlanMapper.selectById(id);
    }

    @Override
    public PageResult<ForecastDailySalePlanDO> getForecastDailySalePlanPage(ForecastDailySalePlanPageReqVO pageReqVO) {
        return forecastDailySalePlanMapper.selectPage(pageReqVO);
    }

}