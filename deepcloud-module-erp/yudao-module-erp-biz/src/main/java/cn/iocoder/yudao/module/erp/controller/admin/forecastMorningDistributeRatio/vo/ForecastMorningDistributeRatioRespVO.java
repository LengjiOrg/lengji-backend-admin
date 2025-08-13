package cn.iocoder.yudao.module.erp.controller.admin.forecastMorningDistributeRatio.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import lombok.Data;

@Schema(description = "管理后台 - ERP 预测模型-早配比例系数关系记录 Response VO")
@Data
@ExcelIgnoreUnannotated
public class ForecastMorningDistributeRatioRespVO {

    @Schema(description = "早配比例系数关系记录编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "2385")
    @ExcelProperty("早配比例系数关系记录编号")
    private Long id;

    @Schema(description = "销售占比", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("销售占比")
    private BigDecimal salesPercent;

    @Schema(description = "早配比例", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("早配比例")
    private BigDecimal morningDistributeRatio;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}