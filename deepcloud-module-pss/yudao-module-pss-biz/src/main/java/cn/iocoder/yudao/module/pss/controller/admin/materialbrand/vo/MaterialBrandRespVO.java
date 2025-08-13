package cn.iocoder.yudao.module.pss.controller.admin.materialbrand.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.Date;

/**
 * @author Administrator
 */
@Schema(description = "管理后台 - 品牌字典 Response VO")
@Data
@ExcelIgnoreUnannotated
public class MaterialBrandRespVO {

    @Schema(description = "id")
    private Integer id;

    @Schema(description = "品牌名称")
    private String brand;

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