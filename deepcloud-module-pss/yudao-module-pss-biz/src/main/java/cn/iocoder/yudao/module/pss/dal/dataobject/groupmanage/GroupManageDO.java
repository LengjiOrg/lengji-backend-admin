package cn.iocoder.yudao.module.pss.dal.dataobject.groupmanage;

import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

/**
 * 分组管理 DO
 *
 * @author 超级管理员
 */
@TableName("pss_group_manage")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class GroupManageDO extends BaseDO {

    /**
     * id
     */
    @TableId
    private Integer id;
    /**
     * 分组名称
     */
    private String groupName;
    /**
     * 版本号
     */
    private Integer version;

}