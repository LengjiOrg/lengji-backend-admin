package cn.iocoder.yudao.module.pss.controller.admin.inventory.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @author Administrator
 */
@Schema(description = "管理后台 - 物料库存 Response VO")
@Data
public class InventoryRespVO {

    @Schema(description = "自增主键")
    private Integer id;

    @Schema(description = "物料分类编码")
    private String classification;

    @Schema(description = "物料编码")
    private String materialCode;

    @Schema(description = "物料名称")
    private String materialName;

    @Schema(description = "物料简称")
    private String alias;

    @Schema(description = "合计数量")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "0.00")
    private BigDecimal materialTotalQuantity;

    @Schema(description = "合计件数")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "0.00")
    private BigDecimal materialTotalPiecesQty;

    @Schema(description = "仓库编码")
    private String warehouseNo;

    @Schema(description = "仓库名称")
    private String warehouseName;

    @Schema(description = "仓库合计数量")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "0.00")
    private BigDecimal warehouseTotalQuantity;

    @Schema(description = "仓库合计件数")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "0.00")
    private BigDecimal warehouseTotalPiecesQty;

    @Schema(description = "物料批次号")
    private String batchNum;

    @Schema(description = "物料批次序号")
    private String batchIndex;

    @Schema(description = "采购订单号")
    private String purchaseOrderNo;

    @Schema(description = "到货单号")
    private String deliveryNo;

    @Schema(description = "供应商名称")
    private String supplierName;

    @Schema(description = "供应商编码")
    private String supplierCode;

    @Schema(description = "生产商名称")
    private String manufacturerName;

    @Schema(description = "生产商编码")
    private String manufacturerCode;

    @Schema(description = "品牌")
    private String brand;

    @Schema(description = "型号")
    private String model;

    @Schema(description = "规格")
    private String spec;

    @Schema(description = "产地")
    private String origin;

    @Schema(description = "批次库存数量")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "0.00")
    private BigDecimal quantity;

    @Schema(description = "数量单位")
    private String unitName;

    @Schema(description = "批次库存件数")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "0.00")
    private BigDecimal piecesQty;

    @Schema(description = "件数单位")
    private String piecesUnitName;

    @Schema(description = "库龄")
    private Integer stockAge;

    @Schema(description = "采购计划数量")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "0.00")
    private BigDecimal purchaseQuantity;

    @Schema(description = "采购计划件数")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "0.00")
    private BigDecimal purchasePiecesQty;

    @Schema(description = "入库数量")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "0.00")
    private BigDecimal actualQty;

    @Schema(description = "入库件数")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "0.00")
    private BigDecimal actualPiecesQty;

    @Schema(description = "到货日期")
    private String deliveryDate;

    @Schema(description = "入库仓库编码")
    private String deliveryWarehouseNo;

    @Schema(description = "入库仓库名称")
    private String deliveryWarehouseName;

    @Schema(description = "入库完结状态")
    private String storeStatus;

    @Schema(description = "入库完结状态")
    private String storeStatusName;

}