package cn.iocoder.yudao.module.erp.controller.admin.forecastSales.vo.staticSales;

import cn.iocoder.yudao.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;
import java.util.List;

import static cn.iocoder.yudao.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY;

@Schema(description = "销售预测 - 预测销售数据参数 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class ErpForecastSalesReqVO extends PageParam {

    @Schema(description = "预测起始日期", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "预测起始日期不能为空！")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY)
    private LocalDate startDate;

    @Schema(description = "预测截止日期", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "预测截止日期不能为空！")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY)
    private LocalDate endDate;

    @Schema(description = "门店预测范围列表")
    private List<String> shopCodeList;

    @Schema(description = "商品预测范围列表")
    private List<String> itemCodeList;

    @Schema(description = "预测天数")
    private Integer forecastDay;
}
