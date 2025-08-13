package cn.iocoder.yudao.module.pss.controller.admin.materialorigin.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author Administrator
 */
@Schema(description = "管理后台 - 物料产地字典新增/修改 Request VO")
@Data
public class MaterialOriginSaveReqVO {

    @Schema(description = "id")
    private Integer id;

    @Schema(description = "产地名称")
    private String origin;

    @Schema(description = "排序")
    private String sort;

    @Schema(description = "备注")
    private String description;

}