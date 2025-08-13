package cn.iocoder.yudao.module.pss.controller.admin.productionpotdetails.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @author Administrator
 */
@Schema(description = "管理后台 - 生产计划凑锅详情新增/修改 Request VO")
@Data
public class ProductionPotDetailsSaveReqVO {

    @Schema(description = "id")
    private Integer id;

    @Schema(description = "商品编码")
    private String productCode;

    @Schema(description = "商品名称")
    private String productName;

    @Schema(description = "放大比例")
    private BigDecimal magnificationRatio;

    @Schema(description = "单锅标准-整锅（kg）")
    private BigDecimal fullSinglePotStandard;

    @Schema(description = "单锅标准-半锅（kg）")
    private BigDecimal halfSinglePotStandard;

    @Schema(description = "单锅标准-原材料（kg）")
    private BigDecimal rawMaterialPotStandard;

    @Schema(description = "需求量（kg）")
    private BigDecimal demandQuantity;

    @Schema(description = "放大量（kg）")
    private BigDecimal magnificationQuantity;

    @Schema(description = "晚上库存（kg）")
    private BigDecimal eveningStock;

    @Schema(description = "订货量（kg）")
    private BigDecimal orderQuantity;

    @Schema(description = "空盘调整（kg）")
    private BigDecimal emptyDishAdjust;

    @Schema(description = "预估生产量（kg）")
    private BigDecimal forecastProductionQuantity;

    @Schema(description = "锅数")
    private BigDecimal potNum;

    @Schema(description = "整锅数量")
    private BigDecimal potNumInteger;

    @Schema(description = "剩余量占比-单锅标准")
    private BigDecimal fullLeftPotRatio;

    @Schema(description = "剩余量占比-半锅标准")
    private BigDecimal halfLeftPotRatio;

    @Schema(description = "剩余量占比-放大量")
    private BigDecimal magnificationLeftRatio;

    @Schema(description = "凑锅情况-整锅")
    private BigDecimal fullPotSituation;

    @Schema(description = "凑锅情况-半锅")
    private BigDecimal halfPotSituation;

    @Schema(description = "最终剩余量")
    private BigDecimal finalLeftQuantity;

    @Schema(description = "最终锅数")
    private BigDecimal finalPotNum;

    @Schema(description = "最终产量（kg）")
    private BigDecimal finalProductionQuantity;

}