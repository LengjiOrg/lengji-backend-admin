package cn.iocoder.yudao.module.pss.service.materialdayend;

import cn.hutool.core.collection.CollectionUtil;
import cn.iocoder.yudao.module.pss.dal.dataobject.inventorydaysnapshot.InventoryDaySnapshotDO;
import cn.iocoder.yudao.module.pss.dal.dataobject.materialdayend.MaterialDayEndDO;
import cn.iocoder.yudao.module.pss.dal.mysql.inventorydaysnapshot.InventoryDaySnapshotMapper;
import cn.iocoder.yudao.module.pss.dal.mysql.materialdayend.MaterialDayEndMapper;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import java.util.List;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.pss.constants.ErrorCodeConstants.INVENTORY_COUNT_GET_INFO_ERROR;

/**
 * @author cheng
 */
@Service
@Validated
@Slf4j
public class MaterialDayEndManagerImpl implements MaterialDayEndManager {

    @Resource
    private MaterialDayEndMapper materialDayEndMapper;

    @Resource
    private InventoryDaySnapshotMapper inventoryDaySnapshotMapper;


    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean insertMaterialDayEndAndSnapshot(List<MaterialDayEndDO> insertMaterialDayEndList, List<InventoryDaySnapshotDO> insertInventoryDaySnapshotList) {
        if (CollectionUtil.isEmpty(insertMaterialDayEndList)) {
            throw exception(INVENTORY_COUNT_GET_INFO_ERROR);
        }
        materialDayEndMapper.insert(insertMaterialDayEndList);
        log.info("本次盘点批量插入仓库日盘点记录共[{}]条,", insertMaterialDayEndList.size());
        if (CollectionUtil.isNotEmpty(insertInventoryDaySnapshotList)) {
            inventoryDaySnapshotMapper.insert(insertInventoryDaySnapshotList);
            log.info("本次盘点批量插入物料日盘库存量快照明细共[{}]条,", insertInventoryDaySnapshotList.size());
        }
        return true;
    }
}
