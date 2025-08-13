package cn.iocoder.yudao.module.pss.controller.admin.materialbrand.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author Administrator
 */
@Schema(description = "管理后台 - 品牌字典新增/修改 Request VO")
@Data
public class MaterialBrandSaveReqVO {

    @Schema(description = "id")
    private Integer id;

    @Schema(description = "品牌名称")
    private String brand;

    @Schema(description = "排序")
    private String sort;

    @Schema(description = "备注")
    private String description;

}