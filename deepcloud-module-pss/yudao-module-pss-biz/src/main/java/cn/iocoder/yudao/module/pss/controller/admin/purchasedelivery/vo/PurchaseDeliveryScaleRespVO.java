package cn.iocoder.yudao.module.pss.controller.admin.purchasedelivery.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 采购到货单信息 - 秤端
 * @author Administrator
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class PurchaseDeliveryScaleRespVO extends PurchaseDeliveryScaleVO{

    @Schema(description = "是否启用批次管理")
    private Boolean batchEnable;

    @Schema(description = "入库配置")
    private String inboundConfig;

    @Schema(description = "审批状态")
    private Integer auditStatus;

}
