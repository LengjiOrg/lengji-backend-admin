package cn.iocoder.yudao.module.pss.controller.admin.materialpiecesunitname.vo;

import cn.iocoder.yudao.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * @author Administrator
 */
@Schema(description = "管理后台 - 件数单位分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class MaterialPiecesUnitNamePageReqVO extends PageParam {

    @Schema(description = "id")
    private Integer id;

    @Schema(description = "件数单位名称")
    private String unitName;

    @Schema(description = "排序")
    private String sort;

    @Schema(description = "备注")
    private String description;

}