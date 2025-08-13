package cn.iocoder.yudao.module.pss.dal.dataobject.distributenineexcludestore;

import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

/**
 * 九点配排除门店 DO
 *
 * @author 超级管理员
 */
@TableName("pss_distribute_nine_exclude_store")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DistributeNineExcludeStoreDO extends BaseDO {

    /**
     * id
     */
    @TableId
    private Integer id;
    /**
     * 九点配结果单号
     */
    private String resultNo;
    /**
     * 排除门店编码
     */
    private String storeCode;
    /**
     * 版本号
     */
    private Integer version;

}