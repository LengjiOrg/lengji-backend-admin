package cn.iocoder.yudao.module.pss.controller.admin.inventorydaysnapshot.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @author Administrator
 */
@Schema(description = "管理后台 - 物料日盘库存量快照明细分页 Request VO")
@Data
public class InventoryDaySnapshotRespInfoVO {

    @Schema(description = "物料编码")
    @ExcelProperty("物料编码")
    private String materialCode;

    @Schema(description = "物料名称")
    @ExcelProperty("物料名称")
    private String materialName;

    @Schema(description = "物料批次号")
    @ExcelProperty("物料批次号")
    private String batchNum;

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

    @Schema(description = "现存数量")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "0.00")
    @ExcelProperty("现存数量")
    private BigDecimal quantity;

    @Schema(description = "数量单位")
    @ExcelProperty("数量单位")
    private String unitName;

    @Schema(description = "现存件数")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "0.00")
    @ExcelProperty("现存件数")
    private BigDecimal piecesQty;

    @Schema(description = "件数单位")
    @ExcelProperty("件数单位")
    private String piecesUnitName;

}
