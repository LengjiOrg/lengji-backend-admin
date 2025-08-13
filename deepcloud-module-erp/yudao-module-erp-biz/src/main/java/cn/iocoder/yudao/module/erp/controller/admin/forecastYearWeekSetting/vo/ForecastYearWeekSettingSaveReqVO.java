package cn.iocoder.yudao.module.erp.controller.admin.forecastYearWeekSetting.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDateTime;

@Schema(description = "管理后台 - ERP 预测模型-年周起始日期记录新增/修改 Request VO")
@Data
public class ForecastYearWeekSettingSaveReqVO {

    @Schema(description = "年周起始日期记录编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "29713")
    private Long id;

    @Schema(description = "年份", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "年份不能为空")
    private String year;

    @Schema(description = "第一周开始日期", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "第一周开始日期不能为空")
    private LocalDateTime beginDate;

}