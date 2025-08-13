package cn.iocoder.yudao.module.pss.controller.admin.inventorydaysnapshot.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author cheng
 */
@Schema(description = "管理后台 - 物料日盘库存量快照明细分页 Request VO")
@Data
public class InventoryDaySnapshotReqVO {

    @Schema(description = "仓库名称")
    private String warehouseName;

    @Schema(description = "物料编码")
    private String materialCode;

    @Schema(description = "物料名称")
    private String materialName;

    @Schema(description = "物料批次号")
    private String batchNum;

    @Schema(description = " 品牌")
    private String brand;

    @Schema(description = " 型号")
    private String model;

    @Schema(description = " 规格")
    private String spec;

    @Schema(description = " 产地")
    private String origin;

    @Schema(description = "日盘业务时间")
    private String endDate;

    @Schema(description = "仓库编码")
    private String warehouseNo;

}