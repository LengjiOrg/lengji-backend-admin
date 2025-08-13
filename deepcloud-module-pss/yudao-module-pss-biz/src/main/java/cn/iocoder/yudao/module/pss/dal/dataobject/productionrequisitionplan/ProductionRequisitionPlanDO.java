package cn.iocoder.yudao.module.pss.dal.dataobject.productionrequisitionplan;

import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

import java.math.BigDecimal;

/**
 * 原材料领用计划 DO
 *
 * @author 超级管理员
 */
@TableName("pss_production_requisition_plan")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProductionRequisitionPlanDO extends BaseDO {

    /**
     * id
     */
    @TableId
    private Integer id;
    /**
     * 领用计划单号
     */
    private String requisitionNo;
    /**
     * 今日日期
     */
    private String curDate;
    /**
     * 领料日期
     */
    private String requisitionDate;
    /**
     * 生产日期
     */
    private String productionDate;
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