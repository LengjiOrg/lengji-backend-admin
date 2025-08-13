package cn.iocoder.yudao.module.pss.controller.admin.materialclassification.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.Date;

/**
 * @author Administrator
 */
@Schema(description = "管理后台 - 物料分类信息 Response VO")
@Data
public class MaterialClassificationExportVO {

    @Schema(description = "物料分类编码")
    @ExcelProperty("物料分类编码")
    private String code;

    @Schema(description = "物料分类名称")
    @ExcelProperty("物料分类名称")
    private String name;

    @Schema(description = "排序")
    @ExcelProperty("排序")
    private String sort;

    @Schema(description = "备注")
    @ExcelProperty("备注")
    private String description;

    @Schema(description = "创建人")
    @ExcelProperty("创建人")
    private String creator;

    @Schema(description = "创建时间")
    @ExcelProperty("创建时间")
    private Date createTime;

    @Schema(description = "修改人")
    @ExcelProperty("修改人")
    private String updater;

    @Schema(description = "修改时间")
    @ExcelProperty("修改时间")
    private Date updateTime;

}