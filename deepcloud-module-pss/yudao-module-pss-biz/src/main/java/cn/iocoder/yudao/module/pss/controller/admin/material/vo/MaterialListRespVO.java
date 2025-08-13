package cn.iocoder.yudao.module.pss.controller.admin.material.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author cheng
 */
@Schema(description = "管理后台 - 物料基础信息 Response VO")
@Data
public class MaterialListRespVO {

    @Schema(description = "物料编码")
    private String materialCode;

    @Schema(description = "物料名称")
    private String materialName;

}
