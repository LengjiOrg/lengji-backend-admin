package cn.iocoder.yudao.module.pss.controller.admin.material.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.Date;

/**
 * @author Administrator
 */
@Schema(description = "管理后台 - 物料基础信息 Response VO")
@Data
public class MaterialExportVO {

    @Schema(description = "物料编码")
    @ExcelProperty("物料编码")
    private String code;

    @Schema(description = "物料名称")
    @ExcelProperty("物料名称")
    private String name;

    @Schema(description = "物料简称")
    @ExcelProperty("物料简称")
    private String alias;

    @Schema(description = "数量单位")
    @ExcelProperty("数量单位")
    private String unitName;

    @Schema(description = "件数单位")
    @ExcelProperty("件数单位")
    private String piecesUnitName;

    @Schema(description = "启用批次管理")
    @ExcelProperty("启用批次管理")
    private String batchEnableName;

    @Schema(description = "是否必须称重")
    @ExcelProperty("是否必须称重")
    private String scaleRequiredName;

    @Schema(description = "所属采购类型")
    @ExcelProperty("所属采购类型")
    private String procurementTypeName;

    @Schema(description = "鲜/冻品")
    @ExcelProperty("鲜/冻品")
    private String freshTypeName;

    @Schema(description = "是否猪产品类")
    @ExcelProperty("是否猪产品类")
    private String pigProductName;

    @Schema(description = "类别")
    @ExcelProperty("类别")
    private String originTypeName;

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