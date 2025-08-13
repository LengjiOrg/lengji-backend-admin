package cn.iocoder.yudao.module.pss.controller.admin.productionsinglepotconfig.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @author Administrator
 */
@Schema(description = "管理后台 - 生产计划单锅参数 Response VO")
@Data
public class ProductionSinglePotConfigRespVO {

    @Schema(description = "id")
    private Integer id;

    @Schema(description = "商品编码")
    private String materialCode;

    @Schema(description = "商品名称")
    private String materialName;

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

    @Schema(description = "晚上库存（kg）")
    private BigDecimal eveningStock;

    @Schema(description = "订货量（kg）")
    private BigDecimal orderQuantity;

    @Schema(description = "空盘调整（kg）")
    private BigDecimal emptyDishAdjust;

}