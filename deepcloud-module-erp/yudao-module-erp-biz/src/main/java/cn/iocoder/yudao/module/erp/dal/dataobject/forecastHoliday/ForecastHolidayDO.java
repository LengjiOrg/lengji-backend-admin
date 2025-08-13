package cn.iocoder.yudao.module.erp.dal.dataobject.forecastHoliday;

import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

import java.time.LocalDate;

/**
 * ERP 预测模型-节假日维护 DO
 *
 * @author zong peng
 */
@TableName("erp_forecast_holiday")
@KeySequence("erp_forecast_holiday_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ForecastHolidayDO extends BaseDO {

    /**
     * 假日记录编号
     */
    @TableId
    private Long id;
    /**
     * 节日年份
     */
    private Long holidayYear;

    /**
     * 节日名称Id
     */
    private Integer holidayId;

    /**
     * 节日名称
     */
    private String holidayName;

    /**
     * 节日开始日期
     */
    private LocalDate holidayStartDate;
    /**
     * 节日结束日期
     */
    private LocalDate holidayEndDate;
    /**
     * 节前影响天数
     */
    private Long holidayPreDay;
    /**
     * 节后影响天数
     */
    private Long holidayPostDay;

    public boolean contains(LocalDate date) {
        return !date.isBefore(holidayStartDate.minusDays(holidayPreDay)) && !date.isAfter(holidayEndDate.plusDays(holidayPostDay));
    }

}