package cn.iocoder.yudao.module.pss.controller.admin.purchaseorder.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

/**
 * 采购订单明细
 *
 * @author Administrator
 * @date 2025-05-19 11:44:56
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class PurchaseOrderDetailsBO {

    @Schema(description = "物料编码")
    private String materialCode;

    @Schema(description = "物料名称")
    private String materialName;

    @Schema(description = "到货日期")
    private String arrivalDate;

    @Schema(description = "计划数量")
    private BigDecimal quantity;

    @Schema(description = "数量单位")
    private String unitName;

    @Schema(description = "计划件数")
    private BigDecimal piecesQty;

    @Schema(description = "件数单位")
    private String piecesUnitName;

    @Schema(description = "品牌")
    private String brand;

    @Schema(description = "型号")
    private String model;

    @Schema(description = "规格")
    private String spec;

    @Schema(description = "产地")
    private String origin;

    @Schema(description = "鲜冻品")
    private String freshType;

    @Schema(description = "类别")
    private String originType;

    @Schema(description = "生产商编号")
    private String manufacturerCode;

    @Schema(description = "单价（含税）")
    private String taxPrice;

    @Schema(description = "税率（%）")
    private String taxRate;

    @Schema(description = "总金额（含税）")
    private BigDecimal totalPriceIncludeTax;

    @Schema(description = "总金额（不含税）")
    private BigDecimal totalPriceExcludeTax;

    @Schema(description = "税金")
    private BigDecimal tax;

    @Schema(description = "备注")
    private String description;

}
