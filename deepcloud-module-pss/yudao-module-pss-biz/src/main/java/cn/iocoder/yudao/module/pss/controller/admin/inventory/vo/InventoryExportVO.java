package cn.iocoder.yudao.module.pss.controller.admin.inventory.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import com.alibaba.excel.annotation.format.NumberFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @author Administrator
 */
@Schema(description = "管理后台 - 物料库存 Response VO")
@Data
public class InventoryExportVO {

    @Schema(description = "物料编码")
    @ExcelProperty("物料编码")
    private String materialCode;

    @Schema(description = "物料名称")
    @ExcelProperty("物料名称")
    private String materialName;

    @Schema(description = "合计数量")
    @ExcelProperty("合计数量")
    @NumberFormat("0.00")
    private BigDecimal materialTotalQuantity;

    @Schema(description = "合计件数")
    @ExcelProperty("合计件数")
    private BigDecimal materialTotalPiecesQty;

    @Schema(description = "仓库编码")
    @ExcelProperty("仓库编码")
    private String warehouseNo;

    @Schema(description = "仓库名称")
    @ExcelProperty("仓库名称")
    private String warehouseName;

    @Schema(description = "仓库合计数量")
    @ExcelProperty("仓库合计数量")
    @NumberFormat("0.00")
    private BigDecimal warehouseTotalQuantity;

    @Schema(description = "仓库合计件数")
    @ExcelProperty("仓库合计件数")
    @NumberFormat("0.00")
    private BigDecimal warehouseTotalPiecesQty;

    @Schema(description = "物料批次号")
    @ExcelProperty("物料批次号")
    private String batchNum;

    @Schema(description = "物料批次序号")
    @ExcelProperty("物料批次序号")
    private String batchIndex;

    @Schema(description = "采购订单号")
    @ExcelProperty("采购订单号")
    private String purchaseOrderNo;

    @Schema(description = "到货单号")
    @ExcelProperty("到货单号")
    private String deliveryNo;

    @Schema(description = "供应商名称")
    @ExcelProperty("供应商名称")
    private String supplierName;

    @Schema(description = "供应商编码")
    @ExcelProperty("供应商编码")
    private String supplierCode;

    @Schema(description = "生产商名称")
    @ExcelProperty("生产商名称")
    private String manufacturerName;

    @Schema(description = "生产商编码")
    @ExcelProperty("生产商编码")
    private String manufacturerCode;

    @Schema(description = "品牌")
    @ExcelProperty("品牌")
    private String brand;

    @Schema(description = "型号")
    @ExcelProperty("型号")
    private String model;

    @Schema(description = "规格")
    @ExcelProperty("规格")
    private String spec;

    @Schema(description = "产地")
    @ExcelProperty("产地")
    private String origin;

    @Schema(description = "批次库存数量")
    @ExcelProperty("批次库存数量")
    @NumberFormat("0.00")
    private BigDecimal quantity;

    @Schema(description = "数量单位")
    @ExcelProperty("数量单位")
    private String unitName;

    @Schema(description = "批次库存件数")
    @ExcelProperty("批次库存件数")
    @NumberFormat("0.00")
    private BigDecimal piecesQty;

    @Schema(description = "件数单位")
    @ExcelProperty("件数单位")
    private String piecesUnitName;

    @Schema(description = "库龄")
    @ExcelProperty("库龄")
    private Integer stockAge;

}