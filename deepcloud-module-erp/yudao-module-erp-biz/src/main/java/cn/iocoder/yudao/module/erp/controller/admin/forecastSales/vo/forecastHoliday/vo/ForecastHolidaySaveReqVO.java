package cn.iocoder.yudao.module.erp.controller.admin.forecastSales.vo.forecastHoliday.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import jakarta.validation.constraints.*;

import java.time.LocalDateTime;

@Schema(description = "管理后台 - ERP 预测模型-节假日维护新增/修改 Request VO")
@Data
public class ForecastHolidaySaveReqVO {

    @Schema(description = "假日记录编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "24132")
    private Long id;

    @Schema(description = "节日年份", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "节日年份不能为空")
    private Long holidayYear;

    @Schema(description = "节日名称Id")
    @NotEmpty(message = "节日名称Id不能为空")
    private Integer holidayId;

    @Schema(description = "节日名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "芋艿")
    private String holidayName;

    @Schema(description = "节日开始日期", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "节日开始日期不能为空")
    private LocalDateTime holidayStartDate;

    @Schema(description = "节日结束日期", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "节日结束日期不能为空")
    private LocalDateTime holidayEndDate;

    @Schema(description = "节前影响天数", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "节前影响天数不能为空")
    private Long holidayPreDay;

    @Schema(description = "节后影响天数", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "节后影响天数不能为空")
    private Long holidayPostDay;

}