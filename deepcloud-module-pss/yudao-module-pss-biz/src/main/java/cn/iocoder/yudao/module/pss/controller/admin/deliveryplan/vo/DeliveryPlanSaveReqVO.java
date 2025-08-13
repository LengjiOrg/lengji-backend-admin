package cn.iocoder.yudao.module.pss.controller.admin.deliveryplan.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDate;

@Schema(description = "管理后台 - 配送方案新增/修改 Request VO")
@Data
public class DeliveryPlanSaveReqVO {

    @Schema(description = "id", requiredMode = Schema.RequiredMode.REQUIRED, example = "15842")
    private Integer id;

    @Schema(description = "定制日期", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "定制日期不能为空")
    private LocalDate customTime;

    @Schema(description = "单据号", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "单据号不能为空")
    private String receiptNo;

    @Schema(description = "备注")
    private String notes;

    @Schema(description = "生效状态", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "生效状态不能为空")
    private Integer state;

    @Schema(description = "版本号", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "版本号不能为空")
    private Integer version;

}