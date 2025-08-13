package cn.iocoder.yudao.module.erp.dal.mysql.forecastDailySalePlan;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.erp.dal.dataobject.forecastDailySalePlan1.ForecastDailySalePlanDO;
import org.apache.ibatis.annotations.Mapper;
import cn.iocoder.yudao.module.erp.controller.admin.forecastDailySalePlan.vo.*;

/**
 * ERP 预测模型-每日销售计划记录 Mapper
 *
 * @author zong peng
 */
@Mapper
public interface ForecastDailySalePlanMapper extends BaseMapperX<ForecastDailySalePlanDO> {

    default PageResult<ForecastDailySalePlanDO> selectPage(ForecastDailySalePlanPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<ForecastDailySalePlanDO>()
                .betweenIfPresent(ForecastDailySalePlanDO::getDate, reqVO.getDate())
                .betweenIfPresent(ForecastDailySalePlanDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(ForecastDailySalePlanDO::getDate));
    }

}