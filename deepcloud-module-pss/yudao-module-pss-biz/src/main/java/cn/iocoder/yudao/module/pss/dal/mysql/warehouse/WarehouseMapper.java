package cn.iocoder.yudao.module.pss.dal.mysql.warehouse;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.pss.controller.admin.warehouse.vo.WarehousePageReqVO;
import cn.iocoder.yudao.module.pss.dal.dataobject.warehouse.WarehouseDO;
import org.apache.ibatis.annotations.Mapper;

/**
 * 基础仓库信息 Mapper
 *
 * @author 芋道源码
 */
@Mapper
public interface WarehouseMapper extends BaseMapperX<WarehouseDO> {

    default PageResult<WarehouseDO> selectPage(WarehousePageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<WarehouseDO>()
                .eqIfPresent(WarehouseDO::getId, reqVO.getId())
                .likeIfPresent(WarehouseDO::getWarehouseNo, reqVO.getWarehouseNo())
                .likeIfPresent(WarehouseDO::getName, reqVO.getName())
                .orderByDesc(WarehouseDO::getUpdateTime));
    }

}