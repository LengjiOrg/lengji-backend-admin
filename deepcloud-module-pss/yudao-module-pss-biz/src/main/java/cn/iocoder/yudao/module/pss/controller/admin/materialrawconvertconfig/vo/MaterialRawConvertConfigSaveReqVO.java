package cn.iocoder.yudao.module.pss.controller.admin.materialrawconvertconfig.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @author Administrator
 */
@Schema(description = "管理后台 - 原料转换参数新增/修改 Request VO")
@Data
public class MaterialRawConvertConfigSaveReqVO {

    @Schema(description = "成品物料编码")
    private String finalMaterialCode;

    @Schema(description = "原料物料编码")
    private String rawMaterialCode;

    @Schema(description = "仓库编码")
    private String rawWarehouseNo;

    @Schema(description = "转换成品系数")
    private BigDecimal rawFinalConvertCoefficient;

    @Schema(description = "转换半成品系数")
    private BigDecimal rawSemiConvertCoefficient;

    @Schema(description = "与成品生产间隔天数(天)")
    private BigDecimal rawFinalProductionGap;

    @Schema(description = "与半成品生产间隔天数(天)")
    private BigDecimal rawSemiProductionGap;

}