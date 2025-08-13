package cn.iocoder.yudao.module.pss.controller.admin.warehousetransfer.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @author Administrator
 */
@Schema(description = "管理后台 - 调拨计划单新增/修改 Request VO")
@Data
public class WarehouseTransferSaveReqVO {

    @Schema(description = "自增主键")
    private Integer id;

    @Schema(description = "调拨日期")
    private String transferDate;

    @Schema(description = "物料编码")
    private String materialCode;

    @Schema(description = "物料名称")
    private String materialName;

    @Schema(description = "物料批次号")
    private String batchNum;

    @Schema(description = "供应商名称")
    private String supplierName;

    @Schema(description = "品牌")
    private String brand;

    @Schema(description = "型号")
    private String model;

    @Schema(description = "规格")
    private String spec;

    @Schema(description = "产地")
    private String origin;

    @Schema(description = "库存数量")
    private BigDecimal inventoryQuantity;

    @Schema(description = "库存件数")
    private BigDecimal inventoryPiecesQty;

    @Schema(description = "出库仓库编号")
    private String warehouseFrom;

    @Schema(description = "调拨出库仓库")
    private String warehouseFromName;

    @Schema(description = "计划调拨数量")
    private BigDecimal quantity;

    @Schema(description = "数量单位")
    private String unitName;

    @Schema(description = "计划调拨件数")
    private BigDecimal piecesQty;

    @Schema(description = "件数单位")
    private String piecesUnitName;

    @Schema(description = "调拨入库仓库")
    private String warehouseToName;

    @Schema(description = "入库仓库编号")
    private String warehouseTo;

    @Schema(description = "备注")
    private String memo;

}