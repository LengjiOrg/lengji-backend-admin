package cn.iocoder.yudao.module.pss.controller.admin.purchaseorder.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * 采购订单
 *
 * @author Administrator
 * @date 2025-05-19 11:44:56
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class PurchaseOrderVO {

    @Schema(description = "订单id")
    private Long id;

    @Schema(description = "采购订单号")
    private String orderNo;

    @Schema(description = "采购日期")
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private String orderDate;

    @Schema(description = "订单类型")
    private String orderType;

    @Schema(description = "订单类型")
    private String orderTypeName;

    @Schema(description = "订单结算方式")
    private String settlementType;

    @Schema(description = "订单结算方式")
    private String settlementTypeName;

    @Schema(description = "订单状态")
    private String state;

    @Schema(description = "订单状态")
    private String stateName;

    @Schema(description = "审核状态")
    private Integer auditStatus;

    @Schema(description = "审核状态")
    private String auditStatusName;

    @Schema(description = "供应商名称")
    private String supplierName;

    @Schema(description = "供应商编码")
    private String supplierCode;

    @Schema(description = "审核按钮状态")
    private Boolean auditButtonFlag;

    @Schema(description = "提交按钮状态")
    private Boolean submitButtonFlag;

    @Schema(description = "流程编号")
    private String processInstanceId;

    @Schema(description = "制单人")
    private String creator;

    @Schema(description = "物料详情")
    private List<PurchaseOrderDetailsVO> detailVOList;

}
