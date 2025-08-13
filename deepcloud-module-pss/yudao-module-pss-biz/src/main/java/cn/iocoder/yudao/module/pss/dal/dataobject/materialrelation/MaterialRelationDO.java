package cn.iocoder.yudao.module.pss.dal.dataobject.materialrelation;

import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

/**
 * 物料属性关联关系 DO
 *
 * @author 超级管理员
 */
@TableName("pss_material_relation")
@KeySequence("pss_material_relation_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MaterialRelationDO extends BaseDO {

    /**
     * id
     */
    @TableId
    private Integer id;
    /**
     * 物料编码
     */
    private String materialCode;
    /**
     * 品牌名称
     */
    private String brand;
    /**
     * 型号名称
     */
    private String model;
    /**
     * 规格名称
     */
    private String spec;
    /**
     * 产地名称
     */
    private String origin;
    /**
     * 版本号
     */
    private Integer version;

}