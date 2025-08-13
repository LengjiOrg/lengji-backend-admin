package cn.iocoder.yudao.module.pss.controller.admin.materialmodel.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author Administrator
 */
@Schema(description = "管理后台 - 物料型号字典新增/修改 Request VO")
@Data
public class MaterialModelSaveReqVO {

    @Schema(description = "id")
    private Integer id;

    @Schema(description = "型号名称")
    private String model;

    @Schema(description = "排序")
    private String sort;

    @Schema(description = "备注")
    private String description;

}