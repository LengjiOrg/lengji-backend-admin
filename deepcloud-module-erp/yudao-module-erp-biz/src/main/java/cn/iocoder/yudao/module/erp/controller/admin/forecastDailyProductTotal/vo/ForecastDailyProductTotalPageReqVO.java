package cn.iocoder.yudao.module.erp.controller.admin.forecastDailyProductTotal.vo;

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

@Schema(description = "管理后台 - ERP 预测模型-每日商品预测总量分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class ForecastDailyProductTotalPageReqVO extends PageParam {

    @Schema(description = "日期")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY)
    private LocalDate[] forecastDate;

    @Schema(description = "商品编码", example = "10101000")
    private String itemCode;

    @Schema(description = "商品名称", example = "卤牛肉")
    private String itemName;

    @Schema(description = "单天商品预测量")
    private BigDecimal forecastDailyItemTotal;

    @Schema(description = "调整系数")
    private BigDecimal fixRatio;

    @Schema(description = "调整量")
    private BigDecimal fixValue;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}