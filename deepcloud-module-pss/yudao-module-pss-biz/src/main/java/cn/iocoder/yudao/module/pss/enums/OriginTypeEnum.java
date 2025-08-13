package cn.iocoder.yudao.module.pss.enums;

import cn.hutool.core.util.ArrayUtil;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Arrays;

/**
 * 是否猪产品类枚举
 * @author Administrator
 */
@Getter
@AllArgsConstructor
public enum OriginTypeEnum {

    PRIMARY_AGRICULTURAL_PRODUCTS("1", "初级农产品"),
    PROCESSED_AGRICULTURAL_PRODUCTS("2", "加工农产品"),
    OTHER_FRESH("3", "其他鲜品"),
    IMPORTED("4", "进口"),
    DOMESTIC("5", "国产"),
    OTHER_FROZEN("6", "其他冻品"),
    MARINATED("7", "卤料"),
    SEASONING("8", "调味料"),
    FRESH("9", "鲜品"),
    OTHER_ACCESSORY("10", "其他辅料");

    /**
     * 类型数组
     */
    public static final String[] ARRAYS = Arrays.stream(values()).map(OriginTypeEnum::getState).toArray(String[]::new);

    /**
     * 根据状态获取描述
     */
    public static String getByState(String state) {
        OriginTypeEnum originTypeEnum = ArrayUtil.firstMatch(o -> o.getState().equals(state), values());
        return originTypeEnum == null ? "" : originTypeEnum.getDescription();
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
