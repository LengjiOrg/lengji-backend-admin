package cn.iocoder.yudao.module.pss.enums;

import cn.hutool.core.util.ArrayUtil;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Arrays;

/**
 * 入库配置枚举
 * @author Administrator
 */
@Getter
@AllArgsConstructor
public enum InboundConfigEnum {

    INBOUND_AFTER_APPROVE("1", "物料证件录入审核通过后才可称重入库"),
    INBOUND_BEFORE_APPROVE("2", "物料可先称重入库后再录入物料批次证件");

    /**
     * 类型数组
     */
    public static final String[] ARRAYS = Arrays.stream(values()).map(InboundConfigEnum::getState).toArray(String[]::new);

    /**
     * 根据状态获取描述
     */
    public static String getByState(String state) {
        InboundConfigEnum inboundConfigEnum = ArrayUtil.firstMatch(o -> o.getState().equals(state), values());
        return inboundConfigEnum == null ? "" : inboundConfigEnum.getDescription();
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
