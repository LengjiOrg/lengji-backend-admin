package cn.iocoder.yudao.module.pss.controller.admin.materialunitname.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.Date;

/**
 * @author Administrator
 */
@Schema(description = "管理后台 - 数量单位 Response VO")
@Data
public class MaterialUnitNameRespVO {

    @Schema(description = "id")
    private Integer id;

    @Schema(description = "数量单位名称")
    private String unitName;

    @Schema(description = "排序")
    private String sort;

    @Schema(description = "备注")
    private String description;

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "创建时间")
    private Date createTime;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改时间")
    private Date updateTime;

}