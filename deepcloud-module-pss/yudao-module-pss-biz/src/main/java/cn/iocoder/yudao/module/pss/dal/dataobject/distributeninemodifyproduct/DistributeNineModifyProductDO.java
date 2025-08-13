package cn.iocoder.yudao.module.pss.dal.dataobject.distributeninemodifyproduct;

import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

/**
 * 九点配调整商品编码 DO
 *
 * @author 超级管理员
 */
@TableName("pss_distribute_nine_modify_product")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DistributeNineModifyProductDO extends BaseDO {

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
     * 调整商品编码
     */
    private String productCode;
    /**
     * 版本号
     */
    private Integer version;

}