package cn.iocoder.yudao.module.pss.enums;

import cn.hutool.core.util.ArrayUtil;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Arrays;

/**
 * 配送计划类型
 */
@Getter
@AllArgsConstructor
public enum DeliveryPlanDetailTypeEnum {

    MORNING_MATCH(1, "晨配", 15, 4,"晨配车辆到月台时间"),
    EARLY_MATCH(2, "早配", 12, 6,"早配车辆到月台时间"),
    NOON_MATCH(3, "午配", 8, 6,"午配车辆到月台时间"),
    NINE_MATCH(4, "九点配", 0, 0,"");

    /**
     * 类型数组
     */
    public static final Integer[] ARRAYS = Arrays.stream(values()).map(DeliveryPlanDetailTypeEnum::getType).toArray(Integer[]::new);

    /**
     * 根据状态获取描述
     */
    public static String getByState(Integer type) {
        DeliveryPlanDetailTypeEnum freshTypeEnum = ArrayUtil.firstMatch(o -> o.getType().equals(type), values());
        return freshTypeEnum == null ? "" : freshTypeEnum.getDescription();
    }

    /**
     * 根据状态获取描述
     */
    public static DeliveryPlanDetailTypeEnum getEnum(Integer type) {
        return ArrayUtil.firstMatch(o -> o.getType().equals(type), values());
    }

    /**
     * 根据状态获取描述
     */
    public static Integer getByDesc(String description) {
        DeliveryPlanDetailTypeEnum freshTypeEnum = ArrayUtil.firstMatch(o -> o.getDescription().equals(description), values());
        return freshTypeEnum == null ? null : freshTypeEnum.getType();
    }

    /**
     * 获取所有状态码
     */
    public Integer[] getArray() {
        return ARRAYS;
    }

    private final Integer type;
    private final String description;
    private final Integer timeInterval;
    private final Integer interval;
    private final String exprtName;
}
