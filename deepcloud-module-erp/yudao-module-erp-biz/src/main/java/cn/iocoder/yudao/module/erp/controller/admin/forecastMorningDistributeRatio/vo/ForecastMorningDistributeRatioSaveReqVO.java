package cn.iocoder.yudao.module.erp.controller.admin.forecastMorningDistributeRatio.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;

@Schema(description = "管理后台 - ERP 预测模型-早配比例系数关系记录新增/修改 Request VO")
@Data
public class ForecastMorningDistributeRatioSaveReqVO {

    @Schema(description = "早配比例系数关系记录编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "2385")
    private Long id;

    @Schema(description = "销售占比", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "销售占比不能为空")
    private BigDecimal salesPercent;

    @Schema(description = "早配比例", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "早配比例不能为空")
    private BigDecimal morningDistributeRatio;

}