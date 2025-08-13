package cn.iocoder.yudao.module.erp.controller.admin.forecastDailySalePlanProductDetail.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;
import lombok.Data;

@Schema(description = "管理后台 - ERP 预测模型-每日各商品销售总量计划记录新增/修改 Request VO")
@Data
public class ForecastDailySalePlanProductDetailSaveReqVO {

    @Schema(description = "每日各商品销售总量计划记录编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "17618")
    private Long id;

    @Schema(description = "每日销售计划主表id", requiredMode = Schema.RequiredMode.REQUIRED, example = "14700")
    @NotNull(message = "每日销售计划主表id不能为空")
    private Long planId;

    @Schema(description = "商品编码", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "商品编码不能为空")
    private String productCode;

    @Schema(description = "商品名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "芋艿")
    @NotEmpty(message = "商品名称不能为空")
    private String productName;

    @Schema(description = "单天商品原始预测计划量", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "单天商品原始预测计划量不能为空")
    private BigDecimal productForecastPlan;

    @Schema(description = "调整系数", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "调整系数不能为空")
    private BigDecimal fixRatio;

    @Schema(description = "调整量", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "调整量不能为空")
    private BigDecimal fixValue;

    @Schema(description = "单天商品确认计划量", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "单天商品确认计划量不能为空")
    private BigDecimal productConfirmPlan;

}