package cn.iocoder.yudao.module.erp.controller.admin.forecastSales.vo.staticSales;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonInclude;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.math.BigDecimal;
import java.time.LocalDate;

import static cn.iocoder.yudao.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY;

@Schema(description = "销售预测 - 预测模型结果 Request VO")
@Data
@JsonInclude(value = JsonInclude.Include.NON_NULL)
public class ErpForecastDetailRespVO {
    @Schema(description = "销售日期", requiredMode = Schema.RequiredMode.REQUIRED)
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY)
    @JsonFormat(pattern = FORMAT_YEAR_MONTH_DAY)
    private LocalDate saleDate;

    @Schema(description = "门店编码", example = "313001")
    private String shopCode;

    @Schema(description = "门店名称", example = "民意市场店")
    private String shopName;

    @Schema(description = "商品编码", example = "10101000")
    private String itemCode;

    @Schema(description = "商品名称", example = "牛肉")
    private String itemName;

    @Schema(description = "预测量")
    private BigDecimal forecast;
}
