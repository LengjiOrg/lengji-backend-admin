package cn.iocoder.yudao.module.erp.controller.admin.forecastSales.vo.forecastHoliday.vo;

import static cn.iocoder.yudao.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

import cn.iocoder.yudao.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import java.time.LocalDateTime;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import org.springframework.format.annotation.DateTimeFormat;

@Schema(description = "管理后台 - ERP 预测模型-节假日维护分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class ForecastHolidayPageReqVO extends PageParam {

    @Schema(description = "节日年份")
    private Long holidayYear;

    @Schema(description = "节日名称Id")
    private Integer holidayId;

    @Schema(description = "节日名称", example = "芋艿")
    private String holidayName;

    @Schema(description = "节日开始日期")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] holidayStartDate;

    @Schema(description = "节日结束日期")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] holidayEndDate;

    @Schema(description = "节前影响天数")
    private Long holidayPreDay;

    @Schema(description = "节后影响天数")
    private Long holidayPostDay;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}