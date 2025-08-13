package cn.iocoder.yudao.module.pss.controller.admin.purchaseorder.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

/**
 * 采购订单
 *
 * @author Administrator
 * @date 2025-05-19 11:44:56
 */
@Data
public class PurchaseOrderUpdateBO extends PurchaseOrderAddBO {

    /**
     * 订单类型
     */
    @NotNull(message = "订单id不能为空")
    @Schema(description = "订单id")
    private Long id;

}
