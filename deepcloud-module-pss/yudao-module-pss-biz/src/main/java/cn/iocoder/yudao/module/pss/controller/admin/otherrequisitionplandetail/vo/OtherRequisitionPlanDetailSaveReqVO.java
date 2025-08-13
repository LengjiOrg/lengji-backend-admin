package cn.iocoder.yudao.module.pss.controller.admin.otherrequisitionplandetail.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @author Administrator
 */
@Schema(description = "管理后台 - 出库申请详情新增/修改 Request VO")
@Data
public class OtherRequisitionPlanDetailSaveReqVO {

    @Schema(description = "id")
    private Integer id;

    @Schema(description = "物料编码")
    private String materialCode;

    @Schema(description = "申请数量")
    private BigDecimal plannedQty;

    @Schema(description = "申请件数")
    private BigDecimal plannedPiecesQty;

}