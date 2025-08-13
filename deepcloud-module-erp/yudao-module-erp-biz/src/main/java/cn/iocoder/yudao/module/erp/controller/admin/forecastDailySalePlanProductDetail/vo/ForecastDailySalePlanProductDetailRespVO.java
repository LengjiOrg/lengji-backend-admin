package cn.iocoder.yudao.module.erp.controller.admin.forecastDailySalePlanProductDetail.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import lombok.Data;

@Schema(description = "管理后台 - ERP 预测模型-每日各商品销售总量计划记录 Response VO")
@Data
@ExcelIgnoreUnannotated
public class ForecastDailySalePlanProductDetailRespVO {

    @Schema(description = "每日各商品销售总量计划记录编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "17618")
    @ExcelProperty("每日各商品销售总量计划记录编号")
    private Long id;

    @Schema(description = "每日销售计划主表id", requiredMode = Schema.RequiredMode.REQUIRED, example = "14700")
    @ExcelProperty("每日销售计划主表id")
    private Long planId;

    @Schema(description = "商品编码", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("商品编码")
    private String productCode;

    @Schema(description = "商品名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "芋艿")
    @ExcelProperty("商品名称")
    private String productName;

    @Schema(description = "单天商品原始预测计划量", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("单天商品原始预测计划量")
    private BigDecimal productForecastPlan;

    @Schema(description = "调整系数", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("调整系数")
    private BigDecimal fixRatio;

    @Schema(description = "调整量", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("调整量")
    private BigDecimal fixValue;

    @Schema(description = "单天商品确认计划量", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("单天商品确认计划量")
    private BigDecimal productConfirmPlan;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}