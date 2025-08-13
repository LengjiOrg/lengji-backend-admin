package cn.iocoder.yudao.module.erp.dal.mysql.forecastDailyProductTotal;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.erp.controller.admin.forecastDailyProductTotal.vo.ForecastDailyProductTotalPageReqVO;
import cn.iocoder.yudao.module.erp.dal.dataobject.forecastDailyProductTotal.ForecastDailyProductTotalGroupDO;
import org.apache.ibatis.annotations.Mapper;

/**
 * ERP 预测模型-每日商品预测总量 Mapper
 *
 * @author zong peng
 */
@Mapper
public interface ForecastDailyProductTotalGroupMapper extends BaseMapperX<ForecastDailyProductTotalGroupDO> {

    default PageResult<ForecastDailyProductTotalGroupDO> selectPage(ForecastDailyProductTotalPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<ForecastDailyProductTotalGroupDO>()
                .betweenIfPresent(ForecastDailyProductTotalGroupDO::getForecastDate, reqVO.getForecastDate())
                .eqIfPresent(ForecastDailyProductTotalGroupDO::getItemCode, reqVO.getItemCode())
                .likeIfPresent(ForecastDailyProductTotalGroupDO::getItemName, reqVO.getItemName())
                .eqIfPresent(ForecastDailyProductTotalGroupDO::getForecastDailyItemTotal, reqVO.getForecastDailyItemTotal())
                .eqIfPresent(ForecastDailyProductTotalGroupDO::getFixRatio, reqVO.getFixRatio())
                .eqIfPresent(ForecastDailyProductTotalGroupDO::getFixValue, reqVO.getFixValue())
                .betweenIfPresent(ForecastDailyProductTotalGroupDO::getCreateTime, reqVO.getCreateTime())
                .orderByAsc(ForecastDailyProductTotalGroupDO::getForecastDate)
                .orderByAsc(ForecastDailyProductTotalGroupDO::getItemCode));
    }

}