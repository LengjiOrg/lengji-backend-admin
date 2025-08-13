package cn.iocoder.yudao.module.pss.controller.admin.purchaseorder.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.alibaba.excel.annotation.format.NumberFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @author Administrator
 */
@Schema(description = "管理后台 - 采购订单 Export VO")
@Data
@ExcelIgnoreUnannotated
public class PurchaseOrderExportVO {

    @Schema(description = "采购订单号")
    @ExcelProperty("采购订单号")
    private String orderNo;

    @Schema(description = "采购日期")
    @ExcelProperty("采购日期")
    private String orderDate;

    @Schema(description = "订单类型")
    @ExcelProperty("订单类型")
    private String orderTypeName;

    @Schema(description = "订单结算方式")
    @ExcelProperty("订单结算方式")
    private String settlementTypeName;

    @Schema(description = "订单状态")
    @ExcelProperty("订单状态")
    private String stateName;

    @Schema(description = "审核状态")
    @ExcelProperty("审核状态")
    private String auditStatusName;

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

    @Schema(description = "计划数量")
    @ExcelProperty("计划数量")
    @NumberFormat("0.00")
    private BigDecimal quantity;

    @Schema(description = "数量单位")
    @ExcelProperty("数量单位")
    private String unitName;

    @Schema(description = "计划件数")
    @ExcelProperty("计划件数")
    @NumberFormat("0.00")
    private BigDecimal piecesQty;

    @Schema(description = "件数单位")
    @ExcelProperty("件数单位")
    private String piecesUnitName;

    @Schema(description = "计划到货日期")
    @ExcelProperty("计划到货日期")
    private String arrivalDate;

    @Schema(description = "备注")
    @ExcelProperty("备注")
    private String description;

    @Schema(description = "上次到货时间")
    @ExcelProperty("上次到货时间")
    private String lastDeliveryDate;

    @Schema(description = "入库数量")
    @ExcelProperty("入库数量")
    @NumberFormat("0.00")
    private BigDecimal storeQty;

    @Schema(description = "入库件数")
    @ExcelProperty("入库件数")
    @NumberFormat("0.00")
    private BigDecimal storePiecesQty;

    @Schema(description = "入库数量差异")
    @ExcelProperty("入库数量差异")
    @NumberFormat("0.00")
    private BigDecimal storeQtyDiff;

    @Schema(description = "入库件数差异")
    @ExcelProperty("入库件数差异")
    @NumberFormat("0.00")
    private BigDecimal storePiecesQtyDiff;

    @Schema(description = "退货数量")
    @ExcelProperty("退货数量")
    @NumberFormat("0.00")
    private BigDecimal returnQty;

    @Schema(description = "退货件数")
    @ExcelProperty("退货件数")
    @NumberFormat("0.00")
    private BigDecimal returnPiecesQty;
    
}