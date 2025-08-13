package cn.iocoder.yudao.module.pss.controller.admin.inventorycount.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import lombok.Data;

/**
 * @author Administrator
 */
@Schema(description = "管理后台 - 仓库盘点任务新增/修改 Request VO")
@Data
public class InventoryCountSaveReqVO {

    @Schema(description = "id", requiredMode = Schema.RequiredMode.REQUIRED, example = "11646")
    private Long id;

    @Schema(description = "任务编号")
    private String taskNo;

    @Schema(description = "计划单号", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "计划单号不能为空")
    private String planNo;

    @Schema(description = "仓库编码", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "仓库编码不能为空")
    private String warehouseNo;

    @Schema(description = "任务状态", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "任务状态不能为空")
    private String state;

}