package cn.iocoder.yudao.module.pss.enums;

import cn.hutool.core.util.ArrayUtil;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Arrays;

/**
 * 出入业务类别
 *
 * @author temol@sina.com
 */
@Getter
@AllArgsConstructor
public enum InboundBusinessTypeEnum {

    PURCHASE_DELIVERY("purchase_delivery", "采购入库"),
    PURCHASE_RETURN("purchase_return", "采购退货"),
    TRANSFER("transfer", "调拨"),
    PRODUCTION_REQUISITION("production_requisition", "生产领用"),
    PRODUCTION_RETURN("production_return", "生产退库"),
    PRODUCTION_INBOUND("production_inbound", "生产入库"),
    REQUISITION("requisition", "出库申请领用"),
    INVENTORY_COUNT("inventory_count", "仓库盘点"),
    DAY_END_COUNT("day_end_count", "节点库存盘点"),
    SHOP_REQUISITION("shop_requisition", "门店领用");

    /**
     * 状态数组
     */
    public static final String[] ARRAYS = Arrays.stream(values()).map(InboundBusinessTypeEnum::getState).toArray(String[]::new);

    /**
     * 根据状态获取描述
     */
    public static String getByState(String state) {
        InboundBusinessTypeEnum inboundBusinessTypeEnum = ArrayUtil.firstMatch(o -> o.getState().equals(state), values());
        return inboundBusinessTypeEnum == null ? null : inboundBusinessTypeEnum.getDescription();
    }

    /**
     * 根据描述获取状态
     */
    public static String getByDescription(String description) {
        InboundBusinessTypeEnum inboundBusinessTypeEnum = ArrayUtil.firstMatch(o -> o.getDescription().equals(description), values());
        return inboundBusinessTypeEnum == null ? null : inboundBusinessTypeEnum.getState();
    }

    /**
     * 获取所有状态码
     */
    public String[] getArray() {
        return ARRAYS;
    }

    private final String state;
    private final String description;
}
