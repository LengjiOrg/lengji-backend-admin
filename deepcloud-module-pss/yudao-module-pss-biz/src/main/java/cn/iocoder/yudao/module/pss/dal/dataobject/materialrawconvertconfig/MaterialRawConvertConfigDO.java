package cn.iocoder.yudao.module.pss.dal.dataobject.materialrawconvertconfig;

import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

import java.math.BigDecimal;

/**
 * 原料转换参数 DO
 *
 * @author 超级管理员
 */
@TableName("pss_material_raw_convert_config")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MaterialRawConvertConfigDO extends BaseDO {

    /**
     * id
     */
    @TableId
    private Integer id;
    /**
     * 成品物料编码
     */
    private String finalMaterialCode;
    /**
     * 原料物料编码
     */
    private String rawMaterialCode;
    /**
     * 仓库编码
     */
    private String rawWarehouseNo;
    /**
     * 转换成品系数
     */
    private BigDecimal rawFinalConvertCoefficient;
    /**
     * 转换半成品系数
     */
    private BigDecimal rawSemiConvertCoefficient;
    /**
     * 与成品生产间隔天数(天)
     */
    private BigDecimal rawFinalProductionGap;
    /**
     * 与半成品生产间隔天数(天)
     */
    private BigDecimal rawSemiProductionGap;
    /**
     * 版本号
     */
    private Integer version;

}