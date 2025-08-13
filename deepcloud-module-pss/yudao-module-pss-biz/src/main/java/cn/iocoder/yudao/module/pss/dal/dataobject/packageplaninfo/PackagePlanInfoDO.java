package cn.iocoder.yudao.module.pss.dal.dataobject.packageplaninfo;

import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

import java.math.BigDecimal;

/**
 * 包装计划模版信息 DO
 *
 * @author 超级管理员
 */
@TableName("pss_package_plan_info")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PackagePlanInfoDO extends BaseDO {

    /**
     * id
     */
    @TableId
    private Integer id;
    /**
     * 商品编码
     */
    private String productCode;
    /**
     * 包装规格
     */
    private String spec;
    /**
     * 重量（Kg）
     */
    private BigDecimal weight;
    /**
     * 版本号
     */
    private Integer version;

}