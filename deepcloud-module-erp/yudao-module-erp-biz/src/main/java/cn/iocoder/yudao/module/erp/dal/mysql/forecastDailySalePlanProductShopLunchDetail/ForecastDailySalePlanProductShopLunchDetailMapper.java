package cn.iocoder.yudao.module.erp.dal.mysql.forecastDailySalePlanProductShopLunchDetail;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.erp.dal.dataobject.forecastDailySalePlanProductShopLunchDetail.ForecastDailySalePlanProductShopLunchDetailDO;
import org.apache.ibatis.annotations.Mapper;
import cn.iocoder.yudao.module.erp.controller.admin.forecastDailySalePlanProductShopLunchDetail.vo.*;

/**
 * ERP 预测模型-每日各商品各门店午配计划记录 Mapper
 *
 * @author zong peng
 */
@Mapper
public interface ForecastDailySalePlanProductShopLunchDetailMapper extends BaseMapperX<ForecastDailySalePlanProductShopLunchDetailDO> {

    default PageResult<ForecastDailySalePlanProductShopLunchDetailDO> selectPage(ForecastDailySalePlanProductShopLunchDetailPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<ForecastDailySalePlanProductShopLunchDetailDO>()
                .eqIfPresent(ForecastDailySalePlanProductShopLunchDetailDO::getPlanId, reqVO.getPlanId())
                .eqIfPresent(ForecastDailySalePlanProductShopLunchDetailDO::getProductCode, reqVO.getProductCode())
                .likeIfPresent(ForecastDailySalePlanProductShopLunchDetailDO::getProductName, reqVO.getProductName())
                .eqIfPresent(ForecastDailySalePlanProductShopLunchDetailDO::getShopCode, reqVO.getShopCode())
                .likeIfPresent(ForecastDailySalePlanProductShopLunchDetailDO::getShopName, reqVO.getShopName())
                .eqIfPresent(ForecastDailySalePlanProductShopLunchDetailDO::getLunchPlan, reqVO.getLunchPlan())
                .eqIfPresent(ForecastDailySalePlanProductShopLunchDetailDO::getFixRatio, reqVO.getFixRatio())
                .eqIfPresent(ForecastDailySalePlanProductShopLunchDetailDO::getFixValue, reqVO.getFixValue())
                .eqIfPresent(ForecastDailySalePlanProductShopLunchDetailDO::getLunchConfirmPlan, reqVO.getLunchConfirmPlan())
                .betweenIfPresent(ForecastDailySalePlanProductShopLunchDetailDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(ForecastDailySalePlanProductShopLunchDetailDO::getId));
    }

}