package cn.iocoder.yudao.module.pss.controller.admin.inboundoutboundrecord.vo;

import cn.iocoder.yudao.module.pss.dal.dataobject.purchasedelivery.PurchaseDeliveryDO;
import cn.iocoder.yudao.module.pss.dal.dataobject.warehousetransfer.WarehouseTransferDO;
import lombok.Data;

import java.util.Map;

/**
 * 出入库临时VO
 *
 * @author cheng
 */
@Data
public class InboundOutboundBO {
    /**
     * key 仓库code value 仓库名称
     */
    private Map<String, String> wareHouseNameMap;
    /**
     * key 物料code value 物料名称
     */
    private Map<String, String> materialNameMap;
    /**
     * key 到货单号 value 到货单DO
     */
    private Map<String, PurchaseDeliveryDO> purchaseDeliveryMap;
    /**
     * key 调拨单号 value 调拨单DO
     */
    private Map<String, WarehouseTransferDO> warehouseTransferMap;
}
