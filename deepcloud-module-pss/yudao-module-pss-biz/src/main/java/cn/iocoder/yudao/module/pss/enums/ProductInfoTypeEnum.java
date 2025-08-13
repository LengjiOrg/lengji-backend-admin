package cn.iocoder.yudao.module.pss.enums;

import cn.hutool.core.util.ArrayUtil;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Arrays;

/**
 * @author cheng
 */

@Getter
@AllArgsConstructor
public enum ProductInfoTypeEnum {

    MEAT("1", "荤菜"),
    VEGETABLE("2", "素菜"),
    SEASONING("3", "调料");

    private String code;
    private String name;

    public static final String[] ARRAYS = Arrays.stream(values()).map(ProductInfoTypeEnum::getCode).toArray(String[]::new);


    /**
     * 根据状态获取描述
     */
    public static String getByCode(String code) {
        ProductInfoTypeEnum freshTypeEnum = ArrayUtil.firstMatch(o -> o.getCode().equals(code), values());
        return freshTypeEnum == null ? "" : freshTypeEnum.getName();
    }
}
