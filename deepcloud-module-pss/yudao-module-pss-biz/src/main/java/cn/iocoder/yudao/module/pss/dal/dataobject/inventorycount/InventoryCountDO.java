package cn.iocoder.yudao.module.pss.dal.dataobject.inventorycount;

import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

/**
 * 仓库盘点任务 DO
 *
 * @author 超级管理员
 */
@TableName("pss_inventory_count")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class InventoryCountDO extends BaseDO {

    /**
     * id
     */
    @TableId
    private Long id;
    /**
     * 任务编号
     */
    private String taskNo;
    /**
     * 工单编号
     */
    private String planNo;
    /**
     * 仓库编码
     */
    private String warehouseNo;
    /**
     * 任务状态
     */
    private String state;
    /**
     * 版本号
     */
    private Integer version;

}