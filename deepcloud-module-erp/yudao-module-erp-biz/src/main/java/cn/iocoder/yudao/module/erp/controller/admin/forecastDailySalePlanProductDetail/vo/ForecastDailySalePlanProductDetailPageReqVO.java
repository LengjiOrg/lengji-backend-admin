package cn.iocoder.yudao.module.erp.controller.admin.forecastDailySalePlanProductDetail.vo;

import static cn.iocoder.yudao.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

import cn.iocoder.yudao.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import org.springframework.format.annotation.DateTimeFormat;

@Schema(description = "管理后台 - ERP 预测模型-每日各商品销售总量计划记录分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class ForecastDailySalePlanProductDetailPageReqVO extends PageParam {

    @Schema(description = "每日销售计划主表id", example = "14700")
    private Long planId;

    @Schema(description = "商品编码")
    private String productCode;

    @Schema(description = "商品名称", example = "芋艿")
    private String productName;

    @Schema(description = "单天商品原始预测计划量")
    private BigDecimal productForecastPlan;

    @Schema(description = "调整系数")
    private BigDecimal fixRatio;

    @Schema(description = "调整量")
    private BigDecimal fixValue;

    @Schema(description = "单天商品确认计划量")
    private BigDecimal productConfirmPlan;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}