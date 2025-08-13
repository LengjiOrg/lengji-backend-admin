package cn.iocoder.yudao.module.pss.dal.dataobject.materialclassification;

import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

/**
 * 物料分类信息 DO
 *
 * @author 芋道源码
 */
@TableName("pss_material_classification")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MaterialClassificationDO extends BaseDO {

    @TableId
    private Integer id;

    @Schema(description = "物料分类编码")
    private String code;

    @Schema(description = "物料分类名称")
    private String name;

    @Schema(description = "备注")
    private String description;

    @Schema(description = "所属分类编码")
    private String owner;

    @Schema(description = "排序")
    private String sort;

    @Schema(description = "版本")
    private Integer version;

}