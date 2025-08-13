package cn.iocoder.yudao.module.pss.controller.admin.productionpotdetails.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

/**
 * @author Administrator
 */
@Schema(description = "管理后台 - 生产计划凑锅详情 Response VO")
@Data
public class ProductionPotDetailsRefreshVO {

    @Schema(description = "商品编码")
    private String productCode;

    @Schema(description = "放大比例")
    private BigDecimal magnificationRatio;

    @Schema(description = "单锅标准-整锅（kg）")
    private BigDecimal fullSinglePotStandard;

    @Schema(description = "单锅标准-半锅（kg）")
    private BigDecimal halfSinglePotStandard;

    @Schema(description = "单锅标准-原材料（kg）")
    private BigDecimal rawMaterialPotStandard;

    @Schema(description = "晚上库存（kg）")
    private BigDecimal eveningStock;

    @Schema(description = "订货量（kg）")
    private BigDecimal orderQuantity;

    @Schema(description = "空盘调整（kg）")
    private BigDecimal emptyDishAdjust;

    @Schema(description = "修改标识")
    private Boolean modifyFlag;

    @Schema(description = "是否加载库存")
    private Boolean loadStock = Boolean.FALSE;

    @Schema(description = "刷新参数入参")
    private List<ProductionPotDetailsRefreshVO> refreshVOList;

}