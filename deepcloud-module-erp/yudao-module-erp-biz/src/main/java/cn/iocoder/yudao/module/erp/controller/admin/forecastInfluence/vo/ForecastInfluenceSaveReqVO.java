package cn.iocoder.yudao.module.erp.controller.admin.forecastInfluence.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Schema(description = "管理后台 - ERP 预测模型-环境影响量新增/修改 Request VO")
@Data
public class ForecastInfluenceSaveReqVO {

    @Schema(description = "环境影响量记录编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "1074")
    private Long id;

    @Schema(description = "日期", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "日期不能为空")
    private LocalDateTime influenceDate;

    @Schema(description = "气温", requiredMode = Schema.RequiredMode.REQUIRED)
    private BigDecimal temp;

    @Schema(description = "降雨", requiredMode = Schema.RequiredMode.REQUIRED)
    private BigDecimal rain;

    @Schema(description = "影响量", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "影响量不能为空")
    private BigDecimal influenceRate;

}