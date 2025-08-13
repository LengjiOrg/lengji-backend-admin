package cn.iocoder.yudao.module.erp.service.forecastTemplateStore;

import org.springframework.stereotype.Service;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import cn.iocoder.yudao.module.erp.controller.admin.forecastTemplateStore.vo.*;
import cn.iocoder.yudao.module.erp.dal.dataobject.forecastTemplateStore.ForecastTemplateStoreDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;

import cn.iocoder.yudao.module.erp.dal.mysql.forecastTemplateStore.ForecastTemplateStoreMapper;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.erp.enums.ErrorCodeConstants.*;

/**
 * ERP 预测模型-模板门店配置 Service 实现类
 *
 * @author zong peng
 */
@Service
@Validated
public class ForecastTemplateStoreServiceImpl implements ForecastTemplateStoreService {

    @Resource
    private ForecastTemplateStoreMapper forecastTemplateStoreMapper;

    @Override
    public Long createForecastTemplateStore(ForecastTemplateStoreSaveReqVO createReqVO) {
        // 插入
        ForecastTemplateStoreDO forecastTemplateStore = BeanUtils.toBean(createReqVO, ForecastTemplateStoreDO.class);
        forecastTemplateStoreMapper.insert(forecastTemplateStore);
        // 返回
        return forecastTemplateStore.getId();
    }

    @Override
    public void updateForecastTemplateStore(ForecastTemplateStoreSaveReqVO updateReqVO) {
        // 校验存在
        validateForecastTemplateStoreExists(updateReqVO.getId());
        // 更新
        ForecastTemplateStoreDO updateObj = BeanUtils.toBean(updateReqVO, ForecastTemplateStoreDO.class);
        forecastTemplateStoreMapper.updateById(updateObj);
    }

    @Override
    public void deleteForecastTemplateStore(Long id) {
        // 校验存在
        validateForecastTemplateStoreExists(id);
        // 删除
        forecastTemplateStoreMapper.deleteById(id);
    }

    private void validateForecastTemplateStoreExists(Long id) {
        if (forecastTemplateStoreMapper.selectById(id) == null) {
            throw exception(FORECAST_TEMPLATE_STORE_NOT_EXISTS);
        }
    }

    @Override
    public ForecastTemplateStoreDO getForecastTemplateStore(Long id) {
        return forecastTemplateStoreMapper.selectById(id);
    }

    @Override
    public PageResult<ForecastTemplateStoreDO> getForecastTemplateStorePage(ForecastTemplateStorePageReqVO pageReqVO) {
        return forecastTemplateStoreMapper.selectPage(pageReqVO);
    }

}