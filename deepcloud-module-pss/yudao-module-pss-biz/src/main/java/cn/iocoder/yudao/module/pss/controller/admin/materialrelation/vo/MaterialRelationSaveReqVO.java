package cn.iocoder.yudao.module.pss.controller.admin.materialrelation.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author Administrator
 */
@Schema(description = "管理后台 - 物料属性关联关系新增/修改 Request VO")
@Data
public class MaterialRelationSaveReqVO {

    @Schema(description = "id")
    private Integer id;

    @Schema(description = "物料编码")
    private String materialCode;

    @Schema(description = "品牌名称")
    private String brand;

    @Schema(description = "型号名称")
    private String model;

    @Schema(description = "规格名称")
    private String spec;

    @Schema(description = "产地名称")
    private String origin;

}