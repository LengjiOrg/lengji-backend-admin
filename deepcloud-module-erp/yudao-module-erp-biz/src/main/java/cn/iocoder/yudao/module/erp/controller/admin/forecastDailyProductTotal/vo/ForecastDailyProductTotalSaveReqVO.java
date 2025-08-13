package cn.iocoder.yudao.module.erp.controller.admin.forecastDailyProductTotal.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Schema(description = "管理后台 - ERP 预测模型-每日商品预测总量新增/修改 Request VO")
@Data
public class ForecastDailyProductTotalSaveReqVO {

    @Schema(description = "每日商品预测量记录编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "19846")
    private Long id;

    @Schema(description = "日期", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "日期不能为空")
    private LocalDateTime forecastDate;

    @Schema(description = "商品编码", requiredMode = Schema.RequiredMode.REQUIRED, example = "10101000")
    @NotEmpty(message = "商品编码不能为空")
    private String itemCode;

    @Schema(description = "商品名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "卤牛肉")
    @NotEmpty(message = "商品名称不能为空")
    private String itemName;

    @Schema(description = "单天商品预测量", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "单天商品预测量不能为空")
    private BigDecimal forecastDailyItemTotal;

    @Schema(description = "调整系数", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "调整系数不能为空")
    private BigDecimal fixRatio;

    @Schema(description = "调整量", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "调整量不能为空")
    private BigDecimal fixValue;

}