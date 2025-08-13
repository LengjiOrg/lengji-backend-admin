package cn.iocoder.yudao.module.erp.controller.admin.forecastDailySalePlanProductShopDetail.vo;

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

@Schema(description = "管理后台 - ERP 预测模型-每日各商品各门店销售总量计划记录分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class ForecastDailySalePlanProductShopDetailPageReqVO extends PageParam {

    @Schema(description = "每日销售计划主表id", example = "11339")
    private Long planId;

    @Schema(description = "商品编码")
    private String productCode;

    @Schema(description = "商品名称", example = "赵六")
    private String productName;

    @Schema(description = "门店编码")
    private String shopCode;

    @Schema(description = "门店名称", example = "芋艿")
    private String shopName;

    @Schema(description = "商品门店预测计划量")
    private BigDecimal productShopForecastPlan;

    @Schema(description = "调整系数")
    private BigDecimal fixRatio;

    @Schema(description = "调整量")
    private BigDecimal fixValue;

    @Schema(description = "单天商品门店确认计划量")
    private BigDecimal productShopConfirmPlan;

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