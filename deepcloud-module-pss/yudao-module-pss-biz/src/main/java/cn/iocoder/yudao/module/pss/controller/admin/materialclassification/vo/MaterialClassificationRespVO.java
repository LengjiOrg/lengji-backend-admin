package cn.iocoder.yudao.module.pss.controller.admin.materialclassification.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.Date;
import java.util.List;

/**
 * @author Administrator
 */
@Schema(description = "管理后台 - 物料分类信息 Response VO")
@Data
@ExcelIgnoreUnannotated
public class MaterialClassificationRespVO {

    @Schema(description = "id")
    private Integer id;

    @Schema(description = "物料分类编码")
    private String code;

    @Schema(description = "物料分类名称")
    private String name;

    @Schema(description = "排序")
    private String sort;

    @Schema(description = "备注")
    private String description;

    @Schema(description = "所属分类编码")
    private String owner;

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "创建时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date createTime;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date updateTime;

    @Schema(description = "下级分类")
    private List<MaterialClassificationRespVO> children;

}