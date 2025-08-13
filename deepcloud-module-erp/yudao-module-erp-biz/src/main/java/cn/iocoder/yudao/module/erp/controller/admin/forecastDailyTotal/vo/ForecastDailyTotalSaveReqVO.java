package cn.iocoder.yudao.module.erp.controller.admin.forecastDailyTotal.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Schema(description = "管理后台 - ERP 预测模型-每日全天预测总量新增/修改 Request VO")
@Data
public class ForecastDailyTotalSaveReqVO {

    @Schema(description = "全天预测量记录编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "4631")
    private Long id;

    @Schema(description = "日期", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "日期不能为空")
    private LocalDateTime forecastDate;

    @Schema(description = "周预测总量", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "周预测总量不能为空")
    private BigDecimal forecastWeekTotal;

    @Schema(description = "单天预测量", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "单天预测量不能为空")
    private BigDecimal forecastDailyTotal;

    @Schema(description = "调整系数", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "调整系数不能为空")
    private BigDecimal fixRatio;

    @Schema(description = "调整量", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "调整量不能为空")
    private BigDecimal fixValue;

}