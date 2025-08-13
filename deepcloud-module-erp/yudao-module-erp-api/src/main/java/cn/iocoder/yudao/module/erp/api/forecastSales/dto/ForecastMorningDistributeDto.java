package cn.iocoder.yudao.module.erp.api.forecastSales.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import java.math.BigDecimal;
import lombok.Data;

/**
 * @author zong peng
 * @since 2025-08-01
 */
@Schema(description = "RPC 服务 - 预测门店商品早配量 Response DTO")
@Data
public class ForecastMorningDistributeDto {

  @Schema(description = "商品编码")
  private String productCode;

  @Schema(description = "商品名称")
  private String productName;

  @Schema(description = "门店编码")
  private String shopCode;

  @Schema(description = "门店名称")
  private String shopName;

  @Schema(description = "全天计划量")
  private BigDecimal dailyTotalPlan;

  @Schema(description = "早配比例系数")
  private BigDecimal morningPlanRatio;

  @Schema(description = "昨日库存")
  private BigDecimal yesterdayInventory;

  /**
   * 早配模型预估量(模型全天量*早配系数或其他计算逻辑)+模型内的手工调整量-门店库存 此处不涉及订货
   */
  @Schema(description = "早配模型确认计划量")
  private BigDecimal morningConfirmPlan;

}
