package cn.iocoder.yudao.module.pss.controller.admin.purchasedelivery.vo;

import cn.iocoder.yudao.module.pss.controller.admin.weightdetails.vo.WeightDetailsScaleVO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

/**
 * 采购到货单信息 - 秤端
 * @author Administrator
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class PurchaseDeliveryScaleVO {
    @Schema(description = "到货单号")
    private String deliveryNo;

    @Schema(description = "到货日期")
    private Date deliveryDate;

    @Schema(description = "物料编码")
    private String materialCode;

    @Schema(description = "物料名称")
    private String materialName;

    @Schema(description = "物料批次号")
    private String batchNum;

    @Schema(description = "批次序号")
    private Integer batchIndex;

    @Schema(description = "品牌")
    private String brand;

    @Schema(description = "型号")
    private String model;

    @Schema(description = "规格")
    private String spec;

    @Schema(description = "产地")
    private String origin;

    @Schema(description = "供应商名称")
    private String supplierName;

    @Schema(description = "供应商编码")
    private String supplierCode;

    @Schema(description = "计划到货数量")
    private BigDecimal plannedQty;

    @Schema(description = "计划到货件数")
    private BigDecimal plannedPiecesQty;

    @Schema(description = "数量单位")
    private String unitName;

    @Schema(description = "件数单位")
    private String piecesUnitName;

    @Schema(description = "已称重明细")
    private List<WeightDetailsScaleVO> weightList;
}
