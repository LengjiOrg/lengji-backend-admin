package cn.iocoder.yudao.module.pss.controller.admin.purchasereturn.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.alibaba.excel.annotation.format.NumberFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @author Administrator
 */
@Schema(description = "管理后台 - 采购退货单 Response VO")
@Data
@ExcelIgnoreUnannotated
public class PurchaseReturnExportVO {

    @Schema(description = "退货日期")
    @ExcelProperty("退货日期")
    private String returnDate;

    @Schema(description = "退货单号")
    @ExcelProperty("退货单号")
    private String returnNo;

    @Schema(description = "退货完结状态")
    @ExcelProperty("退货完结状态")
    private String stateName;

    @Schema(description = "采购订单号")
    @ExcelProperty("采购订单号")
    private String orderNo;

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

    @Schema(description = "生产商名称")
    @ExcelProperty("生产商名称")
    private String manufacturerName;

    @Schema(description = "生产商编号")
    @ExcelProperty("生产商编号")
    private String manufacturerCode;

    @Schema(description = "鲜/冻品")
    @ExcelProperty("鲜/冻品")
    private String freshTypeName;

    @Schema(description = "类别")
    @ExcelProperty("类别")
    private String originTypeName;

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

    @Schema(description = "到货日期")
    @ExcelProperty("到货日期")
    private String deliveryDate;

    @Schema(description = "入库仓库")
    @ExcelProperty("入库仓库")
    private String warehouseName;

    @Schema(description = "仓库编码")
    @ExcelProperty("仓库编码")
    private String warehouseNo;

    @Schema(description = "入库完结状态")
    @ExcelProperty("入库完结状态")
    private String storeStatusName;

    @Schema(description = "采购计划数量")
    @ExcelProperty("采购计划数量")
    @NumberFormat("0.00")
    private BigDecimal orderQuantity;

    @Schema(description = "采购计划件数")
    @ExcelProperty("采购计划件数")
    @NumberFormat("0.00")
    private BigDecimal orderPiecesQty;

    @Schema(description = "入库数量")
    @ExcelProperty("入库数量")
    @NumberFormat("0.00")
    private BigDecimal deliveryActualQty;

    @Schema(description = "入库件数")
    @ExcelProperty("入库件数")
    @NumberFormat("0.00")
    private BigDecimal deliveryActualPiecesQty;

    @Schema(description = "库存数量")
    @ExcelProperty("库存数量")
    @NumberFormat("0.00")
    private BigDecimal inventoryQty;

    @Schema(description = "库存件数")
    @ExcelProperty("库存件数")
    @NumberFormat("0.00")
    private BigDecimal inventoryPiecesQty;

    @Schema(description = "计划退货量")
    @ExcelProperty("计划退货量")
    @NumberFormat("0.00")
    private BigDecimal quantity;

    @Schema(description = "计划退货件数")
    @ExcelProperty("计划退货件数")
    @NumberFormat("0.00")
    private BigDecimal piecesQty;

    @Schema(description = "实退数量")
    @ExcelProperty("实退数量")
    @NumberFormat("0.00")
    private BigDecimal actualQty;

    @Schema(description = "实退件数")
    @ExcelProperty("实退件数")
    @NumberFormat("0.00")
    private BigDecimal actualPiecesQty;

    @Schema(description = "备注")
    @ExcelProperty("备注")
    private String memo;

    @Schema(description = "修改人")
    @ExcelProperty("修改人")
    private String updater;

    @Schema(description = "创建人")
    @ExcelProperty("创建人")
    private String creator;

    @Schema(description = "修改时间")
    @ExcelProperty("修改时间")
    private String updateTime;

    @Schema(description = "创建时间")
    @ExcelProperty("创建时间")
    private String createTime;

}