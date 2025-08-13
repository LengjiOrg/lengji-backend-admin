package cn.iocoder.yudao.module.pss.dal.dataobject.materialconvertconfig;

import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

import java.math.BigDecimal;

/**
 * 物料转换参数 DO
 *
 * @author 超级管理员
 */
@TableName("pss_material_convert_config")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MaterialConvertConfigDO extends BaseDO {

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
     * 半成品物料编码
     */
    private String semiMaterialCode;
    /**
     * 仓库编码
     */
    private String semiWarehouseNo;
    /**
     * 转换成品系数
     */
    private BigDecimal semiFinalConvertCoefficient;
    /**
     * 与成品生产间隔天数(天)
     */
    private BigDecimal semiFinalProductionGap;
    /**
     * 版本号
     */
    private Integer version;

}