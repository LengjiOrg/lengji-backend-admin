package cn.iocoder.yudao.module.pss.enums;

import cn.hutool.core.util.ArrayUtil;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Arrays;

/**
 * 订单类型
 *
 * @author Administrator
 */
@Getter
@AllArgsConstructor
public enum PurchaseOrderTypeEnum {

    PRIMARY_PURCHASE("1", "主料采购"),
    AUXILIARY_PURCHASE ("2", "辅料采购"),
    LOW_COST_PURCHASE("3", "低耗采购"),
    PACKAGE_PURCHASE("4", "包装物采购"),
    FUEL_PURCHASE("5", "燃料采购"),
    ;

    public static final String[] ARRAYS = Arrays.stream(values()).map(PurchaseOrderTypeEnum::getState).toArray(String[]::new);

    /**
     * 类型
     */
    private final String state;
    /**
     * 描述
     */
    private final String description;

    public static String getByState(String state) {
        PurchaseOrderTypeEnum purchaseOrderTypeEnum = ArrayUtil.firstMatch(o -> o.getState().equals(state), values());
        return purchaseOrderTypeEnum == null ? null : purchaseOrderTypeEnum.getDescription();
    }

    public String[] array() {
        return ARRAYS;
    }

}
