package cn.iocoder.yudao.module.pss.dal.dataobject.productionpot;

import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

import java.math.BigDecimal;

/**
 * 生产计划凑锅 DO
 *
 * @author 超级管理员
 */
@TableName("pss_production_pot")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProductionPotDO extends BaseDO {

    /**
     * id
     */
    @TableId
    private Integer id;
    /**
     * 生产计划单号
     */
    private String productionNo;
    /**
     * 生产日期
     */
    private String productionDate;
    /**
     * 今日日期
     */
    private String curDate;
    /**
     * 整锅凑锅系数
     */
    private BigDecimal fullPotCoefficient;
    /**
     * 半锅凑锅系数
     */
    private BigDecimal halfPotCoefficient;
    /**
     * 放大量凑锅系数
     */
    private BigDecimal magnificationPotCoefficient;
    /**
     * 提交状态
     */
    private String state;
    /**
     * 版本号
     */
    private Integer version;

}