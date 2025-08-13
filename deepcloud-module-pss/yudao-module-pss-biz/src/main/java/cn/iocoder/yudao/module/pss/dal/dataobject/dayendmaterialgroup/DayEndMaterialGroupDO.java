package cn.iocoder.yudao.module.pss.dal.dataobject.dayendmaterialgroup;

import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

/**
 * 日盘点物料分组 DO
 *
 * @author 超级管理员
 */
@TableName("pss_day_end_material_group")
@Data
public class DayEndMaterialGroupDO extends BaseDO {

    /**
     * Id
     */
    @TableId
    private Integer id;
    /**
     * 分组id
     */
    private Integer groupId;
    /**
     * 仓库编号
     */
    private String warehouseNo;
    /**
     * 物料编码
     */
    private String materialCode;
    /**
     * 版本号
     */
    private Integer version;

}