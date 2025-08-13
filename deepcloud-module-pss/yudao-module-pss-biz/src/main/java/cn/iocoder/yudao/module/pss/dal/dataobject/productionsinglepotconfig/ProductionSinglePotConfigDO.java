package cn.iocoder.yudao.module.pss.dal.dataobject.productionsinglepotconfig;

import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

import java.math.BigDecimal;

/**
 * 生产计划单锅参数 DO
 *
 * @author 超级管理员
 */
@TableName("pss_production_single_pot_config")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProductionSinglePotConfigDO extends BaseDO {

    /**
     * id
     */
    @TableId
    private Integer id;
    /**
     * 商品编码
     */
    private String materialCode;
    /**
     * 产锅标准
     */
    private BigDecimal productionPotStandard;
    /**
     * 原材料投入单锅标准（kg）
     */
    private BigDecimal rowMaterialPotStandard;
    /**
     * 半成品投入单锅标准（kg）
     */
    private BigDecimal semiProductionPotStandard;
    /**
     * 成品产出单锅标准（kg）
     */
    private BigDecimal finalProductionPotStandard;
    /**
     * 预留锅数
     */
    private BigDecimal reservedPot;
    /**
     * 放大比例
     */
    private BigDecimal magnificationRatio;
    /**
     * 版本号
     */
    private Integer version;

}