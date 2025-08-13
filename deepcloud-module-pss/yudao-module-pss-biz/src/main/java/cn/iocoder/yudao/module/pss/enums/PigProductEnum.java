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
public enum PigProductEnum {

    NO(Boolean.FALSE, "否"),
    YES(Boolean.TRUE, "是");

    /**
     * 类型数组
     */
    public static final Boolean[] ARRAYS = Arrays.stream(values()).map(PigProductEnum::getState).toArray(Boolean[]::new);

    /**
     * 根据状态获取描述
     */
    public static String getByState(Boolean state) {
        PigProductEnum pigProductEnum = ArrayUtil.firstMatch(o -> o.getState().equals(state), values());
        return pigProductEnum == null ? "" : pigProductEnum.getDescription();
    }

    /**
     * 获取所有状态码
     */
    public Boolean[] getArray() {
        return ARRAYS;
    }

    private final Boolean state;
    private final String description;
}
