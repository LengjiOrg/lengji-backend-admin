package cn.iocoder.yudao.module.erp.dal.mysql.forecastTemplateStore;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.erp.controller.admin.forecastTemplateStore.vo.ForecastTemplateStorePageReqVO;
import cn.iocoder.yudao.module.erp.dal.dataobject.forecastTemplateStore.ForecastTemplateStoreDO;
import org.apache.ibatis.annotations.Mapper;

/**
 * ERP 预测模型-模板门店配置 Mapper
 *
 * @author zong peng
 */
@Mapper
public interface ForecastTemplateStoreMapper extends BaseMapperX<ForecastTemplateStoreDO> {

    default PageResult<ForecastTemplateStoreDO> selectPage(ForecastTemplateStorePageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<ForecastTemplateStoreDO>()
                .betweenIfPresent(ForecastTemplateStoreDO::getDate, reqVO.getDate())
                .eqIfPresent(ForecastTemplateStoreDO::getStoreCode, reqVO.getStoreCode())
                .likeIfPresent(ForecastTemplateStoreDO::getStoreName, reqVO.getStoreName())
                .eqIfPresent(ForecastTemplateStoreDO::getTemplateStoreCode, reqVO.getTemplateStoreCode())
                .likeIfPresent(ForecastTemplateStoreDO::getTemplateStoreName, reqVO.getTemplateStoreName())
                .betweenIfPresent(ForecastTemplateStoreDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(ForecastTemplateStoreDO::getDate)
                .orderByAsc(ForecastTemplateStoreDO::getStoreCode));
    }

}