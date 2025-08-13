package cn.iocoder.yudao.module.pss.controller.admin.inventory.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

/**
 * @author temol@sina.com
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class InventoryScaleVO {
    @Schema(description = "物料编码")
    private String materialCode;

    @Schema(description = "物料名称")
    private String materialName;

    @Schema(description = "物料批次号")
    private String batchNum;

    @Schema(description = "批次序号")
    private Integer batchIndex;

    @Schema(description = "库存数量")
    private BigDecimal quantity;

    @Schema(description = "库存件数")
    private BigDecimal piecesQty;

    @Schema(description = "数量单位")
    private String unitName;

    @Schema(description = "件数单位")
    private String piecesUnitName;

    @Schema(description = "品牌")
    private String brand;

    @Schema(description = "规格")
    private String spec;

    @Schema(description = "型号")
    private String model;

    @Schema(description = "产地")
    private String origin;

    @Schema(description = "库龄天数")
    private Integer inventoryAge;
}
