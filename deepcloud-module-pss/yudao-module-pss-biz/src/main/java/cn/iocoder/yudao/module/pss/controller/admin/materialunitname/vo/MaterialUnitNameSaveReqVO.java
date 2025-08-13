package cn.iocoder.yudao.module.pss.controller.admin.materialunitname.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author Administrator
 */
@Schema(description = "管理后台 - 数量单位新增/修改 Request VO")
@Data
public class MaterialUnitNameSaveReqVO {

    @Schema(description = "id")
    private Integer id;

    @Schema(description = "数量单位名称")
    private String unitName;

    @Schema(description = "排序")
    private String sort;

    @Schema(description = "备注")
    private String description;

}