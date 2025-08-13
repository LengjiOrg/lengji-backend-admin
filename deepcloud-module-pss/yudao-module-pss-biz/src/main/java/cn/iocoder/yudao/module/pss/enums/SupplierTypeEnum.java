package cn.iocoder.yudao.module.pss.enums;

import cn.hutool.core.util.ArrayUtil;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Arrays;

/**
 * 供应商类型枚举
 * @author Administrator
 */
@Getter
@AllArgsConstructor
public enum SupplierTypeEnum {

    LONG_TERM("1", "长期"),
    SHORT_TERM("2", "短期");

    /**
     * 类型数组
     */
    public static final String[] ARRAYS = Arrays.stream(values()).map(SupplierTypeEnum::getState).toArray(String[]::new);

    /**
     * 根据状态获取描述
     */
    public static String getByState(String state) {
        SupplierTypeEnum supplierTypeEnum = ArrayUtil.firstMatch(o -> o.getState().equals(state), values());
        return supplierTypeEnum == null ? "" : supplierTypeEnum.getDescription();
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
