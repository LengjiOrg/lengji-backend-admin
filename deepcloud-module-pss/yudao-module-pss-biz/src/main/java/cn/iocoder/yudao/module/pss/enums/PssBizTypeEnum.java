package cn.iocoder.yudao.module.pss.enums;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjUtil;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

import java.util.Arrays;

/**
 * PSS 业务类型枚举
 *
 * @author HUIHUI
 */
@RequiredArgsConstructor
@Getter
public enum PssBizTypeEnum {

    ORDER_ADD("order_add", "采购订单"),
    DELIVERY_ADD("delivery_add", "到货单"),
    DELIVERY_PROOF("delivery_proof", "原材料证件信息录入"),
    COUNT_PLAN_CHECK("count_plan_check", "物料盘点"),
    ;

    public static final String[] ARRAYS = Arrays.stream(values()).map(PssBizTypeEnum::getType).toArray(String[]::new);

    /**
     * 类型
     */
    private final String type;
    /**
     * 名称
     */
    private final String name;

    public static String getNameByType(Integer type) {
        PssBizTypeEnum typeEnum = CollUtil.findOne(CollUtil.newArrayList(PssBizTypeEnum.values()),
                item -> ObjUtil.equal(item.type, type));
        return typeEnum == null ? null : typeEnum.getName();
    }

    public String[] array() {
        return ARRAYS;
    }

}
