package cn.iocoder.yudao.module.pss.service.inventorydaysnapshot;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.date.LocalDateTimeUtil;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.module.pss.controller.admin.inventorydaysnapshot.vo.*;
import cn.iocoder.yudao.module.pss.dal.dataobject.inboundoutboundrecord.InboundOutboundRecordDO;
import cn.iocoder.yudao.module.pss.dal.dataobject.inboundoutboundrecord.InboundOutboundRecordMapper;
import cn.iocoder.yudao.module.pss.dal.dataobject.inventory.InventoryDO;
import cn.iocoder.yudao.module.pss.dal.dataobject.inventorydaycount.InventoryDayCountDO;
import cn.iocoder.yudao.module.pss.dal.dataobject.inventorydaysnapshot.InventoryDaySnapshotDO;
import cn.iocoder.yudao.module.pss.dal.dataobject.materialdayend.MaterialDayEndDO;
import cn.iocoder.yudao.module.pss.dal.mysql.inventory.InventoryMapper;
import cn.iocoder.yudao.module.pss.dal.mysql.inventorydaycount.InventoryDayCountMapper;
import cn.iocoder.yudao.module.pss.dal.mysql.inventorydaysnapshot.InventoryDaySnapshotMapper;
import cn.iocoder.yudao.module.pss.dal.mysql.materialdayend.MaterialDayEndMapper;
import cn.iocoder.yudao.module.pss.enums.InboundBusinessTypeEnum;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.framework.security.core.util.SecurityFrameworkUtils.getLoginUserId;
import static cn.iocoder.yudao.module.pss.constants.ErrorCodeConstants.MATERIAL_DAY_END_NOT_EXISTS;


/**
 * 物料日盘库存量快照明细 Service 实现类
 *
 * @author 超级管理员
 */
@Service
@Validated
public class InventoryDaySnapshotServiceImpl implements InventoryDaySnapshotService {

    @Resource
    private InventoryDaySnapshotMapper inventoryDaySnapshotMapper;
    @Resource
    private MaterialDayEndMapper materialDayEndMapper;
    @Resource
    private InventoryDayCountMapper inventoryDayCountMapper;
    @Resource
    private InboundOutboundRecordMapper inboundOutboundRecordMapper;
    @Resource
    private InventoryMapper inventoryMapper;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateInventoryDaySnapshot(InventoryDaySnapshotUpdateReqVO updateReqVO) {
        if (CollUtil.isNotEmpty(updateReqVO.getUpdateVOList())) {
            // 更新节点库存盘点明细
            LambdaUpdateWrapper<InventoryDayCountDO> updateWrapper = new LambdaUpdateWrapper<InventoryDayCountDO>()
                    .set(InventoryDayCountDO::getModifyFlag, true)
                    .eq(InventoryDayCountDO::getPlanNo, updateReqVO.getPlanNo());
            inventoryDayCountMapper.update(null, updateWrapper);

            // 更新节点库存快照明细
            inventoryDaySnapshotMapper.updateBatch(BeanUtils.toBean(updateReqVO.getUpdateVOList(), InventoryDaySnapshotDO.class));

            // 更新库存，生成出入库记录
            List<InventoryDO> inventoryDOList = inventoryMapper.selectList();
            List<InventoryDO> updatedInventoryList = new ArrayList<>();
            List<InboundOutboundRecordDO> recordList = new ArrayList<>();
            for (InventoryDaySnapshotUpdateVO updateVO : updateReqVO.getUpdateVOList()) {
                BigDecimal qtyDiff = updateVO.getActualQuantity().subtract(updateVO.getQuantity());
                BigDecimal piecesQtyDiff = updateVO.getActualPiecesQty().subtract(updateVO.getPiecesQty());
                for (InventoryDO inventoryDO : inventoryDOList) {
                    if (matchesInventory(updateVO, inventoryDO)) {
                        inventoryDO.setQuantity(inventoryDO.getQuantity().add(qtyDiff));
                        inventoryDO.setPiecesQty(inventoryDO.getPiecesQty().add(piecesQtyDiff));
                        updatedInventoryList.add(inventoryDO);
                        break;
                    }
                }
                if (qtyDiff.compareTo(BigDecimal.ZERO) != 0 || piecesQtyDiff.compareTo(BigDecimal.ZERO) != 0) {
                    InboundOutboundRecordDO recordDO = BeanUtils.toBean(updateVO, InboundOutboundRecordDO.class);
                    recordDO.setQuantity(qtyDiff);
                    recordDO.setPiecesQty(piecesQtyDiff);
                    recordDO.setBusinessType(InboundBusinessTypeEnum.DAY_END_COUNT.getState());
                    recordDO.setSourceNo(updateReqVO.getPlanNo());
                    recordDO.setDescription("节点盘点");
                    recordDO.setUserNo(Objects.requireNonNull(getLoginUserId()).toString());
                    recordDO.setOperationTime(LocalDateTime.now());
                    recordDO.setId(null);
                    recordList.add(recordDO);
                }
            }
            if (!updatedInventoryList.isEmpty()) {
                inventoryMapper.updateBatch(updatedInventoryList);
            }
            if (!recordList.isEmpty()) {
                inboundOutboundRecordMapper.insertBatch(recordList);
            }
        }
    }

    private boolean matchesInventory(InventoryDaySnapshotUpdateVO updateVO, InventoryDO inventoryDO) {
        return updateVO.getWarehouseNo().equals(inventoryDO.getWarehouseNo())
                && updateVO.getMaterialCode().equals(inventoryDO.getMaterialCode())
                && updateVO.getBatchNum().equals(inventoryDO.getBatchNum());
    }

    @Override
    public InventoryDaySnapshotRespVO getInventoryDaySnapshot(InventoryDaySnapshotReqVO reqVO) {
        // 查询当前仓库、时间下有多少日物料盘点
        List<MaterialDayEndDO> materialDayEndList = materialDayEndMapper.selectList(new LambdaQueryWrapper<MaterialDayEndDO>()
                .eq(MaterialDayEndDO::getEndDate, reqVO.getEndDate())
                .eq(MaterialDayEndDO::getWarehouseNo, reqVO.getWarehouseNo()));
        if (CollUtil.isEmpty(materialDayEndList)) {
            throw exception(MATERIAL_DAY_END_NOT_EXISTS);
        }
        // 取第一个日物料盘点信息
        MaterialDayEndDO materialDayEnd = materialDayEndList.get(0);
        InventoryDaySnapshotRespVO result = new InventoryDaySnapshotRespVO();
        result.setWarehouseNo(reqVO.getWarehouseNo());
        result.setScaleCode(materialDayEnd.getScaleCode());
        result.setOperationUser(materialDayEnd.getCreator());
        result.setWarehouseName(reqVO.getWarehouseName());
        result.setOperationTime(LocalDateTimeUtil.formatNormal(materialDayEnd.getOperationTime()));
        result.setEndDate(reqVO.getEndDate());
        // 无需做分页
        reqVO.setEndDate(reqVO.getEndDate());
        reqVO.setWarehouseNo(reqVO.getWarehouseNo());
        result.setInventoryDaySnapshotInfoList(BeanUtils.toBean(inventoryDaySnapshotMapper.selectByInfo(reqVO), InventoryDaySnapshotRespInfoVO.class));
        return result;
    }

    @Override
    public List<InventoryDaySnapshotRespInfoVO> getInventoryDaySnapshotInfoList(InventoryDaySnapshotReqVO reqVO) {
        return BeanUtils.toBean(inventoryDaySnapshotMapper.selectByInfo(reqVO), InventoryDaySnapshotRespInfoVO.class);
    }

}