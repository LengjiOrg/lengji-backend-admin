package cn.iocoder.yudao.module.pss.dal.dataobject.inventorycountdetails;

import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

import java.math.BigDecimal;
import java.util.Date;

/**
 * 仓库盘点物料明细 DO
 *
 * @author 超级管理员
 */
@TableName("pss_inventory_count_details")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class InventoryCountDetailsDO extends BaseDO {

    /**
     * id
     */
    @TableId
    private Long id;
    /**
     * 盘点任务编号
     */
    private String taskNo;
    /**
     * 物料编码
     */
    private String materialCode;
    /**
     * 物料批次号
     */
    private String batchNum;
    /**
     * 库存数量
     */
    private BigDecimal quantity;
    /**
     * 库存件数
     */
    private BigDecimal piecesQty;
    /**
     * 是否实盘
     */
    private Boolean isCount;
    /**
     * 盘点数量
     */
    private BigDecimal countQty;
    /**
     * 盘点件数
     */
    private BigDecimal countPiecesQty;
    /**
     * 盘点时间
     */
    private Date countTime;
    /**
     * 秤编号
     */
    private String scaleCode;
    /**
     * 操作员
     */
    private String operatorId;
    /**
     * 版本号
     */
    private Integer version;

}