package cn.iocoder.yudao.module.erp.dal.mysql.forecastDailyTotal;


import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.erp.controller.admin.forecastDailyTotal.vo.ForecastDailyTotalPageReqVO;
import cn.iocoder.yudao.module.erp.dal.dataobject.forecastDailyTotal.ForecastDailyTotalDO;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Mapper;

/**
 * ERP 预测模型-每日全天预测总量 Mapper
 *
 * @author zong peng
 */
@Mapper
public interface ForecastDailyTotalMapper extends BaseMapperX<ForecastDailyTotalDO> {

    default PageResult<ForecastDailyTotalDO> selectPage(ForecastDailyTotalPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<ForecastDailyTotalDO>()
                .betweenIfPresent(ForecastDailyTotalDO::getForecastDate, reqVO.getForecastDate())
                .eqIfPresent(ForecastDailyTotalDO::getForecastWeekTotal, reqVO.getForecastWeekTotal())
                .eqIfPresent(ForecastDailyTotalDO::getForecastDailyTotal, reqVO.getForecastDailyTotal())
                .eqIfPresent(ForecastDailyTotalDO::getFixRatio, reqVO.getFixRatio())
                .eqIfPresent(ForecastDailyTotalDO::getFixValue, reqVO.getFixValue())
                .betweenIfPresent(ForecastDailyTotalDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(ForecastDailyTotalDO::getId));
    }

    @Delete("DELETE FROM erp_forecast_daily_total where id > 0")
    Integer deleteAll();

}