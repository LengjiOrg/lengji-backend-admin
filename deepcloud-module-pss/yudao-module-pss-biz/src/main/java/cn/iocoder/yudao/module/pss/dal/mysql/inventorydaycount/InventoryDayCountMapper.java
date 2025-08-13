package cn.iocoder.yudao.module.pss.dal.mysql.inventorydaycount;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.pss.controller.admin.inventorydaycount.vo.InventoryDayCountPageReqVO;
import cn.iocoder.yudao.module.pss.dal.dataobject.inventorydaycount.InventoryDayCountDO;
import org.apache.ibatis.annotations.Mapper;

/**
 * 节点库存盘点明细 Mapper
 *
 * @author 超级管理员
 */
@Mapper
public interface InventoryDayCountMapper extends BaseMapperX<InventoryDayCountDO> {

    default PageResult<InventoryDayCountDO> selectPage(InventoryDayCountPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<InventoryDayCountDO>()
                .likeIfPresent(InventoryDayCountDO::getPlanNo, reqVO.getPlanNo())
                .geIfPresent(InventoryDayCountDO::getEndDate, reqVO.getEndDateStart())
                .leIfPresent(InventoryDayCountDO::getEndDate, reqVO.getEndDateEnd())
                .orderByDesc(InventoryDayCountDO::getId));
    }

}