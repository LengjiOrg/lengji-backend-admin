package cn.iocoder.yudao.module.pss.controller.admin.materialpiecesunitname.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author Administrator
 */
@Schema(description = "管理后台 - 件数单位新增/修改 Request VO")
@Data
public class MaterialPiecesUnitNameSaveReqVO {

    @Schema(description = "id")
    private Integer id;

    @Schema(description = "件数单位名称")
    private String unitName;

    @Schema(description = "排序")
    private String sort;

    @Schema(description = "备注")
    private String description;

}