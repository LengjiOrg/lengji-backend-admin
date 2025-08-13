package cn.iocoder.yudao.module.pss.controller.admin.otherrequisitionplandetail.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @author Administrator
 */
@Schema(description = "管理后台 - 出库申请详情 Response VO")
@Data
public class OtherRequisitionPlanDetailRespVO {

    @Schema(description = "Id")
    private Integer id;

    @Schema(description = "申请单号")
    private String requisitionNo;

    @Schema(description = "物料编码")
    private String materialCode;

    @Schema(description = "物料名称")
    private String materialName;

    @Schema(description = "申请数量")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "0.00")
    private BigDecimal plannedQty;

    @Schema(description = "申请件数")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "0.00")
    private BigDecimal plannedPiecesQty;

    @Schema(description = "实称数量")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "0.00")
    private BigDecimal actualQty;

    @Schema(description = "数量单位")
    private String unitName;

    @Schema(description = "实称件数")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "0.00")
    private BigDecimal actualPiecesQty;

    @Schema(description = "件数单位")
    private String piecesUnitName;

    @Schema(description = "是否完结")
    private String storeStatus;

    @Schema(description = "是否完结")
    private String storeStatusName;

}