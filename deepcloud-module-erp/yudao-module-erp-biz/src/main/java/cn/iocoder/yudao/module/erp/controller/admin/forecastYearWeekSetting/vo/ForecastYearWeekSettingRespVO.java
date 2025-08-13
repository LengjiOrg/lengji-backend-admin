package cn.iocoder.yudao.module.erp.controller.admin.forecastYearWeekSetting.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

@Schema(description = "管理后台 - ERP 预测模型-年周起始日期记录 Response VO")
@Data
@ExcelIgnoreUnannotated
public class ForecastYearWeekSettingRespVO {

    @Schema(description = "年周起始日期记录编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "29713")
    @ExcelProperty("年周起始日期记录编号")
    private Long id;

    @Schema(description = "年份", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("年份")
    private String year;

    @Schema(description = "第一周开始日期", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("第一周开始日期")
    private LocalDateTime beginDate;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}