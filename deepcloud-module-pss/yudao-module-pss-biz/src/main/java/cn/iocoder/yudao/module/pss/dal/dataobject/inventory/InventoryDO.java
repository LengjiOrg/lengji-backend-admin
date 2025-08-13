package cn.iocoder.yudao.module.pss.dal.dataobject.inventory;

import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import java.math.BigDecimal;
import java.math.BigDecimal;
import com.baomidou.mybatisplus.annotation.*;
import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;

/**
 * 物料库存 DO
 *
 * @author 芋道源码
 */
@TableName("pss_inventory")
@KeySequence("pss_inventory_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class InventoryDO extends BaseDO {

    /**
     * 自增主键
     */
    @TableId
    private Integer id;
    /**
     * 版本号
     */
    private Integer version;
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

}