package cn.iocoder.yudao.module.pss.controller.admin.materialspec.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.Date;

/**
 * @author Administrator
 */
@Schema(description = "管理后台 - 物料规格字典 Response VO")
@Data
public class MaterialSpecRespVO {

    @Schema(description = "id")
    private Integer id;

    @Schema(description = "规格名称")
    private String spec;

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