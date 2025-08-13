package cn.iocoder.yudao.module.erp.controller.admin.forecastDailySalePlanProductShopDetail.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;

@Schema(description = "管理后台 - ERP 预测模型-每日各商品各门店销售总量计划记录新增/修改 Request VO")
@Data
public class ForecastDailySalePlanProductShopDetailSaveReqVO {

    @Schema(description = "每日各商品各门店销售总量计划记录编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "19014")
    private Long id;

    @Schema(description = "每日销售计划主表id", requiredMode = Schema.RequiredMode.REQUIRED, example = "11339")
    @NotNull(message = "每日销售计划主表id不能为空")
    private Long planId;

    @Schema(description = "商品编码", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "商品编码不能为空")
    private String productCode;

    @Schema(description = "商品名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "赵六")
    @NotEmpty(message = "商品名称不能为空")
    private String productName;

    @Schema(description = "门店编码", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "门店编码不能为空")
    private String shopCode;

    @Schema(description = "门店名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "芋艿")
    @NotEmpty(message = "门店名称不能为空")
    private String shopName;

    @Schema(description = "商品门店预测计划量", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "商品门店预测计划量不能为空")
    private BigDecimal productShopForecastPlan;

    @Schema(description = "调整系数", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "调整系数不能为空")
    private BigDecimal fixRatio;

    @Schema(description = "调整量", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "调整量不能为空")
    private BigDecimal fixValue;

    @Schema(description = "单天商品门店确认计划量", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "单天商品门店确认计划量不能为空")
    private BigDecimal productShopConfirmPlan;

}