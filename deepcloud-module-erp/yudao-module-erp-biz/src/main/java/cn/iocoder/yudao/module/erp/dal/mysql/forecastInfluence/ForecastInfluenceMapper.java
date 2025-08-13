package cn.iocoder.yudao.module.erp.dal.mysql.forecastInfluence;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.erp.dal.dataobject.forecastInfluence.ForecastInfluenceDO;
import org.apache.ibatis.annotations.Mapper;
import cn.iocoder.yudao.module.erp.controller.admin.forecastInfluence.vo.*;

/**
 * ERP 预测模型-环境影响量 Mapper
 *
 * @author zong peng
 */
@Mapper
public interface ForecastInfluenceMapper extends BaseMapperX<ForecastInfluenceDO> {

    default PageResult<ForecastInfluenceDO> selectPage(ForecastInfluencePageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<ForecastInfluenceDO>()
                .betweenIfPresent(ForecastInfluenceDO::getInfluenceDate, reqVO.getInfluenceDate())
                .eqIfPresent(ForecastInfluenceDO::getTemp, reqVO.getTemp())
                .eqIfPresent(ForecastInfluenceDO::getRain, reqVO.getRain())
                .eqIfPresent(ForecastInfluenceDO::getInfluenceRate, reqVO.getInfluenceRate())
                .betweenIfPresent(ForecastInfluenceDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(ForecastInfluenceDO::getInfluenceDate));
    }

}