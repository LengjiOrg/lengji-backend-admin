package cn.iocoder.yudao.module.pss.dal.dataobject.inventorydaycount;

import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

/**
 * 节点库存盘点明细 DO
 *
 * @author 超级管理员
 */
@TableName("pss_inventory_day_count")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class InventoryDayCountDO extends BaseDO {

    /**
     * id
     */
    @TableId
    private Integer id;
    /**
     * 盘点日期
     */
    private String endDate;
    /**
     * 单据号
     */
    private String planNo;
    /**
     * 修改标识
     */
    private String modifyFlag;
    /**
     * 版本号
     */
    private Integer version;

}