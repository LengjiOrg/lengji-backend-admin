package cn.iocoder.yudao.module.pss.dal.mysql.inventorycount;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.pss.controller.admin.inventorycount.vo.InventoryCountPageReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.inventorycountdetails.vo.InventoryCountDetailsScaleVO;
import cn.iocoder.yudao.module.pss.dal.dataobject.inventorycount.InventoryCountDO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 仓库盘点任务 Mapper
 *
 * @author 超级管理员
 */
@Mapper
public interface InventoryCountMapper extends BaseMapperX<InventoryCountDO> {

    default PageResult<InventoryCountDO> selectPage(InventoryCountPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<InventoryCountDO>()
                .eqIfPresent(InventoryCountDO::getTaskNo, reqVO.getTaskNo())
                .eqIfPresent(InventoryCountDO::getPlanNo, reqVO.getPlanNo())
                .eqIfPresent(InventoryCountDO::getWarehouseNo, reqVO.getWarehouseNo())
                .eqIfPresent(InventoryCountDO::getState, reqVO.getState())
                .orderByDesc(InventoryCountDO::getId));
    }

    List<InventoryCountDetailsScaleVO> queryCountingTask(@Param("warehouseNo") String warehouseNo);

    int validateCreateCountPlan(List<String> warehouseNoList);
}