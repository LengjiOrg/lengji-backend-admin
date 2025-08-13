package cn.iocoder.yudao.module.erp.controller.admin.forecastDailySalePlanProductShopMorningDetail.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;

@Schema(description = "管理后台 - ERP 预测模型-每日各商品各门店早配计划记录新增/修改 Request VO")
@Data
public class ForecastDailySalePlanProductShopMorningDetailSaveReqVO {

    @Schema(description = "每日各商品各门店早配计划记录编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "11832")
    private Long id;

    @Schema(description = "每日早配计划主表id", requiredMode = Schema.RequiredMode.REQUIRED, example = "21053")
    @NotNull(message = "每日早配计划主表id不能为空")
    private Long planId;

    @Schema(description = "商品编码", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "商品编码不能为空")
    private String productCode;

    @Schema(description = "商品名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "李四")
    @NotEmpty(message = "商品名称不能为空")
    private String productName;

    @Schema(description = "门店编码", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "门店编码不能为空")
    private String shopCode;

    @Schema(description = "门店名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "李四")
    @NotEmpty(message = "门店名称不能为空")
    private String shopName;

    @Schema(description = "全天计划量", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "全天计划量不能为空")
    private BigDecimal dailyTotalPlan;

    @Schema(description = "早配比例系数", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "早配比例系数不能为空")
    private BigDecimal morningPlanRatio;

    @Schema(description = "昨日库存", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "昨日库存不能为空")
    private BigDecimal yesterdayInventory;

    @Schema(description = "早配计划量", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "早配计划量不能为空")
    private BigDecimal morningPlan;

    @Schema(description = "调整系数", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "调整系数不能为空")
    private BigDecimal fixRatio;

    @Schema(description = "调整量", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "调整量不能为空")
    private BigDecimal fixValue;

    @Schema(description = "早配确认计划量", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "早配确认计划量不能为空")
    private BigDecimal morningConfirmPlan;

}