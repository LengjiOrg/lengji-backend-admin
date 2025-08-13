package cn.iocoder.yudao.module.pss.controller.admin.materialclassification.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author Administrator
 */
@Schema(description = "管理后台 - 物料分类信息新增/修改 Request VO")
@Data
public class MaterialClassificationSaveReqVO {

    @Schema(description = "id")
    private Integer id;

    @Schema(description = "上级分类")
    private String owner;

    @Schema(description = "物料分类编码")
    private String code;

    @Schema(description = "物料分类名称")
    private String name;

    @Schema(description = "排序")
    private String sort;

    @Schema(description = "备注")
    private String description;

}