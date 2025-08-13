package cn.iocoder.yudao.module.erp.controller.admin.forecastDailySalePlanProductShopMorningDetail.vo;

import static cn.iocoder.yudao.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

import cn.iocoder.yudao.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import org.springframework.format.annotation.DateTimeFormat;

@Schema(description = "管理后台 - ERP 预测模型-每日各商品各门店早配计划记录分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class ForecastDailySalePlanProductShopMorningDetailPageReqVO extends PageParam {

  @Schema(description = "每日早配计划主表id", example = "21053")
  private Long planId;

  @Schema(description = "商品编码")
  private String productCode;

  @Schema(description = "商品名称", example = "李四")
  private String productName;

  @Schema(description = "门店编码")
  private String shopCode;

  @Schema(description = "门店名称", example = "李四")
  private String shopName;

  @Schema(description = "全天计划量")
  private BigDecimal dailyTotalPlan;

  @Schema(description = "早配比例系数")
  private BigDecimal morningPlanRatio;

  @Schema(description = "昨日库存")
  private BigDecimal yesterdayInventory;

  @Schema(description = "早配计划量")
  private BigDecimal morningPlan;

  @Schema(description = "调整系数")
  private BigDecimal fixRatio;

  @Schema(description = "调整量")
  private BigDecimal fixValue;

  @Schema(description = "早配确认计划量")
  private BigDecimal morningConfirmPlan;

  @Schema(description = "创建时间")
  @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
  private LocalDateTime[] createTime;

  @Schema(description = "页码", requiredMode = Schema.RequiredMode.REQUIRED,example = "1")
  @NotNull(message = "页码不能为空")
  private Integer pageNo;

  @Schema(description = "每页条数", requiredMode = Schema.RequiredMode.REQUIRED, example = "10")
  @NotNull(message = "每页条数不能为空")
  private Integer pageSize;

}