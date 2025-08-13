package cn.iocoder.yudao.module.system.controller.admin.user.vo.user;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(description = "管理后台 - 用户创建/修改 Request VO")
@Data
public class UserSimpleInfoRespVO {

    @Schema(description = "用户od")
    private Integer id;

    @Schema(description = "用户昵称")
    private String nickname;

    @Schema(description = "用户名称")
    private String username;
}
