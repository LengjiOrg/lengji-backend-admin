package cn.iocoder.yudao.module.pss.dal.dataobject.inventorydaysnapshot;

import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * 物料日盘库存量快照明细 DO
 *
 * @author 超级管理员
 */
@TableName("pss_inventory_day_snapshot")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class InventoryDaySnapshotDO extends BaseDO {

    /**
     * Id
     */
    @TableId
    private Integer id;
    /**
     * 版本号
     */
    private Integer version;
    /**
     * 日盘截止日期
     */
    private LocalDate endDate;
    /**
     * 物料编码
     */
    private String materialCode;
    /**
     * 物料批次号
     */
    private String batchNum;
    /**
     * 仓库编号
     */
    private String warehouseNo;
    /**
     * 库存数量
     */
    private BigDecimal quantity;
    /**
     * 库存件数
     */
    private BigDecimal piecesQty;
    /**
     * 日盘操作时间
     */
    private LocalDateTime operationTime;
    /**
     * 实盘件数
     */
    private BigDecimal actualPiecesQty;
    /**
     * 实盘数量
     */
    private BigDecimal actualQuantity;
    /**
     * 修改标识
     */
    private Boolean modifyFlag;
}