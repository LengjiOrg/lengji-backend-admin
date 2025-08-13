package cn.iocoder.yudao.module.pss.controller.admin.purchasedelivery.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;

/**
 * 到货单
 *
 * @author Administrator
 * @date 2025-05-19 11:44:56
 */
@Data
public class PurchaseDeliveryUpdateBO {

    @Schema(description = "到货单id")
    private Long id;

    @Schema
    private String processInstanceId;

    @Schema(description = "实际到货日期")
    private Date deliveryDate;

    @Schema(description = "品牌")
    private String brand;

    @Schema(description = "型号")
    private String model;

    @Schema(description = "规格")
    private String spec;

    @Schema(description = "产地")
    private String origin;

    @Schema(description = "本次到货数量")
    private BigDecimal plannedQty;

    @Schema(description = "本次到货件数")
    private BigDecimal plannedPiecesQty;

    @Schema(description = "入库仓库")
    private String warehouseNo;

    @Schema(description = "备注")
    private String memo;

    @Schema(description = "审批状态")
    private Integer auditStatus;

}
