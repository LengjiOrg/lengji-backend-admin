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
public enum QueryTypeEnum {

    IN_BOUND("1", "入库"),
    OUT_BOUND("2", "出库");

    /**
     * 类型数组
     */
    public static final String[] ARRAYS = Arrays.stream(values()).map(QueryTypeEnum::getState).toArray(String[]::new);

    /**
     * 根据状态获取描述
     */
    public static String getByState(String state) {
        QueryTypeEnum freshTypeEnum = ArrayUtil.firstMatch(o -> o.getState().equals(state), values());
        return freshTypeEnum == null ? "" : freshTypeEnum.getDescription();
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
