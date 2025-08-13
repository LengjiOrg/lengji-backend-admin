package cn.iocoder.yudao.module.pss.service.inventory;

import cn.iocoder.yudao.module.pss.controller.admin.inventory.vo.InventoryReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.inventory.vo.InventoryRespVO;
import cn.iocoder.yudao.module.pss.controller.admin.inventory.vo.InventoryScaleReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.inventory.vo.InventoryScaleVO;

import java.math.BigDecimal;
import java.util.List;

/**
 * 物料库存 Service 接口
 *
 * @author Administrator
 */
public interface InventoryService {

    /**
     * 获得物料库存
     *
     * @param reqVO 查询
     * @return 物料库存
     */
    List<InventoryRespVO> getInventoryList(InventoryReqVO reqVO);

    /**
     * 获取物料实时库存
     *
     * @param inventoryScaleReqVO 请求参数
     * @return 实时库存数据
     */
    List<InventoryScaleVO> getMaterialInventory(InventoryScaleReqVO inventoryScaleReqVO);

    /**
     * 更新实时库存
     *
     * @param materialCode 物料编码
     * @param batchNum     物料批次号
     * @param warehouseNo  仓库编码
     * @param quantity     变更数量
     * @param piecesQty    变更件数
     */
    void updateInventory(String materialCode, String batchNum, String warehouseNo, BigDecimal quantity,
                         BigDecimal piecesQty);
}