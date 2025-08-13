package cn.iocoder.yudao.module.erp.dal.mysql.forecastDailySalePlanProductShopMorningDetail;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.erp.dal.dataobject.forecastDailySalePlanProductShopMorningDetail.ForecastDailySalePlanProductShopMorningDetailDO;
import org.apache.ibatis.annotations.Mapper;
import cn.iocoder.yudao.module.erp.controller.admin.forecastDailySalePlanProductShopMorningDetail.vo.*;

/**
 * ERP 预测模型-每日各商品各门店早配计划记录 Mapper
 *
 * @author zong peng
 */
@Mapper
public interface ForecastDailySalePlanProductShopMorningDetailMapper extends BaseMapperX<ForecastDailySalePlanProductShopMorningDetailDO> {

    default PageResult<ForecastDailySalePlanProductShopMorningDetailDO> selectPage(ForecastDailySalePlanProductShopMorningDetailPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<ForecastDailySalePlanProductShopMorningDetailDO>()
                .eqIfPresent(ForecastDailySalePlanProductShopMorningDetailDO::getPlanId, reqVO.getPlanId())
                .eqIfPresent(ForecastDailySalePlanProductShopMorningDetailDO::getProductCode, reqVO.getProductCode())
                .likeIfPresent(ForecastDailySalePlanProductShopMorningDetailDO::getProductName, reqVO.getProductName())
                .eqIfPresent(ForecastDailySalePlanProductShopMorningDetailDO::getShopCode, reqVO.getShopCode())
                .likeIfPresent(ForecastDailySalePlanProductShopMorningDetailDO::getShopName, reqVO.getShopName())
                .eqIfPresent(ForecastDailySalePlanProductShopMorningDetailDO::getDailyTotalPlan, reqVO.getDailyTotalPlan())
                .eqIfPresent(ForecastDailySalePlanProductShopMorningDetailDO::getMorningPlan, reqVO.getMorningPlan())
                .eqIfPresent(ForecastDailySalePlanProductShopMorningDetailDO::getFixRatio, reqVO.getFixRatio())
                .eqIfPresent(ForecastDailySalePlanProductShopMorningDetailDO::getFixValue, reqVO.getFixValue())
                .eqIfPresent(ForecastDailySalePlanProductShopMorningDetailDO::getMorningConfirmPlan, reqVO.getMorningConfirmPlan())
                .betweenIfPresent(ForecastDailySalePlanProductShopMorningDetailDO::getCreateTime, reqVO.getCreateTime())
                .orderByAsc(ForecastDailySalePlanProductShopMorningDetailDO::getShopCode)
                .orderByAsc(ForecastDailySalePlanProductShopMorningDetailDO::getProductCode));
    }

}