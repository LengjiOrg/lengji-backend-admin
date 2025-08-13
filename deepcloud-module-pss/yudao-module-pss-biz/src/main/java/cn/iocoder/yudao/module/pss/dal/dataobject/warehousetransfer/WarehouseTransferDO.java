package cn.iocoder.yudao.module.pss.dal.dataobject.warehousetransfer;

import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.math.BigDecimal;

/**
 * 调拨计划单 DO
 *
 * @author 芋道源码
 */
@TableName("pss_warehouse_transfer")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class WarehouseTransferDO extends BaseDO {

    @TableId
    private Integer id;

    @Schema(description = "调拨单号")
    private String transferNo;

    @Schema(description = "调拨日期")
    private String transferDate;

    @Schema(description = "物料批次号")
    private String batchNum;

    @Schema(description = "物料编码")
    private String materialCode;

    @Schema(description = "出库仓库编号")
    private String warehouseFrom;

    @Schema(description = "入库仓库编号")
    private String warehouseTo;

    @Schema(description = "库存数量")
    private BigDecimal inventoryQuantity;

    @Schema(description = "库存件数")
    private BigDecimal inventoryPiecesQty;

    @Schema(description = "计划数量")
    private BigDecimal quantity;

    @Schema(description = "计划件数")
    private BigDecimal piecesQty;

    @Schema(description = "单据状态")
    private String state;

    @Schema(description = "实际数量")
    private BigDecimal actualQty;

    @Schema(description = "实际件数")
    private BigDecimal actualPiecesQty;

    @Schema(description = "备注")
    private String memo;

    @Schema(description = "版本号")
    private Integer version;

}