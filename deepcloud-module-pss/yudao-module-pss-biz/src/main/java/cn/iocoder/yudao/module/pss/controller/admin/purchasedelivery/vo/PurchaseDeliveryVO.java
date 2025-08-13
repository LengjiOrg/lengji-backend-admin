package cn.iocoder.yudao.module.pss.controller.admin.purchasedelivery.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

/**
 * 供应商
 *
 * @author Administrator
 * @date 2025-05-19 11:44:56
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class PurchaseDeliveryVO {

    @Schema(description = "id")
    private Long id;

    @Schema(description = "计划到货日期")
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private String arrivalDate;

    @Schema(description = "实际到货日期")
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private String deliveryDate;

    @Schema(description = "到货单号")
    private String deliveryNo;

    @Schema(description = "单据状态")
    private String state;

    @Schema(description = "单据状态")
    private String stateName;

    @Schema(description = "入库完结状态")
    private String storeStatus;

    @Schema(description = "入库完结状态")
    private String storeStatusName;

    @Schema(description = "采购订单号")
    private String purchaseOrderNo;

    @Schema(description = "供应商编码")
    private String supplierCode;

    @Schema(description = "供应商名称")
    private String supplierName;

    @Schema(description = "物料编码")
    private String materialCode;

    @Schema(description = "物料名称")
    private String materialName;

    @Schema(description = "是否启用批次管理")
    private Boolean batchEnable;

    @Schema(description = "物料批次号")
    private String batchNum;

    @Schema(description = "批次序号")
    private Integer batchIndex;

    @Schema(description = "订单类型")
    private String orderType;

    @Schema(description = "鲜/冻品")
    private String freshType;

    @Schema(description = "鲜/冻品")
    private String freshTypeName;

    @Schema(description = "类别")
    private String originType;

    @Schema(description = "类别")
    private String originTypeName;

    @Schema(description = "生产商编号")
    private String manufacturerCode;

    @Schema(description = "生产商名称")
    private String manufacturerName;

    @Schema(description = "品牌")
    private String brand;

    @Schema(description = "型号")
    private String model;

    @Schema(description = "规格")
    private String spec;

    @Schema(description = "产地")
    private String origin;

    @Schema(description = "采购计划数量")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "0.00")
    private BigDecimal orderQuantity;

    @Schema(description = "采购计划件数")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "0.00")
    private BigDecimal orderPiecesQty;

    @Schema(description = "本次到货数量")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "0.00")
    private BigDecimal plannedQty;

    @Schema(description = "本次到货件数")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "0.00")
    private BigDecimal plannedPiecesQty;

    @Schema(description = "入库数量")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "0.00")
    private BigDecimal actualQty;

    @Schema(description = "入库件数")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "0.00")
    private BigDecimal actualPiecesQty;

    @Schema(description = "数量单位")
    private String unitName;

    @Schema(description = "件数单位")
    private String piecesUnitName;

    @Schema(description = "仓库编号")
    private String warehouseNo;

    @Schema(description = "入库仓库")
    private String warehouseName;

    @Schema(description = "备注")
    private String memo;

    @Schema(description = "工作流编号")
    private String processInstanceId;

    @Schema(description = "工作流状态")
    private Integer auditStatus;

    @Schema(description = "工作流状态")
    private String auditStatusName;

    @Schema(description = "处理按钮状态")
    private Boolean dealButtonFlag;

    @Schema(description = "撤回按钮状态")
    private Boolean recallButtonFlag;

    @Schema(description = "删除按钮状态")
    private Boolean deleteButtonFlag;

}
