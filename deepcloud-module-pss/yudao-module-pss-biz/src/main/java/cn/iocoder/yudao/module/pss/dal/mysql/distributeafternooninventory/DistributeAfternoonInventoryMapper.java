package cn.iocoder.yudao.module.pss.dal.mysql.distributeafternooninventory;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.pss.controller.admin.distributeafternooninventory.vo.DistributeAfternoonInventoryPageReqVO;
import cn.iocoder.yudao.module.pss.dal.dataobject.distributeafternooninventory.DistributeAfternoonInventoryDO;
import org.apache.ibatis.annotations.Mapper;

/**
 * 午配库存 Mapper
 *
 * @author 超级管理员
 */
@Mapper
public interface DistributeAfternoonInventoryMapper extends BaseMapperX<DistributeAfternoonInventoryDO> {

    default PageResult<DistributeAfternoonInventoryDO> selectPage(DistributeAfternoonInventoryPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<DistributeAfternoonInventoryDO>()
                .eqIfPresent(DistributeAfternoonInventoryDO::getId, reqVO.getId())
                .eqIfPresent(DistributeAfternoonInventoryDO::getInventoryNo, reqVO.getInventoryNo())
                .geIfPresent(DistributeAfternoonInventoryDO::getInventoryDate, reqVO.getInventoryDateStart())
                .leIfPresent(DistributeAfternoonInventoryDO::getInventoryDate, reqVO.getInventoryDateEnd())
                .orderByDesc(DistributeAfternoonInventoryDO::getId));
    }

}