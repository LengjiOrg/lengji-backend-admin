package cn.iocoder.yudao.module.erp.dal.mysql.forecastDailySalePlanProductShopDetail;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.erp.dal.dataobject.forecastDailySalePlanProductShopDetail.ForecastDailySalePlanProductShopDetailDO;
import org.apache.ibatis.annotations.Mapper;
import cn.iocoder.yudao.module.erp.controller.admin.forecastDailySalePlanProductShopDetail.vo.*;

/**
 * ERP 预测模型-每日各商品各门店销售总量计划记录 Mapper
 *
 * @author zong peng
 */
@Mapper
public interface ForecastDailySalePlanProductShopDetailMapper extends BaseMapperX<ForecastDailySalePlanProductShopDetailDO> {

    default PageResult<ForecastDailySalePlanProductShopDetailDO> selectPage(ForecastDailySalePlanProductShopDetailPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<ForecastDailySalePlanProductShopDetailDO>()
                .eqIfPresent(ForecastDailySalePlanProductShopDetailDO::getPlanId, reqVO.getPlanId())
                .eqIfPresent(ForecastDailySalePlanProductShopDetailDO::getProductCode, reqVO.getProductCode())
                .likeIfPresent(ForecastDailySalePlanProductShopDetailDO::getProductName, reqVO.getProductName())
                .eqIfPresent(ForecastDailySalePlanProductShopDetailDO::getShopCode, reqVO.getShopCode())
                .likeIfPresent(ForecastDailySalePlanProductShopDetailDO::getShopName, reqVO.getShopName())
                .eqIfPresent(ForecastDailySalePlanProductShopDetailDO::getProductShopForecastPlan, reqVO.getProductShopForecastPlan())
                .eqIfPresent(ForecastDailySalePlanProductShopDetailDO::getFixRatio, reqVO.getFixRatio())
                .eqIfPresent(ForecastDailySalePlanProductShopDetailDO::getFixValue, reqVO.getFixValue())
                .eqIfPresent(ForecastDailySalePlanProductShopDetailDO::getProductShopConfirmPlan, reqVO.getProductShopConfirmPlan())
                .betweenIfPresent(ForecastDailySalePlanProductShopDetailDO::getCreateTime, reqVO.getCreateTime())
                .orderByAsc(ForecastDailySalePlanProductShopDetailDO::getShopCode)
                .orderByAsc(ForecastDailySalePlanProductShopDetailDO::getProductCode));
    }

}