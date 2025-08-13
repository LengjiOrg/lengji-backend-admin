package cn.iocoder.yudao.module.erp.dal.dataobject.forecastDailyTotal;

import static cn.iocoder.yudao.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY;

import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import java.math.BigDecimal;
import java.time.LocalDate;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.ToString;
import org.springframework.format.annotation.DateTimeFormat;

/**
 * ERP 预测模型-每日全天预测总量 DO
 *
 * @author zong peng
 */
@TableName("erp_forecast_daily_total")
@KeySequence("erp_forecast_daily_total_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ForecastDailyTotalDO extends BaseDO {

    /**
     * 全天预测量记录编号
     */
    @TableId
    private Long id;
    /**
     * 日期
     */
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY)
    @JsonFormat(pattern = FORMAT_YEAR_MONTH_DAY)
    private LocalDate forecastDate;
    /**
     * 周预测总量
     */
    private BigDecimal forecastWeekTotal;
    /**
     * 单天预测量
     */
    private BigDecimal forecastDailyTotal;
    /**
     * 调整系数
     */
    private BigDecimal fixRatio;
    /**
     * 调整量
     */
    private BigDecimal fixValue;

}