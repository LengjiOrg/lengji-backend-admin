package cn.iocoder.yudao.module.pss.service.inventorydaysnapshot;

import cn.iocoder.yudao.module.pss.controller.admin.inventorydaysnapshot.vo.InventoryDaySnapshotReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.inventorydaysnapshot.vo.InventoryDaySnapshotRespInfoVO;
import cn.iocoder.yudao.module.pss.controller.admin.inventorydaysnapshot.vo.InventoryDaySnapshotRespVO;
import cn.iocoder.yudao.module.pss.controller.admin.inventorydaysnapshot.vo.InventoryDaySnapshotUpdateReqVO;

import java.util.List;

/**
 * 物料日盘库存量快照明细 Service 接口
 *
 * @author 超级管理员
 */
public interface InventoryDaySnapshotService {

    /**
     * 更新物料日盘库存量快照明细
     *
     * @param updateReqVO 更新信息
     */
    void updateInventoryDaySnapshot(InventoryDaySnapshotUpdateReqVO updateReqVO);

    /**
     * 获得物料日盘库存量快照明细
     *
     * @param reqVO 查询
     * @return 物料日盘库存量快照明细
     */
    InventoryDaySnapshotRespVO getInventoryDaySnapshot(InventoryDaySnapshotReqVO reqVO);

    /**
     *  物料日盘库存量快照明细
     * @param reqVO 查询
     * @return 列表
     */
    List<InventoryDaySnapshotRespInfoVO> getInventoryDaySnapshotInfoList(InventoryDaySnapshotReqVO reqVO);

}