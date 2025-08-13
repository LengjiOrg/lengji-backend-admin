package cn.iocoder.yudao.module.pss.controller.admin.groupmanage.vo;

import cn.iocoder.yudao.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * @author Administrator
 */
@Schema(description = "管理后台 - 分组管理分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class GroupManageReqVO extends PageParam {

    @Schema(description = "id")
    private Integer id;

    @Schema(description = "分组名称")
    private String groupName;

}