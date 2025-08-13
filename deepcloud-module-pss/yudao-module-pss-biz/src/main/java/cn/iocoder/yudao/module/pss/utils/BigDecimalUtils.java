package cn.iocoder.yudao.module.pss.utils;

import java.math.BigDecimal;

/**
 * @author Administrator
 */
public class BigDecimalUtils {
    public static boolean isMoreThanZero(BigDecimal value) {
        return value != null && value.compareTo(BigDecimal.ZERO) > 0;
    }
}
