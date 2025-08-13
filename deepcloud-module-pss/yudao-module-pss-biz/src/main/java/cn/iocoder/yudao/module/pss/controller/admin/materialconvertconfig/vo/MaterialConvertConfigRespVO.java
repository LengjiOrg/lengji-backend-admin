package cn.iocoder.yudao.module.pss.controller.admin.materialconvertconfig.vo;

import cn.iocoder.yudao.module.pss.controller.admin.materialrawconvertconfig.vo.MaterialRawConvertConfigRespVO;
import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

/**
 * @author Administrator
 */
@Schema(description = "管理后台 - 原料转换参数 Response VO")
@Data
@ExcelIgnoreUnannotated
public class MaterialConvertConfigRespVO {

    @Schema(description = "id")
    private Integer id;

    @Schema(description = "成品-物料编码")
    @ExcelProperty("成品-物料编码")
    private String finalMaterialCode;

    @Schema(description = "成品-物料名称")
    @ExcelProperty("成品-物料名称")
    private String finalMaterialName;

    @Schema(description = "半成品-物料编码")
    @ExcelProperty("半成品-物料编码")
    private String semiMaterialCode;

    @Schema(description = "半成品-物料名称")
    @ExcelProperty("半成品-物料名称")
    private String semiMaterialName;

    @Schema(description = "半成品-仓库编码")
    @ExcelProperty("半成品-仓库编码")
    private String semiWarehouseNo;

    @Schema(description = "半成品-仓库名称")
    @ExcelProperty("半成品-仓库名称")
    private String semiWarehouseName;

    @Schema(description = "半成品-转换成品系数")
    @ExcelProperty("转换成品系数")
    private BigDecimal semiFinalConvertCoefficient;

    @Schema(description = "半成品-与成品生产间隔天数")
    @ExcelProperty("半成品-与成品生产间隔天数")
    private BigDecimal semiFinalProductionGap;

    @Schema(description = "原料-物料编码")
    @ExcelProperty("原料-物料编码")
    private String rawMaterialCode;

    @Schema(description = "原料-物料名称")
    @ExcelProperty("原料-物料名称")
    private String rawMaterialName;

    @Schema(description = "原料-仓库编码")
    @ExcelProperty("原料-仓库编码")
    private String rawWarehouseNo;

    @Schema(description = "原料-仓库名称")
    @ExcelProperty("原料-仓库名称")
    private String rawWarehouseName;

    @Schema(description = "原料-转换成品系数")
    @ExcelProperty("原料-转换成品系数")
    private BigDecimal rawFinalConvertCoefficient;

    @Schema(description = "原料-转换半成品系数")
    @ExcelProperty("原料-转换半成品系数")
    private BigDecimal rawSemiConvertCoefficient;

    @Schema(description = "原料-与成品生产间隔天数")
    @ExcelProperty("原料-与成品生产间隔天数")
    private BigDecimal rawFinalProductionGap;

    @Schema(description = "原料-与半成品生产间隔天数")
    @ExcelProperty("原料-与半成品生产间隔天数")
    private BigDecimal rawSemiProductionGap;

    @Schema(description = "创建人")
    @ExcelProperty("创建人")
    private String creator;

    @Schema(description = "创建时间")
    @ExcelProperty("创建时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date createTime;

    @Schema(description = "修改人")
    @ExcelProperty("修改人")
    private String updater;

    @Schema(description = "修改时间")
    @ExcelProperty("修改时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date updateTime;

    @Schema(description = "对应原料信息")
    private List<MaterialRawConvertConfigRespVO> rawConvertConfigRespVOList;
}