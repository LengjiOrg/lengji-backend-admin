package cn.iocoder.yudao.module.pss.dal.dataobject.scaleinformation;

import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

/**
 * 秤基本信息 DO
 *
 * @author 超级管理员
 */
@TableName("pss_scale_information")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ScaleInformationDO extends BaseDO {

    /**
     * id
     */
    @TableId
    private Integer id;
    /**
     * 秤编号
     */
    private String scaleCode;
    /**
     * 描述信息
     */
    private String description;
    /**
     * 仓库编码列表
     */
    private String warehouses;
    /**
     * 版本号
     */
    private Integer version;

}