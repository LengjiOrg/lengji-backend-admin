package cn.iocoder.yudao.module.pss.controller.admin.deliveryplatform.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import jakarta.validation.constraints.*;

@Schema(description = "管理后台 - 物流车月台时间新增/修改 Request VO")
@Data
public class DeliveryPlatformSaveReqVO {

    @Schema(description = "id", requiredMode = Schema.RequiredMode.REQUIRED, example = "13462")
    @NotNull(message = "主键不能为空")
    private Integer id;

    @Schema(description = "晨配时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "晨配时间不能为空")
    private String morningTime;

    @Schema(description = "早配时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "早配时间不能为空")
    private String earlyTime;

    @Schema(description = "午配时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "午配时间不能为空")
    private String noonTime;

}