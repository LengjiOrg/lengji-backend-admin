package cn.iocoder.yudao.module.pss.dal.dataobject.inoutconfig;

import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

/**
 * 入库即出库设置 DO
 *
 * @author 超级管理员
 */
@TableName("pss_in_out_config")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class InOutConfigDO extends BaseDO {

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
     * 版本号
     */
    private Integer version;

}