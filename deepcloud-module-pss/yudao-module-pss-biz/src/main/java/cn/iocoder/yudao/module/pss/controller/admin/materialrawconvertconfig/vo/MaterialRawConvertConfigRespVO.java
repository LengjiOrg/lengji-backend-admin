package cn.iocoder.yudao.module.pss.controller.admin.materialrawconvertconfig.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @author Administrator
 */
@Schema(description = "管理后台 - 原料转换参数 Response VO")
@Data
@ExcelIgnoreUnannotated
public class MaterialRawConvertConfigRespVO {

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

}