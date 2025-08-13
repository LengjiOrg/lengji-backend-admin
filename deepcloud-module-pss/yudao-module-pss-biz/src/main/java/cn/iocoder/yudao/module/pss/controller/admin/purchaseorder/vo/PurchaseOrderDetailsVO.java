package cn.iocoder.yudao.module.pss.controller.admin.purchaseorder.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

/**
 * @author Administrator
 * @date 2025/5/20 14:43
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class PurchaseOrderDetailsVO extends PurchaseOrderVO {

    @Schema(description = "物料详情id")
    private Long detailsId;

    @Schema(description = "物料编码")
    private String materialCode;

    @Schema(description = "物料名称")
    private String materialName;

    @Schema(description = "鲜/冻品")
    private String freshType;

    @Schema(description = "鲜/冻品")
    private String freshTypeName;

    @Schema(description = "类别")
    private String originType;

    @Schema(description = "类别")
    private String originTypeName;

    @Schema(description = "生产商名称")
    private String manufacturerName;

    @Schema(description = "生产商编码")
    private String manufacturerCode;

    @Schema(description = " 品牌")
    private String brand;

    @Schema(description = " 型号")
    private String model;

    @Schema(description = " 规格")
    private String spec;

    @Schema(description = " 产地")
    private String origin;

    @Schema(description = "计划数量")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "0.00")
    private BigDecimal quantity;

    @Schema(description = " 数量单位")
    private String unitName;

    @Schema(description = "计划件数")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "0.00")
    private BigDecimal piecesQty;

    @Schema(description = "件数单位")
    private String piecesUnitName;

    @Schema(description = " 计划到货日期")
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private String arrivalDate;

    @Schema(description = "单价（含税）")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "0.00")
    private BigDecimal taxPrice;

    @Schema(description = "总金额（含税）")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "0.00")
    private BigDecimal totalPriceIncludeTax;

    @Schema(description = "税率（%）")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "0.00")
    private BigDecimal taxRate;

    @Schema(description = "总金额（不含税）")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "0.00")
    private BigDecimal totalPriceExcludeTax;

    @Schema(description = "税金")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "0.00")
    private BigDecimal tax;

    @Schema(description = "备注")
    private String description;

    @Schema(description = "上次到货时间")
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private String lastDeliveryDate;

    @Schema(description = "入库数量")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "0.00")
    private BigDecimal storeQty;

    @Schema(description = "入库件数")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "0.00")
    private BigDecimal storePiecesQty;

    @Schema(description = "入库数量差异")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "0.00")
    private BigDecimal storeQtyDiff;

    @Schema(description = "入库件数差异")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "0.00")
    private BigDecimal storePiecesQtyDiff;

    @Schema(description = "退货数量")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "0.00")
    private BigDecimal returnQty;

    @Schema(description = "退货件数")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "0.00")
    private BigDecimal returnPiecesQty;

    @Schema(description = "启用批次管理")
    private String batchEnable;

}
