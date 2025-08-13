package cn.iocoder.yudao.module.pss.dal.dataobject.productscale;

import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

/**
 * 成品单个称重 DO
 *
 * @author 超级管理员
 */
@TableName("pss_product_scale")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProductScaleDO extends BaseDO {

    /**
     * id
     */
    @TableId
    private Integer id;
    /**
     * 称重单号
     */
    private String scaleNo;
    /**
     * 日期
     */
    private String scaleDate;
    /**
     * 提交状态
     */
    private String state;
    /**
     * 版本号
     */
    private Integer version;

}