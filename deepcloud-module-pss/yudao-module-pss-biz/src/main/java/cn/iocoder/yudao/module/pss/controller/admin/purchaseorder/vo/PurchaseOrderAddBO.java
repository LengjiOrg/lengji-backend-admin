package cn.iocoder.yudao.module.pss.controller.admin.purchaseorder.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.List;

import static cn.iocoder.yudao.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

/**
 * 采购订单
 *
 * @author Administrator
 * @date 2025-05-19 11:44:56
 */
@Data
public class PurchaseOrderAddBO {

    /**
     * 订单日期
     */
    @NotNull(message = "订单日期不能为空")
    @Schema(description = "订单日期")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private String orderDate;

    /**
     * 订单类型
     */
    @NotNull(message = "订单类型不能为空")
    @Schema(description = "订单类型")
    private String orderType;

    /**
     * 供应商
     */
    @NotNull(message = "供应商不能为空")
    @Schema(description = "供应商")
    private String supplierCode;

    /**
     * 订单类型
     */
    @NotNull(message = "订单结算类型类型不能为空")
    @Schema(description = "订单结算类型")
    private String settlementType;

    /**
     * 物料明细
     */
    private List<PurchaseOrderDetailsBO> purchaseDetailsBoList;
}
