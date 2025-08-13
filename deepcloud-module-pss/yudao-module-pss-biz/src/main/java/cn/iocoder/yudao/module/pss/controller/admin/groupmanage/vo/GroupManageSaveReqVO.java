package cn.iocoder.yudao.module.pss.controller.admin.groupmanage.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author Administrator
 */
@Schema(description = "管理后台 - 分组管理新增/修改 Request VO")
@Data
public class GroupManageSaveReqVO {

    @Schema(description = "id")
    private Integer id;

    @Schema(description = "分组名称")
    private String groupName;

}