package cn.iocoder.yudao.module.pss.controller.admin.productionrequisitionplandetails.vo;

import cn.iocoder.yudao.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.math.BigDecimal;

/**
 * @author Administrator
 */
@Schema(description = "管理后台 - 原材料领用计划详情分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class ProductionRequisitionPlanDetailsReqVO extends PageParam {

    @Schema(description = "id")
    private Integer id;

    @Schema(description = "原材料领用计划单号")
    private String requisitionNo;

    @Schema(description = "商品编码")
    private String productCode;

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

    @Schema(description = "出库计划锅数")
    private BigDecimal requisitionPlanPot;

    @Schema(description = "预留锅数")
    private BigDecimal remainPot;

    @Schema(description = "计划产量（kg）")
    private BigDecimal planQuantity;

    @Schema(description = "计划原材料出库（kg）")
    private BigDecimal planRequisitionQuantity;

    @Schema(description = "备注", example = "你说的对")
    private String description;

}