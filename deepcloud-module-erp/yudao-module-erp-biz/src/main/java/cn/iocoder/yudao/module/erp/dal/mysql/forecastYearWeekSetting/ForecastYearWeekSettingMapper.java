package cn.iocoder.yudao.module.erp.dal.mysql.forecastYearWeekSetting;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.erp.dal.dataobject.forecastYearWeekSetting.ForecastYearWeekSettingDO;
import org.apache.ibatis.annotations.Mapper;
import cn.iocoder.yudao.module.erp.controller.admin.forecastYearWeekSetting.vo.*;

/**
 * ERP 预测模型-年周起始日期记录 Mapper
 *
 * @author zong peng
 */
@Mapper
public interface ForecastYearWeekSettingMapper extends BaseMapperX<ForecastYearWeekSettingDO> {

    default PageResult<ForecastYearWeekSettingDO> selectPage(ForecastYearWeekSettingPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<ForecastYearWeekSettingDO>()
                .eqIfPresent(ForecastYearWeekSettingDO::getYear, reqVO.getYear())
                .betweenIfPresent(ForecastYearWeekSettingDO::getBeginDate, reqVO.getBeginDate())
                .betweenIfPresent(ForecastYearWeekSettingDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(ForecastYearWeekSettingDO::getBeginDate));
    }

}