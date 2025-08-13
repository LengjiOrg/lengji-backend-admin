package cn.iocoder.yudao.module.pss.dal.dataobject.scalegroupinformation;

import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

/**
 * 秤分组管理 DO
 *
 * @author 超级管理员
 */
@TableName("pss_scale_group_information")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ScaleGroupInformationDO extends BaseDO {

    /**
     * id
     */
    @TableId
    private Integer id;
    /**
     * 秤编码
     */
    private String scaleCode;
    /**
     * 分组名称
     */
    private String groupInfo;
    /**
     * 版本号
     */
    private Integer version;

}