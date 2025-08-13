package cn.iocoder.yudao.module.pss.service.materialdayend;

import cn.iocoder.yudao.module.pss.dal.dataobject.inventorydaysnapshot.InventoryDaySnapshotDO;
import cn.iocoder.yudao.module.pss.dal.dataobject.materialdayend.MaterialDayEndDO;

import java.util.List;

/**
 * @author cheng
 */
public interface MaterialDayEndManager {

    /**
     *  批量插入日盘点和快照表
     * @param insertMaterialDayEndList
     * @param insertInventoryDaySnapshotList
     * @return
     */
    boolean insertMaterialDayEndAndSnapshot(List<MaterialDayEndDO> insertMaterialDayEndList, List<InventoryDaySnapshotDO> insertInventoryDaySnapshotList);
}
