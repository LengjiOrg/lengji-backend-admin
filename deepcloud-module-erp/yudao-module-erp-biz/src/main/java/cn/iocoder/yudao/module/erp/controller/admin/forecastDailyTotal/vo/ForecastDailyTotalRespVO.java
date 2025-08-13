package cn.iocoder.yudao.module.erp.controller.admin.forecastDailyTotal.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Schema(description = "管理后台 - ERP 预测模型-每日全天预测总量 Response VO")
@Data
@ExcelIgnoreUnannotated
public class ForecastDailyTotalRespVO {

    @Schema(description = "全天预测量记录编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "4631")
    @ExcelProperty("全天预测量记录编号")
    private Long id;

    @Schema(description = "日期", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("日期")
    private LocalDate forecastDate;

    @Schema(description = "周预测总量", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("周预测总量")
    private BigDecimal forecastWeekTotal;

    @Schema(description = "单天预测量", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("单天预测量")
    private BigDecimal forecastDailyTotal;

    @Schema(description = "调整系数", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("调整系数")
    private BigDecimal fixRatio;

    @Schema(description = "调整量", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("调整量")
    private BigDecimal fixValue;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}