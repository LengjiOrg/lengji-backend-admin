package cn.iocoder.yudao.module.pss.enums;

import cn.hutool.core.util.ArrayUtil;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Arrays;

/**
 * 配送类型枚举
 * @author Administrator
 */
@Getter
@AllArgsConstructor
public enum DeliveryTypeEnum {

    EARLY_MORNING(1, "晨配"),
    MORNING(2, "早配"),
    AFTERNOON(3, "午配"),
    NINE(4, "九点配");

    /**
     * 类型数组
     */
    public static final Integer[] ARRAYS = Arrays.stream(values()).map(DeliveryTypeEnum::getState).toArray(Integer[]::new);

    /**
     * 根据状态获取描述
     */
    public static String getByState(Integer state) {
        DeliveryTypeEnum deliveryTypeEnum = ArrayUtil.firstMatch(o -> o.getState().equals(state), values());
        return deliveryTypeEnum == null ? "" : deliveryTypeEnum.getDescription();
    }

    /**
     * 获取所有状态码
     */
    public Integer[] getArray() {
        return ARRAYS;
    }

    private final Integer state;
    private final String description;
}
