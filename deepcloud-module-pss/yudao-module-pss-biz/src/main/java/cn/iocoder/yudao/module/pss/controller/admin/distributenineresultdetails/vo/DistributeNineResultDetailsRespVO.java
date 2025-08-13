package cn.iocoder.yudao.module.pss.controller.admin.distributenineresultdetails.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @author Administrator
 */
@Schema(description = "管理后台 - 九点配结果明细 Response VO")
@Data
@ExcelIgnoreUnannotated
public class DistributeNineResultDetailsRespVO {

    @Schema(description = "id")
    private Integer id;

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

    @Schema(description = "减库存早配")
    private BigDecimal morningPlanAfterModify;

    @Schema(description = "计划调整")
    private BigDecimal newStorePlan;

    @Schema(description = "分配比例")
    private BigDecimal distributeRatio;

    @Schema(description = "合计订货")
    private BigDecimal totalOrder;

    @Schema(description = "含订货早配")
    private BigDecimal morningPlanIncludeOrder;

    @Schema(description = "九点配")
    private BigDecimal ninePlan;

    @Schema(description = "最小配量")
    private BigDecimal minimumWeight;

}