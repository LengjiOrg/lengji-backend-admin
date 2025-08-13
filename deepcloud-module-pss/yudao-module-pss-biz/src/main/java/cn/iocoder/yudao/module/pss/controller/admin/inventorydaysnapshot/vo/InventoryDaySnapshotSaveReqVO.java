package cn.iocoder.yudao.module.pss.controller.admin.inventorydaysnapshot.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * @author Administrator
 */
@Schema(description = "管理后台 - 物料日盘库存量快照明细新增/修改 Request VO")
@Data
public class InventoryDaySnapshotSaveReqVO {

    @Schema(description = "id")
    private Integer id;

    @Schema(description = "日盘截止日期")
    private LocalDateTime endDate;

    @Schema(description = "物料编码")
    private String materialCode;

    @Schema(description = "物料批次号")
    private String batchNum;

    @Schema(description = "仓库编号")
    private String warehouseNo;

    @Schema(description = "库存数量")
    private BigDecimal quantity;

    @Schema(description = "库存件数")
    private BigDecimal piecesQty;

    @Schema(description = "日盘操作时间")
    private LocalDateTime operationTime;

}