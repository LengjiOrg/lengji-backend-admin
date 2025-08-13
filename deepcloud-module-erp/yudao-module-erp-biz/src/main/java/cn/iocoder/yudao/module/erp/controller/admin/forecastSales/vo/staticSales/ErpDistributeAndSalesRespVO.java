package cn.iocoder.yudao.module.erp.controller.admin.forecastSales.vo.staticSales;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonInclude;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.math.BigDecimal;
import java.time.LocalDate;

import static cn.iocoder.yudao.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY;

@Schema(description = "销售预测 - 历史数据 配送和销售情况 Request VO")
@Data
@JsonInclude(value = JsonInclude.Include.NON_NULL)
public class ErpDistributeAndSalesRespVO {

    @Schema(description = "销售日期", requiredMode = Schema.RequiredMode.REQUIRED)
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY)
    @JsonFormat(pattern = FORMAT_YEAR_MONTH_DAY)
    private LocalDate saleDate;

//    @Schema(description = "销售星期", requiredMode = Schema.RequiredMode.REQUIRED)
//    private String saleWeekDay;

    @Schema(description = "商品编码", example = "10101000")
    private String itemCode;

    @Schema(description = "商品名称", example = "牛肉")
    private String itemName;

    @Schema(description = "商品分组", example = "牛肉类、牛肚类")
    private String itemGroup;

    @Schema(description = "商品价格")
    private BigDecimal itemPrice;

    @Schema(description = "昨日库存")
    private BigDecimal inventoryYesterday;

    @Schema(description = "今日发货（不含订货）")
    private BigDecimal distributeExcludeOrderToday;

    @Schema(description = "今日库存")
    private BigDecimal inventoryToday;

    @Schema(description = "应计销售")
    private BigDecimal absSale;

    @Schema(description = "小票数据")
    private BigDecimal actualSale;

    @Schema(description = "小票数据-应计销售")
    private BigDecimal absActualDiff;

    @Schema(description = "线上销售")
    private BigDecimal onlineSale;

    @Schema(description = "线下销售")
    private BigDecimal offlineSale;
}