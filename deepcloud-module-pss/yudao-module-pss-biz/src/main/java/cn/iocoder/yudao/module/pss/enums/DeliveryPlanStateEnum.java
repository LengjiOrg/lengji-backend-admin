package cn.iocoder.yudao.module.pss.enums;

import cn.hutool.core.util.ArrayUtil;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Arrays;

/**
 * @author Administrator
 */

@Getter
@AllArgsConstructor
public enum DeliveryPlanStateEnum {

    MORNING_MATCH(1, "已生效"),
    NINE_MATCH(2, "未生效");

    /**
     * 类型数组
     */
    public static final Integer[] ARRAYS = Arrays.stream(values()).map(DeliveryPlanStateEnum::getType).toArray(Integer[]::new);

    /**
     * 根据状态获取描述
     */
    public static String getByState(Integer type) {
        DeliveryPlanStateEnum freshTypeEnum = ArrayUtil.firstMatch(o -> o.getType().equals(type), values());
        return freshTypeEnum == null ? "" : freshTypeEnum.getDescription();
    }

    /**
     * 获取所有状态码
     */
    public Integer[] getArray() {
        return ARRAYS;
    }

    private final Integer type;
    private final String description;


}
