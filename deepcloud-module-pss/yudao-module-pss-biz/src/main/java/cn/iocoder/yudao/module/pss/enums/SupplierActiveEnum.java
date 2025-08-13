package cn.iocoder.yudao.module.pss.enums;

import cn.hutool.core.util.ArrayUtil;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Arrays;

/**
 * 供应商启用状态枚举
 * @author Administrator
 */
@Getter
@AllArgsConstructor
public enum SupplierActiveEnum {

    ENABLED("1", "启用"),
    DISABLED("2", "停用");

    /**
     * 类型数组
     */
    public static final String[] ARRAYS = Arrays.stream(values()).map(SupplierActiveEnum::getState).toArray(String[]::new);

    /**
     * 根据状态获取描述
     */
    public static String getByState(String state) {
        SupplierActiveEnum supplierActiveEnum = ArrayUtil.firstMatch(o -> o.getState().equals(state), values());
        return supplierActiveEnum == null ? null : supplierActiveEnum.getDescription();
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
