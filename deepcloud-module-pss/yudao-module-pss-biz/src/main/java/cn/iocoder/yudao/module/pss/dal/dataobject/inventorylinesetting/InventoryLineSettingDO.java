package cn.iocoder.yudao.module.pss.dal.dataobject.inventorylinesetting;

import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

/**
 * 库存红黄线设置 DO
 *
 * @author 超级管理员
 */
@TableName("pss_inventory_line_setting")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class InventoryLineSettingDO extends BaseDO {

    /**
     * id
     */
    @TableId
    private Integer id;
    /**
     * 物料编码
     */
    private String materialCode;
    /**
     * 库存黄线（天）
     */
    private Integer yellowLine;
    /**
     * 库存红线（天）
     */
    private Integer redLine;
    /**
     * 版本号
     */
    private Integer version;

}