package cn.iocoder.yudao.module.erp.service.forecastInfluence;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.erp.enums.ErrorCodeConstants.FORECAST_INFLUENCE_NOT_EXISTS;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.module.erp.controller.admin.forecastInfluence.vo.ForecastInfluencePageReqVO;
import cn.iocoder.yudao.module.erp.controller.admin.forecastInfluence.vo.ForecastInfluenceSaveReqVO;
import cn.iocoder.yudao.module.erp.dal.dataobject.forecastInfluence.ForecastInfluenceDO;
import cn.iocoder.yudao.module.erp.dal.mysql.forecastInfluence.ForecastInfluenceMapper;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

/**
 * ERP 预测模型-环境影响量 Service 实现类
 *
 * @author zong peng
 */
@Service
@Validated
public class ForecastInfluenceServiceImpl implements ForecastInfluenceService {

    @Resource
    private ForecastInfluenceMapper forecastInfluenceMapper;

    @Override
    public Long createForecastInfluence(ForecastInfluenceSaveReqVO createReqVO) {
        // 插入
        ForecastInfluenceDO forecastInfluence = BeanUtils.toBean(createReqVO, ForecastInfluenceDO.class);
        forecastInfluenceMapper.insert(forecastInfluence);
        // 返回
        return forecastInfluence.getId();
    }

    @Override
    public void updateForecastInfluence(ForecastInfluenceSaveReqVO updateReqVO) {
        // 校验存在
        validateForecastInfluenceExists(updateReqVO.getId());
        // 更新
        ForecastInfluenceDO updateObj = BeanUtils.toBean(updateReqVO, ForecastInfluenceDO.class);
        forecastInfluenceMapper.updateById(updateObj);
    }

    @Override
    public void deleteForecastInfluence(Long id) {
        // 校验存在
        validateForecastInfluenceExists(id);
        // 删除
        forecastInfluenceMapper.deleteById(id);
    }

    private void validateForecastInfluenceExists(Long id) {
        if (forecastInfluenceMapper.selectById(id) == null) {
            throw exception(FORECAST_INFLUENCE_NOT_EXISTS);
        }
    }

    @Override
    public ForecastInfluenceDO getForecastInfluence(Long id) {
        return forecastInfluenceMapper.selectById(id);
    }

    @Override
    public PageResult<ForecastInfluenceDO> getForecastInfluencePage(ForecastInfluencePageReqVO pageReqVO) {
        return forecastInfluenceMapper.selectPage(pageReqVO);
    }

}