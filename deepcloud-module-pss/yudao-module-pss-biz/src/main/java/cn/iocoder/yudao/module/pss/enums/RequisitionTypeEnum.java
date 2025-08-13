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
public enum RequisitionTypeEnum {

    LOSS_OUT_WAREHOUSE("1", "报损出库"),
    SAMPLE_TAKE("2", "样品领料"),
    QUALITY_INSPECTION("3", "质检领料"),
    CANTEEN_TAKE("4", "食堂领料"),
    LOW_COST_OUT_WAREHOUSE("5", "低耗出库");

    /**
     * 类型数组
     */
    public static final String[] ARRAYS = Arrays.stream(values()).map(RequisitionTypeEnum::getState).toArray(String[]::new);

    /**
     * 根据状态获取描述
     */
    public static String getByState(String state) {
        RequisitionTypeEnum outWarehouseTypeEnum = ArrayUtil.firstMatch(o -> o.getState().equals(state), values());
        return outWarehouseTypeEnum == null ? "" : outWarehouseTypeEnum.getDescription();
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
