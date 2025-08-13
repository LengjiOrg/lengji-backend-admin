package cn.iocoder.yudao.module.pss.controller.admin.otherrequisitionplan.vo;

import cn.iocoder.yudao.module.pss.controller.admin.vo.MaterialScaleBO;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author Administrator
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class OtherRequisitionScaleBO extends MaterialScaleBO {
    @NotNull(message = "申请单号不能为空")
    @Schema(description = "申请单号")
    private String requisitionNo;

    @NotNull(message = "出库仓库不能为空")
    @Schema(description = "出库仓库")
    private String warehouseNo;

    @NotNull(message = "物料批次号不能为空")
    @Schema(description = "物料批次号")
    private String batchNum;
}
