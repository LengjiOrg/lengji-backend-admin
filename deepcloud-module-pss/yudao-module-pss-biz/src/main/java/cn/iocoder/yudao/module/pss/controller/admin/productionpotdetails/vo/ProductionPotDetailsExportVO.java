package cn.iocoder.yudao.module.pss.controller.admin.productionpotdetails.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @author Administrator
 */
@Schema(description = "管理后台 - 生产计划凑锅详情 Response VO")
@Data
public class ProductionPotDetailsExportVO {

    @Schema(description = "商品名称")
    @ExcelProperty("商品名称")
    private String productName;

    @Schema(description = "放大比例")
    @ExcelProperty("放大比例")
    private BigDecimal magnificationRatio;

    @Schema(description = "单锅标准-整锅（kg）")
    @ExcelProperty("单锅标准-整锅（kg）")
    private BigDecimal fullSinglePotStandard;

    @Schema(description = "单锅标准-半锅（kg）")
    @ExcelProperty("单锅标准-半锅（kg）")
    private BigDecimal halfSinglePotStandard;

    @Schema(description = "单锅标准-原材料（kg）")
    @ExcelProperty("单锅标准-原材料（kg）")
    private BigDecimal rawMaterialPotStandard;

    @Schema(description = "需求量（kg）")
    @ExcelProperty("需求量（kg）")
    private BigDecimal demandQuantity;

    @Schema(description = "放大量（kg）")
    @ExcelProperty("放大量（kg）")
    private BigDecimal magnificationQuantity;

    @Schema(description = "晚上库存（kg）")
    @ExcelProperty("晚上库存（kg）")
    private BigDecimal eveningStock;

    @Schema(description = "订货量（kg）")
    @ExcelProperty("订货量（kg）")
    private BigDecimal orderQuantity;

    @Schema(description = "空盘调整（kg）")
    @ExcelProperty("空盘调整（kg）")
    private BigDecimal emptyDishAdjust;

    @Schema(description = "预估生产量（kg）")
    @ExcelProperty("预估生产量（kg）")
    private BigDecimal forecastProductionQuantity;

    @Schema(description = "锅数")
    @ExcelProperty("锅数")
    private BigDecimal potNum;

    @Schema(description = "整锅数量")
    @ExcelProperty("整锅数量")
    private BigDecimal potNumInteger;

    @Schema(description = "剩余量占比-单锅标准")
    @ExcelProperty("剩余量占比-单锅标准")
    private BigDecimal fullLeftPotRatio;

    @Schema(description = "剩余量占比-半锅标准")
    @ExcelProperty("剩余量占比-半锅标准")
    private BigDecimal halfLeftPotRatio;

    @Schema(description = "剩余量占比-放大量")
    @ExcelProperty("剩余量占比-放大量")
    private BigDecimal magnificationLeftRatio;

    @Schema(description = "凑锅情况-整锅")
    @ExcelProperty("凑锅情况-整锅")
    private BigDecimal fullPotSituation;

    @Schema(description = "凑锅情况-半锅")
    @ExcelProperty("凑锅情况-半锅")
    private BigDecimal halfPotSituation;

    @Schema(description = "最终剩余量")
    @ExcelProperty("最终剩余量")
    private BigDecimal finalLeftQuantity;

    @Schema(description = "最终锅数")
    @ExcelProperty("最终锅数")
    private BigDecimal finalPotNum;

    @Schema(description = "最终产量（kg）")
    @ExcelProperty("最终产量（kg）")
    private BigDecimal finalProductionQuantity;

}