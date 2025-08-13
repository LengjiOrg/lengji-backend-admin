package cn.iocoder.yudao.module.pss.service.inventory;

import cn.hutool.core.collection.CollUtil;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.module.pss.controller.admin.inventory.vo.InventoryReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.inventory.vo.InventoryRespVO;
import cn.iocoder.yudao.module.pss.controller.admin.inventory.vo.InventoryScaleReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.inventory.vo.InventoryScaleVO;
import cn.iocoder.yudao.module.pss.dal.dataobject.inventory.InventoryDO;
import cn.iocoder.yudao.module.pss.dal.mysql.inventory.InventoryMapper;
import cn.iocoder.yudao.module.pss.dal.mysql.materialbatchinfo.MaterialBatchInfoMapper;
import cn.iocoder.yudao.module.pss.dal.mysql.purchasedelivery.PurchaseDeliveryMapper;
import cn.iocoder.yudao.module.pss.dal.mysql.warehouse.WarehouseMapper;
import cn.iocoder.yudao.module.pss.enums.PssStateEnum;
import cn.iocoder.yudao.module.pss.service.material.MaterialService;
import jakarta.annotation.Resource;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/**
 * 物料库存 Service 实现类
 *
 * @author 芋道源码
 */
@Service
@Validated
public class InventoryServiceImpl implements InventoryService {

    @Resource
    private InventoryMapper inventoryMapper;
    @Resource
    private PurchaseDeliveryMapper purchaseDeliveryMapper;
    @Resource
    private MaterialBatchInfoMapper materialBatchInfoMapper;
    @Resource
    private WarehouseMapper warehouseMapper;
    @Resource
    private MaterialService materialService;

    @Override
    public List<InventoryRespVO> getInventoryList(InventoryReqVO reqVO) {
        if (StringUtils.isNotEmpty(reqVO.getClassification())){
            List<String> classificationTree = materialService.getClassificationTree(reqVO.getClassification());
            reqVO.setClassificationList(classificationTree);
        }
        List<InventoryRespVO> inventoryList = inventoryMapper.getInventoryList(reqVO);
        if (CollUtil.isNotEmpty(inventoryList)){
            for (InventoryRespVO respVO : inventoryList) {
                respVO.setStoreStatusName(PssStateEnum.getByState(respVO.getStoreStatus()));
            }
        }
        return inventoryList;
    }

    @Override
    public List<InventoryScaleVO> getMaterialInventory(InventoryScaleReqVO inventoryScaleReqVO) {
        InventoryReqVO reqVO = BeanUtils.toBean(inventoryScaleReqVO, InventoryReqVO.class);
        List<InventoryRespVO> inventoryList = this.getInventoryList(reqVO);
        List<InventoryScaleVO> result = new ArrayList<>();
        if (CollUtil.isNotEmpty(inventoryList)){
            for (InventoryRespVO respVO : inventoryList) {
                InventoryScaleVO scaleVO = BeanUtils.toBean(respVO, InventoryScaleVO.class);
                scaleVO.setMaterialName(respVO.getAlias());
                scaleVO.setInventoryAge(respVO.getStockAge());
                result.add(scaleVO);
            }
        }
        return result;
    }

    @Override
    public void updateInventory(String materialCode, String batchNum, String warehouseNo, BigDecimal quantity,
                                BigDecimal piecesQty) {
        InventoryDO inventoryDO = inventoryMapper.selectOne(InventoryDO::getBatchNum, batchNum,
                InventoryDO::getWarehouseNo, warehouseNo, InventoryDO::getDeleted, false);
        if (inventoryDO == null) {
            inventoryDO = new InventoryDO();
            inventoryDO.setId(0);
            inventoryDO.setBatchNum(batchNum);
            inventoryDO.setWarehouseNo(warehouseNo);
            inventoryDO.setMaterialCode(materialCode);
            inventoryDO.setQuantity(BigDecimal.valueOf(0));
            inventoryDO.setPiecesQty(BigDecimal.valueOf(0));
        }
        inventoryDO.setQuantity(inventoryDO.getQuantity().add(quantity));
        inventoryDO.setPiecesQty(inventoryDO.getPiecesQty().add(piecesQty));
        if (inventoryDO.getId() > 0) {
            inventoryMapper.updateById(inventoryDO);
        } else {
            inventoryMapper.insert(inventoryDO);
        }
    }

}