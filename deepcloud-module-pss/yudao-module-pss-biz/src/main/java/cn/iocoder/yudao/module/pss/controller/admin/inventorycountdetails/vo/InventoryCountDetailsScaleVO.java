package cn.iocoder.yudao.module.pss.controller.admin.inventorycountdetails.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;

/**
 * @author Administrator
 */
@Schema(description = "管理后台 - 仓库盘点物料明细 Response VO")
@Data
public class InventoryCountDetailsScaleVO {

    @Schema(description = "任务编号")
    private String taskNo;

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

    @Schema(description = "库存数量")
    private BigDecimal quantity;

    @Schema(description = "库存件数")
    private BigDecimal piecesQty;

    @Schema(description = "盘点数量")
    private BigDecimal countQty;

    @Schema(description = "盘点件数")
    private BigDecimal countPiecesQty;

    @Schema(description = "盘点时间")
    private Date countTime;

    @Schema(description = "盘点秤编号")
    private String scaleCode;

    @Schema(description = "盘点操作人员")
    private String operatorId;

}