package cn.iocoder.yudao.module.pss.dal.dataobject.productionpotdetails;

import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

import java.math.BigDecimal;

/**
 * 生产计划凑锅详情 DO
 *
 * @author 超级管理员
 */
@TableName("pss_production_pot_details")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProductionPotDetailsDO extends BaseDO {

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
     * 晚上库存（kg）
     */
    private BigDecimal eveningStock;
    /**
     * 订货量（kg）
     */
    private BigDecimal orderQuantity;
    /**
     * 空盘调整（kg）
     */
    private BigDecimal emptyDishAdjust;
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
    private String fullPotSituation;
    /**
     * 凑锅情况-半锅
     */
    private String halfPotSituation;
    /**
     * 最终剩余量
     */
    private BigDecimal finalLeftQuantity;
    /**
     * 最终锅数
     */
    private BigDecimal finalPotNum;
    /**
     * 最终产量（kg）
     */
    private BigDecimal finalProductionQuantity;
    /**
     * 版本号
     */
    private Integer version;

}