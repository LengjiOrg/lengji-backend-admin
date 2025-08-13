package cn.iocoder.yudao.module.erp.controller.admin.forecastDailySalePlanProductShopMorningDetail.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import lombok.Data;

@Schema(description = "管理后台 - ERP 预测模型-每日各商品各门店早配计划记录 Response VO")
@Data
@ExcelIgnoreUnannotated
public class ForecastDailySalePlanProductShopMorningDetailRespVO {

    @Schema(description = "每日各商品各门店早配计划记录编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "11832")
    @ExcelProperty("每日各商品各门店早配计划记录编号")
    private Long id;

    @Schema(description = "每日早配计划主表id", requiredMode = Schema.RequiredMode.REQUIRED, example = "21053")
    @ExcelProperty("每日早配计划主表id")
    private Long planId;

    @Schema(description = "商品编码", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("商品编码")
    private String productCode;

    @Schema(description = "商品名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "李四")
    @ExcelProperty("商品名称")
    private String productName;

    @Schema(description = "门店编码", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("门店编码")
    private String shopCode;

    @Schema(description = "门店名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "李四")
    @ExcelProperty("门店名称")
    private String shopName;

    @Schema(description = "全天计划量", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("全天计划量")
    private BigDecimal dailyTotalPlan;

    @Schema(description = "早配比例系数", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("早配比例系数")
    private BigDecimal morningPlanRatio;

    @Schema(description = "昨日库存", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("昨日库存")
    private BigDecimal yesterdayInventory;

    @Schema(description = "早配计划量", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("早配计划量")
    private BigDecimal morningPlan;

    @Schema(description = "调整系数", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("调整系数")
    private BigDecimal fixRatio;

    @Schema(description = "调整量", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("调整量")
    private BigDecimal fixValue;

    @Schema(description = "早配确认计划量", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("早配确认计划量")
    private BigDecimal morningConfirmPlan;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}