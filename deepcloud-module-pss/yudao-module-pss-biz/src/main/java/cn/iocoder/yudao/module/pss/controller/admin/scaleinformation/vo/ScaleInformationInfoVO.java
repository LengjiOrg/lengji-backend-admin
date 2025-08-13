package cn.iocoder.yudao.module.pss.controller.admin.scaleinformation.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

/**
 * @author cheng
 */
@Schema(description = "管理后台 - 通过秤编码查询日盘点分组信息 Request VO")
@Data
@Valid
public class ScaleInformationInfoVO {

    @Schema(description = "秤编号", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "秤编码不可以为空")
    private String scaleCode;

}
