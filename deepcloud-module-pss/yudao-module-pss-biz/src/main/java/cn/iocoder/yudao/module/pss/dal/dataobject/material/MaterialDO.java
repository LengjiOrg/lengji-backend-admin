package cn.iocoder.yudao.module.pss.dal.dataobject.material;

import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

/**
 * 物料基础信息 DO
 *
 * @author 芋道源码
 */
@TableName("pss_material")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MaterialDO extends BaseDO {

    @TableId
    private Integer id;

    @Schema(description = "物料编码")
    private String code;

    @Schema(description = "物料名称")
    private String name;

    @Schema(description = "物料简称")
    private String alias;

    @Schema(description = "数量单位")
    private String unitName;

    @Schema(description = "件数单位")
    private String piecesUnitName;

    @Schema(description = "物料分类编码")
    private String classification;

    @Schema(description = "启用批次管理")
    private Boolean batchEnable;

    @Schema(description = "所属采购类型")
    private String procurementType;

    @Schema(description = "鲜/冻品")
    private String freshType;

    @Schema(description = "类别")
    private String originType;

    @Schema(description = "是否猪产品类")
    private Boolean pigProduct;

    @Schema(description = "排序")
    private String sort;

    @Schema(description = "是否必须称重")
    private Boolean scaleRequired;

    @Schema(description = "备注")
    private String description;

    @Schema(description = "版本号")
    private Integer version;

}