package cn.iocoder.yudao.module.erp.dal.mysql.forecastHoliday;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.erp.controller.admin.forecastSales.vo.forecastHoliday.vo.ForecastHolidayPageReqVO;
import cn.iocoder.yudao.module.erp.dal.dataobject.forecastHoliday.ForecastHolidayDO;
import org.apache.ibatis.annotations.Mapper;

/**
 * ERP 预测模型-节假日维护 Mapper
 *
 * @author zong peng
 */
@Mapper
public interface ForecastHolidayMapper extends BaseMapperX<ForecastHolidayDO> {

    default PageResult<ForecastHolidayDO> selectPage(ForecastHolidayPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<ForecastHolidayDO>()
                .eqIfPresent(ForecastHolidayDO::getHolidayYear, reqVO.getHolidayYear())
                .eqIfPresent(ForecastHolidayDO::getHolidayId, reqVO.getHolidayId())
                .betweenIfPresent(ForecastHolidayDO::getHolidayStartDate, reqVO.getHolidayStartDate())
                .betweenIfPresent(ForecastHolidayDO::getHolidayEndDate, reqVO.getHolidayEndDate())
                .eqIfPresent(ForecastHolidayDO::getHolidayPreDay, reqVO.getHolidayPreDay())
                .eqIfPresent(ForecastHolidayDO::getHolidayPostDay, reqVO.getHolidayPostDay())
                .betweenIfPresent(ForecastHolidayDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(ForecastHolidayDO::getHolidayStartDate));
    }

}