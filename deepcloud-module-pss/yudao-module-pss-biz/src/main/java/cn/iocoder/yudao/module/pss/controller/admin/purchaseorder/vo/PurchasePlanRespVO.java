package cn.iocoder.yudao.module.pss.controller.admin.purchaseorder.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

/**
 * 主料采购计划 Response
 *
 * @author Administrator
 * @date 2025-08-05 11:44:56
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class PurchasePlanRespVO {

    @Schema(description = "物料编码")
    @ExcelProperty("物料编码")
    private String materialCode;

    @Schema(description = "物料名称")
    @ExcelProperty("物料名称")
    private String materialName;

    @Schema(description = "当前库存数量")
    @ExcelProperty("当前库存数量")
    private BigDecimal inventoryQuantity;

    @Schema(description = "数量单位")
    @ExcelProperty("数量单位")
    private String unitName;

    @Schema(description = "库存可用天数")
    @ExcelProperty("库存可用天数")
    private Integer inventoryAvailableDays;

    @Schema(description = "库存黄线（天）")
    @ExcelProperty("库存黄线（天）")
    private Integer yellowLine;

    @Schema(description = "库存红线（天）")
    @ExcelProperty("库存红线（天）")
    private Integer redLine;

    @Schema(description = "周期内总需求量")
    @ExcelProperty("周期内总需求量")
    private BigDecimal totalDemandQuantity;

    @Schema(description = "周期内计划采购量")
    @ExcelProperty("周期内计划采购量")
    private BigDecimal totalPurchasePlanQuantity;

}
