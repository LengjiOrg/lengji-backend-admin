package cn.iocoder.yudao.module.pss.controller.admin.material.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author Administrator
 */
@Schema(description = "管理后台 - 物料基础信息 Response VO")
@Data
public class ScaleMaterialRespVO {

    @Schema(description = "物料编码")
    private String materialCode;

    @Schema(description = "物料名称")
    private String materialName;

    @Schema(description = "别名")
    private String alias;

    @Schema(description = "启用批次管理")
    private Boolean batchEnable;

    @Schema(description = "是否必须称重")
    private Boolean scaleRequired;

    @Schema(description = "物料分类编码")
    private String classificationCode;

    @Schema(description = "分类名称")
    private String classificationName;

    @Schema(description = "分类描述信息")
    private String classificationDesc;

}