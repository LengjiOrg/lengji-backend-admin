package cn.iocoder.yudao.module.pss.dal.dataobject.purchaseorderdetails;

import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.math.BigDecimal;

/**
 * 采购订单明细DO
 *
 * @author Administrator
 * @date 2025-05-19 11:44:56
 */
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@TableName("pss_purchase_order_details")
public class PurchaseOrderDetailsDO extends BaseDO {

    @TableId(type = IdType.AUTO)
    private Long id;

    @Schema(description = "采购订单号")
    private String orderNo;

    @Schema(description = "物料编码")
    private String materialCode;

    @Schema(description = "计划到货日期")
    private String arrivalDate;

    @Schema(description = "计划到货数量")
    private BigDecimal quantity;

    @Schema(description = "数量单位")
    private String unitName;

    @Schema(description = "计划到货件数")
    private BigDecimal piecesQty;

    @Schema(description = "件数单位")
    private String piecesUnitName;

    @Schema(description = "品牌")
    private String brand;

    @Schema(description = "规格")
    private String spec;

    @Schema(description = "型号")
    private String model;

    @Schema(description = "产地")
    private String origin;

    @Schema(description = "鲜/冻品")
    private String freshType;

    @Schema(description = "类别")
    private String originType;

    @Schema(description = "单价（含税）")
    private BigDecimal taxPrice;

    @Schema(description = "税率（%）")
    private BigDecimal taxRate;

    @Schema(description = "总金额（含税）")
    private BigDecimal totalPriceIncludeTax;

    @Schema(description = "总金额（不含税）")
    private BigDecimal totalPriceExcludeTax;

    @Schema(description = "税金")
    private BigDecimal tax;

    @Schema(description = "备注")
    private String description;

    @Schema(description = "生产商编码")
    private String manufacturerCode;

    @Schema(description = "版本号")
    private Integer version;

}
