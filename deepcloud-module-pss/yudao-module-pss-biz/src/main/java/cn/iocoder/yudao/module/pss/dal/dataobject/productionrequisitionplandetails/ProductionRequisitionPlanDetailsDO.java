package cn.iocoder.yudao.module.pss.dal.dataobject.productionrequisitionplandetails;

import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

import java.math.BigDecimal;

/**
 * 原材料领用计划详情 DO
 *
 * @author 超级管理员
 */
@TableName("pss_production_requisition_plan_details")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProductionRequisitionPlanDetailsDO extends BaseDO {

    /**
     * id
     */
    @TableId
    private Integer id;
    /**
     * 生产计划单号
     */
    private String requisitionNo;
    /**
     * 商品编码
     */
    private String productCode;
    /**
     * 放大比例
     */
    private BigDecimal magnificationRatio;
    /**
     * 单锅标准-整锅（kg）
     */
    private BigDecimal fullSinglePotStandard;
    /**
     * 单锅标准-半锅（kg）
     */
    private BigDecimal halfSinglePotStandard;
    /**
     * 单锅标准-原材料（kg）
     */
    private BigDecimal rawMaterialPotStandard;
    /**
     * 需求量（kg）
     */
    private BigDecimal demandQuantity;
    /**
     * 放大量（kg）
     */
    private BigDecimal magnificationQuantity;
    /**
     * 预估生产量（kg）
     */
    private BigDecimal forecastProductionQuantity;
    /**
     * 锅数
     */
    private BigDecimal potNum;
    /**
     * 整锅数量
     */
    private BigDecimal potNumInteger;
    /**
     * 剩余量占比-单锅标准
     */
    private BigDecimal fullLeftPotRatio;
    /**
     * 剩余量占比-半锅标准
     */
    private BigDecimal halfLeftPotRatio;
    /**
     * 剩余量占比-放大量
     */
    private BigDecimal magnificationLeftRatio;
    /**
     * 凑锅情况-整锅
     */
    private BigDecimal fullPotSituation;
    /**
     * 凑锅情况-半锅
     */
    private BigDecimal halfPotSituation;
    /**
     * 最终剩余量
     */
    private BigDecimal finalLeftQuantity;
    /**
     * 出库计划锅数
     */
    private BigDecimal requisitionPlanPot;
    /**
     * 预留锅数
     */
    private BigDecimal remainPot;
    /**
     * 计划产量（kg）
     */
    private BigDecimal planQuantity;
    /**
     * 计划原材料出库（kg）
     */
    private BigDecimal planRequisitionQuantity;
    /**
     * 备注
     */
    private String description;
    /**
     * 版本号
     */
    private Integer version;

}