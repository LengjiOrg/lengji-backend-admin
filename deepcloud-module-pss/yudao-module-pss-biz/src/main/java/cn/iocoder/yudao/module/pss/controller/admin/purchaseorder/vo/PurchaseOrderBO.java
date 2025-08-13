package cn.iocoder.yudao.module.pss.controller.admin.purchaseorder.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;
import java.util.List;

import static cn.iocoder.yudao.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

/**
 * 采购订单
 *
 * @author Administrator
 * @date 2025-05-19 11:44:56
 */
@Data
public class PurchaseOrderBO {

    /**
     * id
     */
    @Schema(description = "id")
    private Long id;

    /**
     * 订单日期
     */
    @Schema(description = "订单日期")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private Date orderDate;

    /**
     * 订单类型
     */
    @Schema(description = "订单类型")
    private String orderType;

    /**
     * 供应商
     */
    @Schema(description = "供应商")
    private String supplierCode;

    /**
     * 订单id集合
     */
    private List<Long> idList;

}
