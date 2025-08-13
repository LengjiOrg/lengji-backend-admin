package cn.iocoder.yudao.module.erp.controller.admin.forecastSales.vo.forecastHoliday.vo;

import cn.iocoder.yudao.framework.excel.core.annotations.DictFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.time.LocalDateTime;
import com.alibaba.excel.annotation.*;

@Schema(description = "管理后台 - ERP 预测模型-节假日维护 Response VO")
@Data
@ExcelIgnoreUnannotated
public class ForecastHolidayRespVO {

    @Schema(description = "假日记录编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "24132")
    @ExcelProperty("假日记录编号")
    private Long id;

    @Schema(description = "节日年份", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("节日年份")
    private Long holidayYear;

    @Schema(description = "节日名称Id")
    @DictFormat("statcis_holiday_set")
    private Integer holidayId;

    @Schema(description = "节日名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "芋艿")
    @ExcelProperty("节日名称")
    private String holidayName;

    @Schema(description = "节日开始日期", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("节日开始日期")
    private LocalDateTime holidayStartDate;

    @Schema(description = "节日结束日期", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("节日结束日期")
    private LocalDateTime holidayEndDate;

    @Schema(description = "节前影响天数", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("节前影响天数")
    private Long holidayPreDay;

    @Schema(description = "节后影响天数", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("节后影响天数")
    private Long holidayPostDay;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}