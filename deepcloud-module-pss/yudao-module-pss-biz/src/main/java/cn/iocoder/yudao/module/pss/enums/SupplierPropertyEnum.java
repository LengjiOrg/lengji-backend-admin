package cn.iocoder.yudao.module.pss.enums;

import cn.hutool.core.util.ArrayUtil;
import lombok.AllArgsConstructor;
import lombok.Getter;
import org.apache.commons.lang3.StringUtils;

import java.util.Arrays;

/**
 * 订单类型
 *
 * @author Administrator
 */
@Getter
@AllArgsConstructor
public enum SupplierPropertyEnum {

    TRADER("1", "贸易商"),
    MANUFACTURER("2", "生产商");
    ;

    public static final String[] ARRAYS = Arrays.stream(values()).map(SupplierPropertyEnum::getState).toArray(String[]::new);

    /**
     * 类型
     */
    private final String state;
    /**
     * 描述
     */
    private final String description;

    public static String getByState(String state) {
        SupplierPropertyEnum supplierPropertyEnum = ArrayUtil.firstMatch(o -> o.getState().equals(state), values());
        return supplierPropertyEnum == null ? "" : supplierPropertyEnum.getDescription();
    }

    public static String getDescriptions(String state) {
        if (StringUtils.isNotEmpty(state)){
            String[] split = state.split(",");
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < split.length; i++) {
                String description = getByState(split[i]);
                if (StringUtils.isNotEmpty(description)){
                    sb.append(description);
                    if (i != split.length - 1) {
                        sb.append(",");
                    }
                }
            }
            return sb.toString();
        }
        return null;
    }

    public String[] array() {
        return ARRAYS;
    }

}
