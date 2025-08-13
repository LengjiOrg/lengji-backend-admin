package cn.iocoder.yudao.module.pss.controller.admin.warehousetransfer.vo;

import cn.iocoder.yudao.module.pss.controller.admin.weightdetails.vo.WeightDetailsScaleVO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.List;

/**
 * 调拨计划单
 *
 * @author temol@sina.com
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class WarehouseTransferScaleVO {
    @Schema(description = "调拨单号")
    private String transferNo;

    @Schema(description = "物料编码")
    private String materialCode;

    @Schema(description = "物料名称")
    private String materialName;

    @Schema(description = "物料批次号")
    private String batchNum;

    @Schema(description = "批次序号")
    private Integer batchIndex;

    @Schema(description = "品牌")
    private String brand;

    @Schema(description = "型号")
    private String model;

    @Schema(description = "规格")
    private String spec;

    @Schema(description = "产地")
    private String origin;

    @Schema(description = "计划调拨数量")
    private BigDecimal quantity;

    @Schema(description = "计划调拨件数")
    private BigDecimal piecesQty;

    @Schema(description = "数量单位")
    private String unitName;

    @Schema(description = "件数单位")
    private String piecesUnitName;

    @Schema(description = "出库仓库编号")
    private String fromWarehouse;

    @Schema(description = "出库仓库名称")
    private String fromWarehouseName;

    @Schema(description = "入库仓库编号")
    private String toWarehouse;

    @Schema(description = "入库仓库名称")
    private String toWarehouseName;

    @Schema(description = "已称重明细")
    private List<WeightDetailsScaleVO> weightList;
}
