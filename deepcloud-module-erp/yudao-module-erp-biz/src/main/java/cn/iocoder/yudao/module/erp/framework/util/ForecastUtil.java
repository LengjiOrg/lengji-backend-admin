package cn.iocoder.yudao.module.erp.framework.util;

import java.time.LocalDate;

/**
 * 预测功能的辅助工具
 *
 * @author zong peng
 * @since 2025-07-30
 */
public class ForecastUtil {

  /**
   * 根据 date 的星期，调整日期： 星期天(7)  减4天 星期五(5)或星期六(6) 减6天 其他情况 减1天
   */
  public static LocalDate adjustDate(LocalDate date) {
    // 1(周一)～7(周日)
    int weekDay = date.getDayOfWeek().getValue();

    if (weekDay == 1) {
      // 星期一
      return date.minusDays(4);
    } else if (weekDay == 5 || weekDay == 6) {
      // 星期五或星期六
      return date.minusDays(6);
    } else {
      // 周二、周三、周四、周日
      return date.minusDays(1);
    }
  }

}
