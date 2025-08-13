package cn.iocoder.yudao.module.erp.controller.admin.forecastDailySalePlanProductShopDetail.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import lombok.Data;

@Schema(description = "管理后台 - ERP 预测模型-每日各商品各门店销售总量计划记录 Response VO")
@Data
@ExcelIgnoreUnannotated
public class ForecastDailySalePlanProductShopDetailRespVO {

    @Schema(description = "每日各商品各门店销售总量计划记录编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "19014")
    @ExcelProperty("每日各商品各门店销售总量计划记录编号")
    private Long id;

    @Schema(description = "每日销售计划主表id", requiredMode = Schema.RequiredMode.REQUIRED, example = "11339")
    @ExcelProperty("每日销售计划主表id")
    private Long planId;

    @Schema(description = "商品编码", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("商品编码")
    private String productCode;

    @Schema(description = "商品名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "赵六")
    @ExcelProperty("商品名称")
    private String productName;

    @Schema(description = "门店编码", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("门店编码")
    private String shopCode;

    @Schema(description = "门店名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "芋艿")
    @ExcelProperty("门店名称")
    private String shopName;

    @Schema(description = "商品门店预测计划量", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("商品门店预测计划量")
    private BigDecimal productShopForecastPlan;

    @Schema(description = "调整系数", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("调整系数")
    private BigDecimal fixRatio;

    @Schema(description = "调整量", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("调整量")
    private BigDecimal fixValue;

    @Schema(description = "单天商品门店确认计划量", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("单天商品门店确认计划量")
    private BigDecimal productShopConfirmPlan;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}