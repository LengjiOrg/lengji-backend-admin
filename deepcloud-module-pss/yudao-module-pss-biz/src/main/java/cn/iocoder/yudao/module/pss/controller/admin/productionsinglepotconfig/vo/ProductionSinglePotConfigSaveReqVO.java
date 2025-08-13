package cn.iocoder.yudao.module.pss.controller.admin.productionsinglepotconfig.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @author Administrator
 */
@Schema(description = "管理后台 - 生产计划单锅参数新增/修改 Request VO")
@Data
public class ProductionSinglePotConfigSaveReqVO {

    @Schema(description = "id")
    private Integer id;

    @Schema(description = "商品编码")
    private String materialCode;

    @Schema(description = "产锅标准")
    private BigDecimal productionPotStandard;

    @Schema(description = "原材料投入单锅标准（kg）")
    private BigDecimal rowMaterialPotStandard;

    @Schema(description = "半成品投入单锅标准（kg）")
    private BigDecimal semiProductionPotStandard;

    @Schema(description = "成品产出单锅标准（kg）")
    private BigDecimal finalProductionPotStandard;

    @Schema(description = "预留锅数")
    private BigDecimal reservedPot;

    @Schema(description = "放大比例")
    private BigDecimal magnificationRatio;

}