package cn.iocoder.yudao.module.pss.dal.mysql.logisticsvehicle;

import java.util.*;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.pss.dal.dataobject.logisticsvehicle.LogisticsVehicleDO;
import org.apache.ibatis.annotations.Mapper;
import cn.iocoder.yudao.module.pss.controller.admin.logisticsvehicle.vo.*;

/**
 * 物流车信息 Mapper
 *
 * @author 超级管理员
 */
@Mapper
public interface LogisticsVehicleMapper extends BaseMapperX<LogisticsVehicleDO> {

    default PageResult<LogisticsVehicleDO> selectPage(LogisticsVehiclePageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<LogisticsVehicleDO>()
                .likeIfPresent(LogisticsVehicleDO::getPlateNumber, reqVO.getPlateNumber())
                .likeIfPresent(LogisticsVehicleDO::getDriver, reqVO.getDriver())
                .likeIfPresent(LogisticsVehicleDO::getPhone, reqVO.getPhone())
                .orderByDesc(LogisticsVehicleDO::getId));
    }

}