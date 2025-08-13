package cn.iocoder.yudao.module.pss.controller.admin.scalegroupinformation.vo;

import cn.iocoder.yudao.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * @author Administrator
 */
@Schema(description = "管理后台 - 秤分组管理分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class ScaleGroupInformationPageReqVO extends PageParam {

    @Schema(description = "id")
    private Integer id;

    @Schema(description = "分组id")
    private Integer groupId;

    @Schema(description = "秤编码")
    private String scaleCode;

    @Schema(description = "位置信息")
    private String description;

    @Schema(description = "分组名称")
    private String groupName;

    @Schema(description = "仓库编码")
    private String warehouseNo;

    @Schema(description = "仓库名称")
    private String warehouseName;
}