package cn.iocoder.yudao.module.pss.enums;

import cn.hutool.core.util.ArrayUtil;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Arrays;

/**
 * 结算方式枚举
 * @author Administrator
 */
@Getter
@AllArgsConstructor
public enum PurchaseSettlementTypeEnum {

    BY_ORDER("1", "按订单结算"),
    BY_STORAGE("2", "按入库数据结算");

    /**
     * 类型数组
     */
    public static final String[] ARRAYS = Arrays.stream(values()).map(PurchaseSettlementTypeEnum::getState).toArray(String[]::new);

    /**
     * 根据状态获取描述
     */
    public static String getByState(String state) {
        PurchaseSettlementTypeEnum purchaseSettlementTypeEnum = ArrayUtil.firstMatch(o -> o.getState().equals(state), values());
        return purchaseSettlementTypeEnum == null ? null : purchaseSettlementTypeEnum.getDescription();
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
