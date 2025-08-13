package cn.iocoder.yudao.module.pss.constants;

/**
 * PSS 操作日志枚举
 * 目的：统一管理，也减少 Service 里各种“复杂”字符串
 *
 * @author Administrator
 */
public interface LogRecordConstants {
    
    // ======================= PSS_ORDER 采购订单 =======================
    String PSS_ORDER_TYPE = "采购订单";
    String PSS_ORDER_CREATE_SUB_TYPE = "创建采购订单";
    String PSS_ORDER_CREATE_SUCCESS = "创建了采购订单【{{#order.orderNo}}】";
    String PSS_ORDER_SUBMIT_SUB_TYPE = "提交订单审批";
    String PSS_ORDER_SUBMIT_SUCCESS = "提交订单【{{#orderNo}}】审批成功";
    String PSS_ORDER_CHECK_SUB_TYPE = "审批订单";
    String PSS_ORDER_CHECK_SUCCESS = "审批订单【{{#order.id}}】成功";
    String PSS_ORDER_UPDATE_SUB_TYPE = "更新采购订单";
    String PSS_ORDER_UPDATE_SUCCESS = "更新了采购订单【{{#order.orderNo}}】";
    String PSS_ORDER_DELETE_SUB_TYPE = "删除采购订单";
    String PSS_ORDER_DELETE_SUCCESS = "删除了采购订单【{{#order.orderNo}}】";
    String PSS_ORDER_END_SUB_TYPE = "完结采购订单";
    String PSS_ORDER_END_SUCCESS = "完结了采购订单【{{#idList}}】";
    String PSS_ORDER_ARRIVED_SUB_TYPE = "采购订单到货";
    String PSS_ORDER_ARRIVED_SUCCESS = "采购订单【{{#purchaseDeliveryDO.purchaseOrderNo}}】到货了";

    // ======================= PSS_DELIVERY 到货单 =======================
    String PSS_DELIVERY_TYPE = "到货单";
    String PSS_DELIVERY_RETURN_SUB_TYPE = "到货单退货";
    String PSS_DELIVERY_RETURN_SUCCESS = "到货单【{{#purchaseReturnDO.deliveryNo}}】退货了";
    String PSS_DELIVERY_DEAL_SUB_TYPE = "到货单处理";
    String PSS_DELIVERY_DEAL_SUCCESS = "到货单【{{#deliveryDO.deliveryNo}}】处理了";
    String PSS_DELIVERY_DELETE_SUB_TYPE = "到货单删除";
    String PSS_DELIVERY_DELETE_SUCCESS = "到货单【{{#deliveryNo}}】删除了";
}
