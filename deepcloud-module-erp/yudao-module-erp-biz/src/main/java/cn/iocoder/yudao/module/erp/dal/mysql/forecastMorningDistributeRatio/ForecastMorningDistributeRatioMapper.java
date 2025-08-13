package cn.iocoder.yudao.module.erp.dal.mysql.forecastMorningDistributeRatio;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.erp.controller.admin.forecastMorningDistributeRatio.vo.ForecastMorningDistributeRatioPageReqVO;
import cn.iocoder.yudao.module.erp.dal.dataobject.forecastMorningDistributeRatio.ForecastMorningDistributeRatioDO;
import org.apache.ibatis.annotations.Mapper;

/**
 * ERP 预测模型-早配比例系数关系记录 Mapper
 *
 * @author zong peng
 */
@Mapper
public interface ForecastMorningDistributeRatioMapper extends BaseMapperX<ForecastMorningDistributeRatioDO> {

    default PageResult<ForecastMorningDistributeRatioDO> selectPage(ForecastMorningDistributeRatioPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<ForecastMorningDistributeRatioDO>()
                .eqIfPresent(ForecastMorningDistributeRatioDO::getSalesPercent, reqVO.getSalesPercent())
                .eqIfPresent(ForecastMorningDistributeRatioDO::getMorningDistributeRatio, reqVO.getMorningDistributeRatio())
                .betweenIfPresent(ForecastMorningDistributeRatioDO::getCreateTime, reqVO.getCreateTime())
                .orderByAsc(ForecastMorningDistributeRatioDO::getSalesPercent));
    }

}