package cn.iocoder.yudao.module.pss.controller.admin.deliveryproofdocument.vo;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author Administrator
 */
@Schema(description = "管理后台 - 到货单证件信息新增/修改 Request VO")
@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class DeliveryProofDocumentSaveReqVO {

    @Schema(description = "自增主键")
    private Integer id;

    @Schema(description = "版本")
    private Integer version;

    @Schema(description = "到货单号")
    private String deliveryNo;

    @Schema(description = "采购订单号")
    private String purchaseOrderNo;

    @Schema(description = "附件信息")
    private String proofAttachment;

    @Schema(description = "单据状态")
    private Integer state;

    @Schema(description = "工作流编号", example = "3094")
    private String processInstanceId;

    @Schema(description = "工作流状态", example = "1")
    private String auditStatus;

    @Schema(description = "订单类型")
    private String orderType;

    @Schema(description = "鲜/冻品")
    private String freshType;

    @Schema(description = "类别")
    private String originType;

    @Schema(description = "是否猪产品类")
    private Boolean pigProduct;

}