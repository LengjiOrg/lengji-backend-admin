package cn.iocoder.yudao.module.pss.dal.mysql.inventorydaysnapshot;

import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.pss.controller.admin.inventorydaysnapshot.vo.InventoryDayCountDetailsRespVO;
import cn.iocoder.yudao.module.pss.controller.admin.inventorydaysnapshot.vo.InventoryDaySnapshotReqVO;
import cn.iocoder.yudao.module.pss.dal.dataobject.inventorydaysnapshot.InventoryDaySnapshotDO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 物料日盘库存量快照明细 Mapper
 *
 * @author 超级管理员
 */
@Mapper
public interface InventoryDaySnapshotMapper extends BaseMapperX<InventoryDaySnapshotDO> {

    /**
     * 按照条件查询日盘快照
     * @param reqVO 查询条件
     * @return 列表
     */
    List<InventoryDayCountDetailsRespVO> selectByInfo(@Param("query") InventoryDaySnapshotReqVO reqVO);

}