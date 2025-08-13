package cn.iocoder.yudao.module.erp.dal.mysql.forecastDailyProductTotal;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.erp.controller.admin.forecastDailyProductTotal.vo.ForecastDailyProductTotalPageReqVO;
import cn.iocoder.yudao.module.erp.dal.dataobject.forecastDailyProductTotal.ForecastDailyProductTotalDO;
import org.apache.ibatis.annotations.Mapper;

/**
 * ERP 预测模型-每日商品预测总量 Mapper
 *
 * @author zong peng
 */
@Mapper
public interface ForecastDailyProductTotalMapper extends BaseMapperX<ForecastDailyProductTotalDO> {

    default PageResult<ForecastDailyProductTotalDO> selectPage(ForecastDailyProductTotalPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<ForecastDailyProductTotalDO>()
                .betweenIfPresent(ForecastDailyProductTotalDO::getForecastDate, reqVO.getForecastDate())
                .eqIfPresent(ForecastDailyProductTotalDO::getItemCode, reqVO.getItemCode())
                .likeIfPresent(ForecastDailyProductTotalDO::getItemName, reqVO.getItemName())
                .eqIfPresent(ForecastDailyProductTotalDO::getForecastDailyItemTotal, reqVO.getForecastDailyItemTotal())
                .eqIfPresent(ForecastDailyProductTotalDO::getFixRatio, reqVO.getFixRatio())
                .eqIfPresent(ForecastDailyProductTotalDO::getFixValue, reqVO.getFixValue())
                .betweenIfPresent(ForecastDailyProductTotalDO::getCreateTime, reqVO.getCreateTime())
                .orderByAsc(ForecastDailyProductTotalDO::getForecastDate)
                .orderByAsc(ForecastDailyProductTotalDO::getItemCode));
    }

}