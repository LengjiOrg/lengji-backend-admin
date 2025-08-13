package cn.iocoder.yudao.module.pss.controller.admin.materialdayend.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author Administrator
 */
@Schema(description = "管理后台 - 仓库日盘点记录新增 Request VO")
@Data
public class MaterialDayEndReqVO {

    @Schema(description = "分组id")
    private Integer groupId;

    @Schema(description = "分组名称")
    private String groupName;

    @Schema(description = "操作秤编号")
    private String scaleCode;

    @Schema(description = "操作人")
    private String creator;

}
