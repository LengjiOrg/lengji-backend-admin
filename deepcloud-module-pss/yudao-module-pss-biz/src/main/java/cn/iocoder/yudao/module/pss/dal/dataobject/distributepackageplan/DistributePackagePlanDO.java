package cn.iocoder.yudao.module.pss.dal.dataobject.distributepackageplan;

import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

import java.math.BigDecimal;

/**
 * 早配结果包装计划 DO
 *
 * @author 超级管理员
 */
@TableName("pss_distribute_package_plan")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DistributePackagePlanDO extends BaseDO {

    /**
     * id
     */
    @TableId
    private Integer id;
    /**
     * 早配结果单号
     */
    private String resultNo;
    /**
     * 日期
     */
    private String resultDate;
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
     * 包装个数
     */
    private BigDecimal piecesQty = BigDecimal.ZERO;
    /**
     * 版本号
     */
    private Integer version;

}