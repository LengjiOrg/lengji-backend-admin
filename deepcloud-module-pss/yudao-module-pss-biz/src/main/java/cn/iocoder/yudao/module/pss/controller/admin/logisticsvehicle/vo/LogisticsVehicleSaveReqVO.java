package cn.iocoder.yudao.module.pss.controller.admin.logisticsvehicle.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import jakarta.validation.constraints.*;

@Schema(description = "管理后台 - 物流车信息新增/修改 Request VO")
@Data
public class LogisticsVehicleSaveReqVO {

    @Schema(description = "id", requiredMode = Schema.RequiredMode.REQUIRED, example = "4873")
    private Integer id;

    @Schema(description = "车牌号", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "车牌号不能为空")
    private String plateNumber;

    @Schema(description = "驾驶员", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "驾驶员不能为空")
    private String driver;

    @Schema(description = "联系电话", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "联系电话不能为空")
    private String phone;

    @Schema(description = "版本号", requiredMode = Schema.RequiredMode.REQUIRED)
    private Integer version;

}