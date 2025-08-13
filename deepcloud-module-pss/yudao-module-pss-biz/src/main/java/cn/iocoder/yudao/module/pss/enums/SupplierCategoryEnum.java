package cn.iocoder.yudao.module.pss.enums;

import cn.hutool.core.util.ArrayUtil;
import lombok.AllArgsConstructor;
import lombok.Getter;
import org.apache.commons.lang3.StringUtils;

import java.util.Arrays;

/**
 * 订单类型
 *
 * @author Administrator
 */
@Getter
@AllArgsConstructor
public enum SupplierCategoryEnum {

    PRIMARY_PURCHASE("1", "主料供应商"),
    AUXILIARY_PURCHASE ("2", "辅料供应商"),
    LOW_COST_PURCHASE("3", "低耗供应商"),
    PACKAGE_PURCHASE("4", "包装物供应商"),
    FUEL_PURCHASE("5", "燃料供应商"),
    TURNOVER_SUPPLIER("6", "周转材料供应商"),
    COST_SUPPLIER("7", "费用供应商"),
    EQUIPMENT_SUPPLIER("8", "设备供应商"),
    ENGINEER_SUPPLIER("9", "工程供应商"),
    INTERNAL_USE("10", "内部使用"),
    NEW_STORE("11", "新店开办"),
    ;

    public static final String[] ARRAYS = Arrays.stream(values()).map(SupplierCategoryEnum::getState).toArray(String[]::new);

    /**
     * 类型
     */
    private final String state;
    /**
     * 描述
     */
    private final String description;

    public static String getByState(String state) {
        SupplierCategoryEnum supplierCategoryEnum = ArrayUtil.firstMatch(o -> o.getState().equals(state), values());
        return supplierCategoryEnum == null ? null : supplierCategoryEnum.getDescription();
    }

    public static String getDescriptions(String state) {
        if (StringUtils.isNotEmpty(state)){
            String[] split = state.split(",");
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < split.length; i++) {
                String description = getByState(split[i]);
                if (StringUtils.isNotEmpty(description)){
                    sb.append(description);
                    if (i != split.length - 1) {
                        sb.append(",");
                    }
                }
            }
            return sb.toString();
        }
        return null;
    }

    public String[] array() {
        return ARRAYS;
    }

}
