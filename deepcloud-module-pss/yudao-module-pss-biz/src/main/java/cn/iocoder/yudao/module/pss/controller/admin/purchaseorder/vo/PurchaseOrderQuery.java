package cn.iocoder.yudao.module.pss.controller.admin.purchaseorder.vo;

import cn.iocoder.yudao.framework.common.pojo.PageParam;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

/**
 * 采购订单
 *
 * @author Administrator
 * @date 2025-05-19 11:44:56
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class PurchaseOrderQuery extends PageParam {

    @Schema(description = "订单id")
    private Long id;

    @Schema(description = "订单详情id")
    private Long detailId;

    @Schema(description = "订单号")
    private String orderNo;

    @Schema(description = "采购日期起")
    private String orderDateStart;

    @Schema(description = "采购日期止")
    private String orderDateEnd;

    @Schema(description = "订单类型")
    private String orderType;

    @Schema(description = "订单类型")
    private String orderTypeName;

    @Schema(description = "供应商编码")
    private String supplierCode;

    @Schema(description = "供应商名称")
    private String supplierName;

    @Schema(description = "订单结算方式")
    private String settlementType;

    @Schema(description = "订单结算方式")
    private String settlementTypeName;

    @Schema(description = "订单状态")
    private String state;

    @Schema(description = "订单状态")
    private String stateName;

    @Schema(description = "审批状态")
    private String auditStatus;

    @Schema(description = "审批状态")
    private String auditStatusName;

    @Schema(description = "物料编码")
    private String materialCode;

    @Schema(description = "物料名称")
    private String materialName;

    @Schema(description = "计划数量")
    private BigDecimal quantity;

    @Schema(description = "计划件数")
    private BigDecimal piecesQty;

    @Schema(description = " 计划到货日期起")
    private String arrivalDateStart;

    @Schema(description = " 计划到货日期止")
    private String arrivalDateEnd;

    @Schema(description = " 到货数量")
    private BigDecimal arrivalQuantity;

    @Schema(description = " 到货件数")
    private BigDecimal arrivalPiecesQty;

    @Schema(description = "件数单位")
    private String piecesUnitName;

    @Schema(description = " 数量单位")
    private String unitName;

    @Schema(description = " 品牌")
    private String brand;

    @Schema(description = " 型号")
    private String model;

    @Schema(description = " 规格")
    private String spec;

    @Schema(description = " 产地")
    private String origin;

    @Schema(description = "鲜冻品")
    private String freshType;

    @Schema(description = "鲜冻品")
    private String freshTypeName;

    @Schema(description = "类别")
    private String originType;

    @Schema(description = "类别")
    private String originTypeName;

    @Schema(description = "含税单价")
    private BigDecimal taxPrice;

    @Schema(description = "税率")
    private BigDecimal taxRate;

    @Schema(description = "备注")
    private String description;

    @Schema(description = "生产商编码")
    private String manufacturerCode;

    @Schema(description = "生产商名称")
    private String manufacturerName;

}
