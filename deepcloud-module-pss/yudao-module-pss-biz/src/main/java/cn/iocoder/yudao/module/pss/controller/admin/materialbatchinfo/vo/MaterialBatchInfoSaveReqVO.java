package cn.iocoder.yudao.module.pss.controller.admin.materialbatchinfo.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

/**
 * @author Administrator
 */
@Schema(description = "管理后台 - 物料批次记录新增/修改 Request VO")
@Data
public class MaterialBatchInfoSaveReqVO {

    @Schema(description = "id", requiredMode = Schema.RequiredMode.REQUIRED, example = "10630")
    private Long id;

    @Schema(description = "物料编码", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "物料编码不能为空")
    private String materialCode;

    @Schema(description = "物料批次号", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "物料批次号不能为空")
    private String batchNum;

    @Schema(description = "批次序号", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "批次序号不能为空")
    private Integer batchIndex;

    @Schema(description = "是否失效", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "是否失效不能为空")
    private Boolean isActive;

    @Schema(description = "版本号", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "版本号不能为空")
    private Integer version;

}