package cn.iocoder.yudao.module.pss.dal.dataobject.deliveryproofdocument;


import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

/**
 * 到货单证件信息 DO
 *
 * @author 芋道源码
 */
@TableName("pss_delivery_proof_document")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DeliveryProofDocumentDO extends BaseDO {

    @TableId
    private Integer id;

    @Schema(description = "到货单号")
    private String deliveryNo;

    @Schema(description = "采购订单号")
    private String purchaseOrderNo;

    @Schema(description = "附件信息")
    private String proofAttachment;

    @Schema(description = "单据状态")
    private String status;

    @Schema(description = "工作流编号")
    private String processInstanceId;

    @Schema(description = "工作流状态")
    private Integer auditStatus;

    @Schema(description = "鲜/冻品")
    private String freshType;

    @Schema(description = "类别")
    private String originType;

    @Schema(description = "版本号")
    private Integer version;

    @Schema(description = "历史工作流编号")
    private String originProcessInstanceId;

}