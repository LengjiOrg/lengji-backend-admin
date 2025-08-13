package cn.iocoder.yudao.module.pss.dal.dataobject.purchasedelivery;

import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.math.BigDecimal;
import java.util.Date;

/**
 * 到货单DO
 *
 * @author Administrator
 */
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@TableName("pss_purchase_delivery")
public class PurchaseDeliveryDO extends BaseDO {

    @TableId(type = IdType.AUTO)
    private Long id;

    @Schema(description = "到货单号")
    private String deliveryNo;

    @Schema(description = "采购单号")
    private String purchaseOrderNo;

    @Schema(description = "供应商编码")
    private String supplierCode;

    @Schema(description = "物料编码")
    private String materialCode;

    @Schema(description = "物料批次号")
    private String batchNum;

    @Schema(description = "批次序号")
    private int batchIndex;

    @Schema(description = "品牌")
    private String brand;

    @Schema(description = "规格")
    private String spec;

    @Schema(description = "型号")
    private String model;

    @Schema(description = "产地")
    private String origin;

    @Schema(description = "计划数量")
    private BigDecimal plannedQty;

    @Schema(description = "计划件数")
    private BigDecimal plannedPiecesQty;

    @Schema(description = "入库仓库")
    private String warehouseNo;

    @Schema(description = "实际到货日期")
    private Date deliveryDate;

    @Schema(description = "单据状态")
    private String state;

    @Schema(description = "流程实例编号")
    private String processInstanceId;

    @Schema(description = "审批状态")
    private Integer auditStatus;

    @Schema(description = "实际到货数量")
    private BigDecimal actualQty;

    @Schema(description = "实际到货件数")
    private BigDecimal actualPiecesQty;

    @Schema(description = "备注")
    private String memo;

    @Schema(description = "入库完结状态")
    private String storeStatus;

    @Schema(description = "版本号")
    private Integer version;

}
