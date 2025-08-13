package cn.iocoder.yudao.module.pss.controller.admin.warehousetransfer.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import com.alibaba.excel.annotation.format.NumberFormat;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;

/**
 * @author Administrator
 */
@Schema(description = "管理后台 - 调拨计划单 Response VO")
@Data
public class WarehouseTransferExportVO {

    @Schema(description = "调拨单号")
    @ExcelProperty("调拨单号")
    private String transferNo;

    @Schema(description = "调拨日期")
    @ExcelProperty("调拨日期")
    private String transferDate;

    @Schema(description = "调拨状态")
    @ExcelProperty("调拨状态")
    private String stateName;

    @Schema(description = "物料编码")
    @ExcelProperty("物料编码")
    private String materialCode;

    @Schema(description = "物料名称")
    @ExcelProperty("物料名称")
    private String materialName;

    @Schema(description = "物料批次号")
    @ExcelProperty("物料批次号")
    private String batchNum;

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

    @Schema(description = "调拨出库仓库")
    @ExcelProperty("调拨出库仓库")
    private String warehouseFromName;

    @Schema(description = "调拨出库仓库编码")
    @ExcelProperty("调拨出库仓库编码")
    private String warehouseFrom;

    @Schema(description = "调拨入库仓库")
    @ExcelProperty("调拨入库仓库")
    private String warehouseToName;

    @Schema(description = "调拨入库仓库编码")
    @ExcelProperty("调拨入库仓库编码")
    private String warehouseTo;

    @Schema(description = "库存数量")
    @ExcelProperty("库存数量")
    @NumberFormat("0.00")
    private BigDecimal inventoryQty;

    @Schema(description = "数量单位")
    @ExcelProperty("数量单位")
    private String unitName;

    @Schema(description = "库存件数")
    @ExcelProperty("库存件数")
    @NumberFormat("0.00")
    private BigDecimal inventoryPiecesQty;

    @Schema(description = "件数单位")
    @ExcelProperty("件数单位")
    private String piecesUnitName;

    @Schema(description = "计划调拨数量")
    @ExcelProperty("计划调拨数量")
    @NumberFormat("0.00")
    private BigDecimal quantity;

    @Schema(description = "计划调拨件数")
    @ExcelProperty("计划调拨件数")
    @NumberFormat("0.00")
    private BigDecimal piecesQty;

    @Schema(description = "实际调拨数量")
    @ExcelProperty("实际调拨数量")
    @NumberFormat("0.00")
    private BigDecimal actualQty;

    @Schema(description = "实际调拨件数")
    @ExcelProperty("实际调拨件数")
    @NumberFormat("0.00")
    private BigDecimal actualPiecesQty;

    @Schema(description = "调拨差异数量")
    @ExcelProperty("调拨差异数量")
    @NumberFormat("0.00")
    private BigDecimal qtyDiff;

    @Schema(description = "备注")
    @ExcelProperty("备注")
    private String memo;

    @Schema(description = "创建人")
    @ExcelProperty("创建人")
    private String creator;

    @Schema(description = "创建时间")
    @ExcelProperty("创建时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss",  timezone = "GMT+8")
    private Date createTime;

    @Schema(description = "修改人")
    @ExcelProperty("修改人")
    private String updater;

    @Schema(description = "修改时间")
    @ExcelProperty("修改时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss",  timezone = "GMT+8")
    private Date updateTime;

}