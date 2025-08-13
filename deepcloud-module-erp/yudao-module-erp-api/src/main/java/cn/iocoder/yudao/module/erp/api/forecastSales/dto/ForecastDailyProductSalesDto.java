package cn.iocoder.yudao.module.erp.api.forecastSales.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import java.math.BigDecimal;
import java.time.LocalDate;
import lombok.Data;

/**
 * @author zong peng
 * @since 2025-08-01
 */
@Schema(description = "RPC 服务 - 预测每日商品销量 Response DTO")
@Data
public class ForecastDailyProductSalesDto {

  @Schema(description = "每日商品预测量记录编号")
  private Long id;

  @Schema(description = "日期")
  @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
  private LocalDate forecastDate;

  @Schema(description = "商品编码")
  private String itemCode;

  @Schema(description = "商品名称")
  private String itemName;

  @Schema(description = "单天商品预测量")
  private BigDecimal forecastDailyItemTotal;

}
