package cn.iocoder.yudao.module.pss.controller.admin.distributemorningresultdetails.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @author Administrator
 */
@Schema(description = "管理后台 - 早配结果明细 Response VO")
@Data
public class DistributeMorningResultDetailsRespVO {

    @Schema(description = "id")
    private Integer id;

    @Schema(description = "分区")
    private String area;

    @Schema(description = "门店编码")
    private String storeCode;

    @Schema(description = "门店名称")
    private String storeName;

    @Schema(description = "商品编码")
    private String productCode;

    @Schema(description = "商品名称")
    private String productName;

    @Schema(description = "单价")
    private BigDecimal price;

    @Schema(description = "全天计划")
    private BigDecimal allDayPlan;

    @Schema(description = "早配计划")
    private BigDecimal morningPlan;

    @Schema(description = "门店库存")
    private BigDecimal storeStock;

    @Schema(description = "下午库存")
    private BigDecimal afternoonStock;

    @Schema(description = "减库存早配")
    private BigDecimal morningPlanExcludeStock;

    @Schema(description = "计划调整")
    private BigDecimal planModify;

    @Schema(description = "次日订货")
    private BigDecimal nextDayOrder;

    @Schema(description = "含订货早配")
    private BigDecimal morningPlanIncludeOrder;

    @Schema(description = "最小配量")
    private BigDecimal deliveryLeastWeight;

}