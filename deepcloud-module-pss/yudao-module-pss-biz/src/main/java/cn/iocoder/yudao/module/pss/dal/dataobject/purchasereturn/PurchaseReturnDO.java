package cn.iocoder.yudao.module.pss.dal.dataobject.purchasereturn;

import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.math.BigDecimal;

/**
 * 采购退货单 DO
 *
 * @author 芋道源码
 */
@TableName("pss_purchase_return")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PurchaseReturnDO extends BaseDO {

    @TableId
    private Integer id;

    @Schema(description = "退货单号")
    private String returnNo;

    @Schema(description = "到货单号")
    private String deliveryNo;

    @Schema(description = "物料编码")
    private String materialCode;

    @Schema(description = "物料批次号")
    private String batchNum;

    @Schema(description = "计划到货数量")
    private BigDecimal quantity;

    @Schema(description = "计划到货件数")
    private BigDecimal piecesQty;

    @Schema(description = "仓库编码")
    private String warehouseNo;

    @Schema(description = "退货日期")
    private String returnDate;

    @Schema(description = "单据状态")
    private String state;

    @Schema(description = "实际退货数量")
    private BigDecimal actualQty;

    @Schema(description = "实际退货件数")
    private BigDecimal actualPiecesQty;

    @Schema(description = "备注")
    private String memo;

    @Schema(description = "入库完结状态")
    private String storeStatus;

    @Schema(description = "入库数量")
    private BigDecimal deliveryQty;

    @Schema(description = "入库件数")
    private BigDecimal deliveryPiecesQty;

    @Schema(description = "库存数量")
    private BigDecimal inventoryQty;

    @Schema(description = "库存件数")
    private BigDecimal inventoryPiecesQty;

    @Schema(description = "版本")
    private Integer version;

}