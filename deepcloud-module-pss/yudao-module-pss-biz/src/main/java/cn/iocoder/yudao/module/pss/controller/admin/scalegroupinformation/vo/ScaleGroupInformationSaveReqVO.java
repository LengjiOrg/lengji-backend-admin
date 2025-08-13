package cn.iocoder.yudao.module.pss.controller.admin.scalegroupinformation.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author Administrator
 */
@Schema(description = "管理后台 - 秤分组管理新增/修改 Request VO")
@Data
public class ScaleGroupInformationSaveReqVO {

    @Schema(description = "id")
    private Integer id;

    @Schema(description = "秤编码")
    private String scaleCode;

    @Schema(description = "分组信息")
    private String groupInfo;

}