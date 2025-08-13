package cn.iocoder.yudao.module.pss.dal.dataobject.distributeafternooninventorydetails;

import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

import java.math.BigDecimal;

/**
 * 午配库存明细 DO
 *
 * @author 超级管理员
 */
@TableName("pss_distribute_afternoon_inventory_details")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DistributeAfternoonInventoryDetailsDO extends BaseDO {

    /**
     * id
     */
    @TableId
    private Integer id;
    /**
     * 午配结果单号
     */
    private String inventoryNo;
    /**
     * 商品编码
     */
    private String productCode;
    /**
     * 单价（元）
     */
    private BigDecimal saleAmount;
    /**
     * 午配库存
     */
    private BigDecimal afternoonInventory;
    /**
     * 预留量
     */
    private BigDecimal reservedQuantity;
    /**
     * 实际分配库存
     */
    private BigDecimal actualDistributeInventory;
    /**
     * 午配库存金额（元）
     */
    private BigDecimal afternoonInventoryAmount;
    /**
     * 版本号
     */
    private Integer version;

}