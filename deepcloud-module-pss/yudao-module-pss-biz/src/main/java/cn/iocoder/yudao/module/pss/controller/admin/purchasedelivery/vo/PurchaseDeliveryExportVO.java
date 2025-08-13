package cn.iocoder.yudao.module.pss.controller.admin.purchasedelivery.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import com.alibaba.excel.annotation.format.NumberFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

/**
 * 到货单
 *
 * @author Administrator
 * @date 2025-05-19 11:44:56
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class PurchaseDeliveryExportVO {

    @Schema(description = "计划到货日期")
    @ExcelProperty("计划到货日期")
    private String arrivalDate;

    @Schema(description = "实际到货日期")
    @ExcelProperty("实际到货日期")
    private String deliveryDate;

    @Schema(description = "到货单号")
    @ExcelProperty("到货单号")
    private String deliveryNo;

    @Schema(description = "单据状态")
    @ExcelProperty("单据状态")
    private String stateName;

    @Schema(description = "入库完结状态")
    @ExcelProperty("入库完结状态")
    private String storeStatusName;

    @Schema(description = "采购订单号")
    @ExcelProperty("采购订单号")
    private String purchaseOrderNo;

    @Schema(description = "供应商名称")
    @ExcelProperty("供应商名称")
    private String supplierName;

    @Schema(description = "供应商编码")
    @ExcelProperty("供应商编码")
    private String supplierCode;

    @Schema(description = "物料编码")
    @ExcelProperty("物料编码")
    private String materialCode;

    @Schema(description = "物料名称")
    @ExcelProperty("物料名称")
    private String materialName;

    @Schema(description = "物料批次号")
    @ExcelProperty("物料批次号")
    private String batchNum;

    @Schema(description = "鲜/冻品")
    @ExcelProperty("鲜/冻品")
    private String freshTypeName;

    @Schema(description = "类别")
    @ExcelProperty("类别")
    private String originTypeName;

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

    @Schema(description = "采购计划数量")
    @ExcelProperty("采购计划数量")
    @NumberFormat("0.00")
    private BigDecimal orderQuantity;

    @Schema(description = "采购计划件数")
    @ExcelProperty("采购计划件数")
    @NumberFormat("0.00")
    private BigDecimal orderPiecesQty;

    @Schema(description = "本次到货数量")
    @ExcelProperty("本次到货数量")
    @NumberFormat("0.00")
    private BigDecimal plannedQty;

    @Schema(description = "本次到货件数")
    @ExcelProperty("本次到货件数")
    @NumberFormat("0.00")
    private BigDecimal plannedPiecesQty;

    @Schema(description = "入库数量")
    @ExcelProperty("入库数量")
    @NumberFormat("0.00")
    private BigDecimal actualQty;

    @Schema(description = "入库件数")
    @ExcelProperty("入库件数")
    @NumberFormat("0.00")
    private BigDecimal actualPiecesQty;

    @Schema(description = "数量单位")
    @ExcelProperty("数量单位")
    private String unitName;

    @Schema(description = "件数单位")
    @ExcelProperty("件数单位")
    private String piecesUnitName;

    @Schema(description = "入库仓库")
    @ExcelProperty("入库仓库")
    private String warehouseName;

    @Schema(description = "备注")
    @ExcelProperty("备注")
    private String memo;

}
