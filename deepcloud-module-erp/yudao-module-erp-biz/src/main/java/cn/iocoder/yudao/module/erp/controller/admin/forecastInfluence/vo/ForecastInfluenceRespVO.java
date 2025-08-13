package cn.iocoder.yudao.module.erp.controller.admin.forecastInfluence.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import lombok.Data;

@Schema(description = "管理后台 - ERP 预测模型-环境影响量 Response VO")
@Data
@ExcelIgnoreUnannotated
public class ForecastInfluenceRespVO {

    @Schema(description = "环境影响量记录编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "1074")
    @ExcelProperty("环境影响量记录编号")
    private Long id;

    @Schema(description = "日期", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("日期")
    private LocalDate influenceDate;

    @Schema(description = "气温", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("气温")
    private BigDecimal temp;

    @Schema(description = "降雨", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("降雨")
    private BigDecimal rain;

    @Schema(description = "影响量", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("影响量")
    private BigDecimal influenceRate;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}