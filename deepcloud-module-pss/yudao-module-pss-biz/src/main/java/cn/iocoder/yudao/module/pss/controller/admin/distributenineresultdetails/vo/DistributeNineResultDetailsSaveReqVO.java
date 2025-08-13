package cn.iocoder.yudao.module.pss.controller.admin.distributenineresultdetails.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @author Administrator
 */
@Schema(description = "管理后台 - 九点配结果明细新增/修改 Request VO")
@Data
public class DistributeNineResultDetailsSaveReqVO {

    @Schema(description = "id")
    private Integer id;

    @Schema(description = "门店编码")
    private String storeCode;

    @Schema(description = "商品编码")
    private String productCode;

    @Schema(description = "单价")
    private BigDecimal price;

    @Schema(description = "调整后早配")
    private BigDecimal morningPlanAfterModify;

    @Schema(description = "新店计划")
    private BigDecimal newStorePlan;

    @Schema(description = "分配比例")
    private BigDecimal distributeRatio;

    @Schema(description = "合计订货")
    private BigDecimal totalOrder;

    @Schema(description = "含订货早配")
    private BigDecimal morningPlanIncludeOrder;

    @Schema(description = "九点配")
    private BigDecimal ninePlan;

    @Schema(description = "最小配重")
    private BigDecimal minimumWeight;

}