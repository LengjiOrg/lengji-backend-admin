package cn.iocoder.yudao.module.pss.controller.admin.distributeafternoonresultdetails.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @author Administrator
 */
@Schema(description = "管理后台 - 午配结果明细 Response VO")
@Data
public class DistributeAfternoonResultDetailsRespVO {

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

    @Schema(description = "早配加库存")
    private BigDecimal morningResultAddStock;

    @Schema(description = "11点销售")
    private BigDecimal elevenSales;

    @Schema(description = "午配计划")
    private BigDecimal afternoonPlan;

    @Schema(description = "计划调整")
    private BigDecimal planModify;

    @Schema(description = "下午订货")
    private BigDecimal afternoonOrder;

    @Schema(description = "含订货午配")
    private BigDecimal afternoonPlanIncludeOrder;

}