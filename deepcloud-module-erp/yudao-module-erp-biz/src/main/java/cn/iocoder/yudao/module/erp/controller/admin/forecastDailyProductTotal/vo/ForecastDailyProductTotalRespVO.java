package cn.iocoder.yudao.module.erp.controller.admin.forecastDailyProductTotal.vo;

import static cn.iocoder.yudao.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonInclude;
import io.swagger.v3.oas.annotations.media.Schema;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

@Schema(description = "管理后台 - ERP 预测模型-每日商品预测总量 Response VO")
@Data
@ExcelIgnoreUnannotated
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ForecastDailyProductTotalRespVO {

    @Schema(description = "每日商品预测量记录编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "19846")
    private Long id;

    @Schema(description = "日期", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("日期")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY)
    @JsonFormat(pattern = FORMAT_YEAR_MONTH_DAY)
    private LocalDate forecastDate;

    @Schema(description = "商品编码", requiredMode = Schema.RequiredMode.REQUIRED, example = "10101000")
    @ExcelProperty("商品编码")
    private String itemCode;

    @Schema(description = "商品名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "卤牛肉")
    @ExcelProperty("商品名称")
    private String itemName;

    @Schema(description = "单天商品预测量", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("单天商品预测量")
    private BigDecimal forecastDailyItemTotal;

    @Schema(description = "调整系数", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("调整系数")
    private BigDecimal fixRatio;

    @Schema(description = "调整量", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("调整量")
    private BigDecimal fixValue;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    private LocalDateTime createTime;

    @Schema(description = "金额")
    private BigDecimal amount;

}