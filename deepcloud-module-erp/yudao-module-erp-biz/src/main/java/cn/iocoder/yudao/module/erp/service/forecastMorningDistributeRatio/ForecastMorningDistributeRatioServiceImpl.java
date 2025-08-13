package cn.iocoder.yudao.module.erp.service.forecastMorningDistributeRatio;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.erp.enums.ErrorCodeConstants.FORECAST_MORNING_DISTRIBUTE_RATIO_NOT_EXISTS;
import static cn.iocoder.yudao.module.erp.enums.ErrorCodeConstants.FORECAST_MORNING_DISTRIBUTE_RATIO_SALES_PERCENT_EXISTS;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.erp.controller.admin.forecastMorningDistributeRatio.vo.ForecastMorningDistributeRatioPageReqVO;
import cn.iocoder.yudao.module.erp.controller.admin.forecastMorningDistributeRatio.vo.ForecastMorningDistributeRatioSaveReqVO;
import cn.iocoder.yudao.module.erp.dal.dataobject.forecastMorningDistributeRatio.ForecastMorningDistributeRatioDO;
import cn.iocoder.yudao.module.erp.dal.mysql.forecastMorningDistributeRatio.ForecastMorningDistributeRatioMapper;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

/**
 * ERP 预测模型-早配比例系数关系记录 Service 实现类
 *
 * @author zong peng
 */
@Service
@Validated
public class ForecastMorningDistributeRatioServiceImpl implements ForecastMorningDistributeRatioService {

    @Resource
    private ForecastMorningDistributeRatioMapper forecastMorningDistributeRatioMapper;

    @Override
    public Long createForecastMorningDistributeRatio(ForecastMorningDistributeRatioSaveReqVO createReqVO) {
        // 校验销售比例是否存在
        validateSalesPercentExists(createReqVO);
        // 插入
        ForecastMorningDistributeRatioDO forecastMorningDistributeRatio = BeanUtils.toBean(createReqVO, ForecastMorningDistributeRatioDO.class);
        forecastMorningDistributeRatioMapper.insert(forecastMorningDistributeRatio);
        // 返回
        return forecastMorningDistributeRatio.getId();
    }

    @Override
    public void updateForecastMorningDistributeRatio(ForecastMorningDistributeRatioSaveReqVO updateReqVO) {
        // 校验待更新的销售比例是否存在
        validateSalesPercentExists(updateReqVO);
        // 校验更新的记录主体是否存在
        validateForecastMorningDistributeRatioExists(updateReqVO.getId());
        // 更新
        ForecastMorningDistributeRatioDO updateObj = BeanUtils.toBean(updateReqVO, ForecastMorningDistributeRatioDO.class);
        forecastMorningDistributeRatioMapper.updateById(updateObj);
    }

    @Override
    public void deleteForecastMorningDistributeRatio(Long id) {
        // 校验存在
        validateForecastMorningDistributeRatioExists(id);
        // 删除
        forecastMorningDistributeRatioMapper.deleteById(id);
    }

    private void validateForecastMorningDistributeRatioExists(Long id) {
        if (forecastMorningDistributeRatioMapper.selectById(id) == null) {
            throw exception(FORECAST_MORNING_DISTRIBUTE_RATIO_NOT_EXISTS);
        }
    }

    private void validateSalesPercentExists(ForecastMorningDistributeRatioSaveReqVO reqVO) {
        LambdaQueryWrapperX<ForecastMorningDistributeRatioDO> queryWrapper = new LambdaQueryWrapperX<>();
        queryWrapper.eq(ForecastMorningDistributeRatioDO::getSalesPercent, reqVO.getSalesPercent());

        if (reqVO.getId() != null) {
            // 如果是更新记录，排除当前记录
            queryWrapper.ne(ForecastMorningDistributeRatioDO::getId, reqVO.getId());
        }

        // 查询是否存在相同的销售比例
        if (forecastMorningDistributeRatioMapper.selectOne(queryWrapper) != null) {
            throw exception(FORECAST_MORNING_DISTRIBUTE_RATIO_SALES_PERCENT_EXISTS);
        }
    }

    @Override
    public ForecastMorningDistributeRatioDO getForecastMorningDistributeRatio(Long id) {
        return forecastMorningDistributeRatioMapper.selectById(id);
    }

    @Override
    public PageResult<ForecastMorningDistributeRatioDO> getForecastMorningDistributeRatioPage(ForecastMorningDistributeRatioPageReqVO pageReqVO) {
        return forecastMorningDistributeRatioMapper.selectPage(pageReqVO);
    }

}