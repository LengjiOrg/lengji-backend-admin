package cn.iocoder.yudao.module.pss.controller.admin.inventorycountdetails.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * @author Administrator
 */
@Schema(description = "管理后台 - 仓库盘点物料明细新增/修改 Request VO")
@Data
public class InventoryCountDetailsSaveReqVO {

    @Schema(description = "id")
    private Long id;

    @Schema(description = "盘点数量")
    private BigDecimal countQty;

    @Schema(description = "盘点件数")
    private BigDecimal countPiecesQty;

    @Schema(description = "操作员")
    private String operatorId;

    @Schema(description = "秤编号")
    private String scaleCode;

    @Schema(description = "盘点时间")
    private LocalDateTime countTime;

}