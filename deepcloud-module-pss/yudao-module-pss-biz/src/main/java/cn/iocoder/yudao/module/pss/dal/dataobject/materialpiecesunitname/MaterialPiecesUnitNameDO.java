package cn.iocoder.yudao.module.pss.dal.dataobject.materialpiecesunitname;

import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

/**
 * 件数单位 DO
 *
 * @author 超级管理员
 */
@TableName("pss_material_pieces_unit_name")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MaterialPiecesUnitNameDO extends BaseDO {

    @TableId
    private Integer id;

    @Schema(description = "件数单位名称")
    private String unitName;

    @Schema(description = "排序")
    private String sort;

    @Schema(description = "备注")
    private String description;

    @Schema(description = "版本号")
    private Integer version;

}