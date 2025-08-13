package cn.iocoder.yudao.module.pss.controller.admin.scaleinformation.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author Administrator
 */
@Schema(description = "管理后台 - 秤基本信息新增/修改 Request VO")
@Data
public class ScaleInformationSaveReqVO {

    @Schema(description = "id")
    private Integer id;

    @Schema(description = "秤编码")
    private String scaleCode;

    @Schema(description = "位置信息")
    private String description;

    @Schema(description = "仓库编码列表")
    private String warehouses;

    @Schema(description = "日盘物料分组名称列表")
    private String dayEndGroups;

}