package cn.iocoder.yudao.module.pss.dal.dataobject.distributeafternooninventory;

import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

import java.math.BigDecimal;

/**
 * 午配库存 DO
 *
 * @author 超级管理员
 */
@TableName("pss_distribute_afternoon_inventory")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DistributeAfternoonInventoryDO extends BaseDO {

    /**
     * id
     */
    @TableId
    private Integer id;
    /**
     * 午配库存单号
     */
    private String inventoryNo;
    /**
     * 日期
     */
    private String inventoryDate;
    /**
     * 午配库存合计金额（元）
     */
    private BigDecimal afternoonInventoryTotalAmount;
    /**
     * 版本号
     */
    private Integer version;

}