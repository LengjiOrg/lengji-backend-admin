package cn.iocoder.yudao.module.pss.controller.admin.purchasereturn.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

/**
 * 采购退货单信息 - 秤端
 *
 * @author Administrator
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class PurchaseReturnBatchInfoVO {

    @Schema(description = "物料编码")
    private String materialCode;

    @Schema(description = "物料名称")
    private String materialName;

    @Schema(description = "物料批次号")
    private String batchNum;

    @Schema(description = "采购订单号")
    private String orderNo;

    @Schema(description = "供应商编码")
    private String supplierCode;

    @Schema(description = "供应商名称")
    private String supplierName;

    @Schema(description = "鲜/冻品")
    private String freshType;

    @Schema(description = "鲜/冻品")
    private String freshTypeName;

    @Schema(description = "类别")
    private String originType;

    @Schema(description = "类别")
    private String originTypeName;

    @Schema(description = "生产商名称")
    private String manufacturerName;

    @Schema(description = "生产商编码")
    private String manufacturerCode;

    @Schema(description = "品牌")
    private String brand;

    @Schema(description = "型号")
    private String model;

    @Schema(description = "规格")
    private String spec;

    @Schema(description = "产地")
    private String origin;

    @Schema(description = "到货日期")
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private String deliveryDate;

    @Schema(description = "到货单号")
    private String deliveryNo;

    @Schema(description = "入库仓库")
    private String warehouseName;

    @Schema(description = "仓库编码")
    private String warehouseNo;

    @Schema(description = "入库完结状态")
    private String storeStatus;

    @Schema(description = "入库完结状态")
    private String storeStatusName;

    @Schema(description = "采购计划数量")
    private BigDecimal orderQty;

    @Schema(description = "采购计划件数")
    private BigDecimal orderPiecesQty;

    @Schema(description = "入库数量")
    private BigDecimal deliveryQty;

    @Schema(description = "入库件数")
    private BigDecimal deliveryPiecesQty;

    @Schema(description = "库存数量")
    private BigDecimal inventoryQty;

    @Schema(description = "数量单位")
    private String unitName;

    @Schema(description = "库存件数")
    private BigDecimal inventoryPiecesQty;

    @Schema(description = "件数单位")
    private String piecesUnitName;

    @Schema(description = "退货日期")
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private String returnDate;

    @Schema(description = "计划退货数量")
    private BigDecimal quantity;

    @Schema(description = "计划退货件数")
    private BigDecimal piecesQty;

    @Schema(description = "备注")
    private String memo;

}
