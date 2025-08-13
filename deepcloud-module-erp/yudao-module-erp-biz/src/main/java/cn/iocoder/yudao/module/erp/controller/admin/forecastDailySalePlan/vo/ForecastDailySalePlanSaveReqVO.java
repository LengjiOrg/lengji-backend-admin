package cn.iocoder.yudao.module.erp.controller.admin.forecastDailySalePlan.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;
import lombok.Data;

@Schema(description = "管理后台 - ERP 预测模型-每日销售计划记录新增/修改 Request VO")
@Data
public class ForecastDailySalePlanSaveReqVO {

    @Schema(description = "每日销售计划记录编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "14677")
    private Long id;

    @Schema(description = "销售计划日期", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "销售计划日期不能为空")
    private LocalDate date;

}