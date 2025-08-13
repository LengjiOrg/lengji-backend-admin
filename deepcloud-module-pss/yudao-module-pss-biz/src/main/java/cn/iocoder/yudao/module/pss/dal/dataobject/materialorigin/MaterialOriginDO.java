package cn.iocoder.yudao.module.pss.dal.dataobject.materialorigin;

import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

/**
 * 物料产地字典 DO
 *
 * @author 芋道源码
 */
@TableName("pss_material_origin")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MaterialOriginDO extends BaseDO {

    @TableId
    private Integer id;

    @Schema(description = "产地名称")
    private String origin;

    @Schema(description = "排序")
    private String sort;

    @Schema(description = "备注")
    private String description;

    @Schema(description = "版本号")
    private Integer version;

}