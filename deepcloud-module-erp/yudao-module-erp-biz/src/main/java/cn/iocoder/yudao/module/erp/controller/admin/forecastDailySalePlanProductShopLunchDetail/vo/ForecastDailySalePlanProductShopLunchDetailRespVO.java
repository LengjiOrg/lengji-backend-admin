package cn.iocoder.yudao.module.erp.controller.admin.forecastDailySalePlanProductShopLunchDetail.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import lombok.Data;

@Schema(description = "管理后台 - ERP 预测模型-每日各商品各门店午配计划记录 Response VO")
@Data
@ExcelIgnoreUnannotated
public class ForecastDailySalePlanProductShopLunchDetailRespVO {

    @Schema(description = "每日各商品各门店午配计划记录编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "31952")
    @ExcelProperty("每日各商品各门店午配计划记录编号")
    private Long id;

    @Schema(description = "每日午配计划主表id", requiredMode = Schema.RequiredMode.REQUIRED, example = "1858")
    @ExcelProperty("每日午配计划主表id")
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

    @Schema(description = "门店名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "李四")
    @ExcelProperty("门店名称")
    private String shopName;

    @Schema(description = "午配计划量", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("午配计划量")
    private BigDecimal lunchPlan;

    @Schema(description = "调整系数", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("调整系数")
    private BigDecimal fixRatio;

    @Schema(description = "调整量", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("调整量")
    private BigDecimal fixValue;

    @Schema(description = "午配确认计划量", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("午配确认计划量")
    private BigDecimal lunchConfirmPlan;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}