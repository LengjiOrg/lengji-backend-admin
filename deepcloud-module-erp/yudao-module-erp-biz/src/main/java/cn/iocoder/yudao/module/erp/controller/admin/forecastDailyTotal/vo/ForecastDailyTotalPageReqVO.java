package cn.iocoder.yudao.module.erp.controller.admin.forecastDailyTotal.vo;

import static cn.iocoder.yudao.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY;
import static cn.iocoder.yudao.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

import cn.iocoder.yudao.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import org.springframework.format.annotation.DateTimeFormat;

@Schema(description = "管理后台 - ERP 预测模型-每日全天预测总量分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class ForecastDailyTotalPageReqVO extends PageParam {

    @Schema(description = "日期")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY)
    private LocalDate[] forecastDate;

    @Schema(description = "周预测总量")
    private BigDecimal forecastWeekTotal;

    @Schema(description = "单天预测量")
    private BigDecimal forecastDailyTotal;

    @Schema(description = "调整系数")
    private BigDecimal fixRatio;

    @Schema(description = "调整量")
    private BigDecimal fixValue;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

    @Schema(description = "计算分组类型")
    private Integer type;

    @Schema(description = "还原空盘类型")
    private Integer restoreEmptyType;

    @Schema(description = "温度修正类型")
    private Integer temperatureCorrection;

}