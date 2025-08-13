package cn.iocoder.yudao.module.pss.controller.admin.inventorydaysnapshot.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;

/**
 * @author Administrator
 */
@Schema(description = "管理后台 - 物料日盘库存量快照明细分页 Request VO")
@Data
@ExcelIgnoreUnannotated
public class InventoryDayCountDetailsRespVO {

    @Schema(description = "id")
    private Integer id;

    @Schema(description = "物料编码")
    @ExcelProperty("物料编码")
    private String materialCode;

    @Schema(description = "物料名称")
    @ExcelProperty("物料名称")
    private String materialName;

    @Schema(description = "合计数量")
    @ExcelProperty("合计数量")
    private BigDecimal materialQuantity;

    @Schema(description = "合计件数")
    @ExcelProperty("合计件数")
    private BigDecimal materialPiecesQty;

    @Schema(description = "仓库编码")
    @ExcelProperty("仓库编码")
    private String warehouseNo;

    @Schema(description = "仓库名称")
    @ExcelProperty("仓库名称")
    private String warehouseName;

    @Schema(description = "仓库盘点时间")
    @ExcelProperty("仓库盘点时间")
    private Date operationTime;

    @Schema(description = "仓库合计数量")
    @ExcelProperty("仓库合计数量")
    private BigDecimal warehouseQuantity;

    @Schema(description = "仓库合计件数")
    @ExcelProperty("仓库合计件数")
    private BigDecimal warehousePiecesQty;

    @Schema(description = "物料批次号")
    @ExcelProperty("物料批次号")
    private String batchNum;

    @Schema(description = "物料批次序号")
    @ExcelProperty("物料批次序号")
    private Integer batchIndex;

    @Schema(description = " 品牌")
    @ExcelProperty("品牌")
    private String brand;

    @Schema(description = " 型号")
    @ExcelProperty("型号")
    private String model;

    @Schema(description = " 规格")
    @ExcelProperty("规格")
    private String spec;

    @Schema(description = " 产地")
    @ExcelProperty("产地")
    private String origin;

    @Schema(description = "件数")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "0.00")
    @ExcelProperty("件数")
    private BigDecimal piecesQty;

    @Schema(description = "件数单位")
    @ExcelProperty("件数单位")
    private String piecesUnitName;

    @Schema(description = "数量")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "0.00")
    @ExcelProperty("数量")
    private BigDecimal quantity;

    @Schema(description = "数量单位")
    @ExcelProperty("数量单位")
    private String unitName;

    @Schema(description = "实盘件数")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "0.00")
    @ExcelProperty("实盘件数")
    private BigDecimal actualPiecesQty;

    @Schema(description = "实盘数量")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "0.00")
    @ExcelProperty("实盘数量")
    private BigDecimal actualQuantity;

    @Schema(description = "修改标识")
    private Boolean modifyFlag;

}
