package cn.iocoder.yudao.module.erp.dal.dataobject.forecastYearWeekSetting;

import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

/**
 * ERP 预测模型-年周起始日期记录 DO
 *
 * @author zong peng
 */
@TableName("erp_forecast_year_week_setting")
@KeySequence("erp_forecast_year_week_setting_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ForecastYearWeekSettingDO extends BaseDO {

    /**
     * 年周起始日期记录编号
     */
    @TableId
    private Long id;
    /**
     * 年份
     */
    private String year;
    /**
     * 第一周开始日期
     */
    private LocalDate beginDate;

    // 新增方法：返回带年份的周键 (格式：年份-周数)
    public String getWeekKey(LocalDate date) {
        int weekNumber = calculateWeekNumber(date, this);
        return year + "-" + weekNumber;
    }

    // 在 WeekConfig 内部使用，计算当前配置下的周数
    private int calculateWeekNumber(LocalDate date, ForecastYearWeekSettingDO settingDO) {
        long daysBetween = ChronoUnit.DAYS.between(settingDO.beginDate, date);
        return (int) (daysBetween / 7) + 1;
    }

}