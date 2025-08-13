package cn.iocoder.yudao.module.erp.dal.mysql.forecastDailySalePlanProductDetail;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.erp.controller.admin.forecastDailySalePlanProductDetail.vo.ForecastDailySalePlanProductDetailPageReqVO;
import cn.iocoder.yudao.module.erp.dal.dataobject.forecastDailySalePlanProductDetail.ForecastDailySalePlanProductDetailDO;
import org.apache.ibatis.annotations.Mapper;

/**
 * ERP 预测模型-每日各商品销售总量计划记录 Mapper
 *
 * @author zong peng
 */
@Mapper
public interface ForecastDailySalePlanProductDetailMapper extends BaseMapperX<ForecastDailySalePlanProductDetailDO> {

    default PageResult<ForecastDailySalePlanProductDetailDO> selectPage(ForecastDailySalePlanProductDetailPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<ForecastDailySalePlanProductDetailDO>()
                .eqIfPresent(ForecastDailySalePlanProductDetailDO::getPlanId, reqVO.getPlanId())
                .eqIfPresent(ForecastDailySalePlanProductDetailDO::getProductCode, reqVO.getProductCode())
                .likeIfPresent(ForecastDailySalePlanProductDetailDO::getProductName, reqVO.getProductName())
                .eqIfPresent(ForecastDailySalePlanProductDetailDO::getProductForecastPlan, reqVO.getProductForecastPlan())
                .eqIfPresent(ForecastDailySalePlanProductDetailDO::getFixRatio, reqVO.getFixRatio())
                .eqIfPresent(ForecastDailySalePlanProductDetailDO::getFixValue, reqVO.getFixValue())
                .eqIfPresent(ForecastDailySalePlanProductDetailDO::getProductConfirmPlan, reqVO.getProductConfirmPlan())
                .betweenIfPresent(ForecastDailySalePlanProductDetailDO::getCreateTime, reqVO.getCreateTime())
                .orderByAsc(ForecastDailySalePlanProductDetailDO::getProductCode));
    }
}