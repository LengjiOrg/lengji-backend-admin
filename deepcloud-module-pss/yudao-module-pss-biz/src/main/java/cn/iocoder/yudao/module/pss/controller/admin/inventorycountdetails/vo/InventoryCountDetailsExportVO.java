package cn.iocoder.yudao.module.pss.controller.admin.inventorycountdetails.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;

/**
 * @author Administrator
 */
@Schema(description = "管理后台 - 仓库盘点物料明细 Response VO")
@Data
public class InventoryCountDetailsExportVO {

    @Schema(description = "仓库编码")
    @ExcelProperty("仓库编码")
    private String warehouseNo;

    @Schema(description = "仓库名称")
    @ExcelProperty("仓库名称")
    private String warehouseName;

    @Schema(description = "仓库盘点状态")
    @ExcelProperty("仓库盘点状态")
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

    @Schema(description = "供应商")
    @ExcelProperty("供应商")
    private String supplierName;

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

    @Schema(description = "库存数量")
    @ExcelProperty("库存数量")
    private BigDecimal quantity;

    @Schema(description = "数量单位")
    @ExcelProperty("数量单位")
    private String unitName;

    @Schema(description = "库存件数")
    @ExcelProperty("库存件数")
    private BigDecimal piecesQty;

    @Schema(description = "件数单位")
    @ExcelProperty("件数单位")
    private String piecesUnitName;

    @Schema(description = "盘点数量")
    @ExcelProperty("盘点数量")
    private BigDecimal countQty;

    @Schema(description = "盘点件数")
    @ExcelProperty("盘点件数")
    private BigDecimal countPiecesQty;

    @Schema(description = "操作员")
    @ExcelProperty("操作员")
    private String operatorId;

    @Schema(description = "秤编号")
    @ExcelProperty("秤编号")
    private String scaleCode;

    @Schema(description = "盘点时间")
    @ExcelProperty("盘点时间")
    private Date countTime;

}