package cn.iocoder.yudao.module.pss.controller.admin.distributemorningresultdetails.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @author Administrator
 */
@Schema(description = "管理后台 - 早配结果明细 Response VO")
@Data
public class DistributeMorningResultScaleRespVO {

    @Schema(description = "配送类型")
    private Integer type;

    @Schema(description = "门店编码")
    private String storeCode;

    @Schema(description = "门店名称")
    private String storeName;

    @Schema(description = "商品编码")
    private String productCode;

    @Schema(description = "商品名称")
    private String productName;

    @Schema(description = "商品复核")
    private Boolean productCheck;

    @Schema(description = "单价")
    private BigDecimal price;

    @Schema(description = "早配计划")
    private BigDecimal morningPlanIncludeOrder;

    @Schema(description = "分拣")
    private Boolean isSort;

    @Schema(description = "分拣")
    private String isSortName;

    @Schema(description = "实际称重量")
    private BigDecimal actualWeight;

    @Schema(description = "称重人员")
    private String operatorId;

    @Schema(description = "称重人员")
    private String operatorName;

    @Schema(description = "秤编码")
    private String scaleCode;

    @Schema(description = "下发门店")
    private Boolean isDistribute;

    @Schema(description = "下发门店")
    private String isDistributeName;

}