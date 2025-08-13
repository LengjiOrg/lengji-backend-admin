package cn.iocoder.yudao.module.pss.controller.admin.inventorydaysnapshot.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @author cheng
 */
@Schema(description = "管理后台 - 物料日盘库存量快照明细分页 Request VO")
@Data
public class InventoryDaySnapshotUpdateVO {

    @Schema(description = "id")
    private Integer id;

    @Schema(description = "物料编号")
    private String materialCode;

    @Schema(description = "批次号")
    private String batchNum;

    @Schema(description = "仓库编号")
    private String warehouseNo;

    @Schema(description = "现存数量")
    private BigDecimal quantity;

    @Schema(description = "现存件数")
    private BigDecimal piecesQty;

    @Schema(description = "实盘件数")
    private BigDecimal actualPiecesQty;

    @Schema(description = "实盘数量")
    private BigDecimal actualQuantity;

    @Schema(description = "修改标识")
    private Boolean modifyFlag;

}