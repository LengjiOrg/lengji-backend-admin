package cn.iocoder.yudao.module.pss.enums;

import cn.hutool.core.util.ArrayUtil;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Arrays;

/**
 * 单据状态
 *
 * @author Administrator
 */
@Getter
@AllArgsConstructor
public enum PssStateEnum {
    /**
     * 单据状态
     */
    IN_PURCHASE("1", "请购中"),
    REJECT_PURCHASE("2", "请购驳回"),
    UPON_ARRIVAL("3", "待到货"),
    IN_WAREHOUSE("4", "入库中"),
    CLOSED("5", "已完结"),
    UNCLOSED("6", "未完结"),
    READY_STORE("7", "可入库"),
    CONFIRM("8", "待确认"),
    ENTERING("9", "待录入"),
    ENTERED("10", "已录入"),
    MODIFY("11", "待调整"),
    TO_BE_TRANSFER("12", "待调拨"),
    IN_TRANSFER("13", "调拨中"),
    TO_BE_DISTRIBUTE("14", "待下发"),
    TO_BE_OUT_WAREHOUSE("15", "待出库"),
    OUT_WAREHOUSE("16", "出库中"),
    TO_BE_START("17", "待启动"),
    INVENTORY_CHECK("18", "盘点中"),
    INVENTORY_CHECKED("19", "已盘点"),
    CANCELED("20", "已取消"),
    WAIT_INVENTORY_CHECK("21", "待盘点"),
    UNSUBMITTED("22", "未提交"),
    SUBMITTED("23", "已提交"),
    ;

    public static final String[] ARRAYS = Arrays.stream(values()).map(PssStateEnum::getState).toArray(String[]::new);

    /**
     * 类型
     */
    private final String state;
    /**
     * 描述
     */
    private final String description;

    public static String getByState(String state) {
        PssStateEnum pssStateEnum = ArrayUtil.firstMatch(o -> o.getState().equals(state), values());
        return pssStateEnum == null ? null : pssStateEnum.getDescription();
    }

    public String[] array() {
        return ARRAYS;
    }

}
