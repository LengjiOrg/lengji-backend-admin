package cn.iocoder.yudao.module.pss.controller.admin.inventory.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author temol@sina.com
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class InventoryScaleReqVO {
    @Schema(description = "仓库编号", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "仓库编号不能为空")
    private String warehouseNo;

    @Schema(description = "物料编码")
    private String materialCode;
}
