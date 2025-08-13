package cn.iocoder.yudao.module.pss.controller.admin.scaleinformation.vo;

import cn.iocoder.yudao.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * @author Administrator
 */
@Schema(description = "管理后台 - 秤基本信息分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class ScaleInformationPageReqVO extends PageParam {

    @Schema(description = "id")
    private Integer id;

    @Schema(description = "秤编码")
    private String scaleCode;

    @Schema(description = "位置信息")
    private String description;

    @Schema(description = "仓库编码")
    private String warehouseNo;

    @Schema(description = "仓库名称")
    private String warehouseName;

    @Schema(description = "日盘物料分组名称列表")
    private String dayEndGroups;

}