package cn.iocoder.yudao.module.pss.controller.admin.productscaledetails.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @author Administrator
 */
@Schema(description = "管理后台 - 成品单个称重明细 Response VO")
@Data
@ExcelIgnoreUnannotated
public class ProductScaleDetailsRespVO {

    @Schema(description = "id")
    private Integer id;

    @Schema(description = "称重单号")
    private String scaleNo;

    @Schema(description = "商品编码")
    @ExcelProperty("商品编码")
    private String productCode;

    @Schema(description = "商品名称")
    @ExcelProperty("商品名称")
    private String productName;

    @Schema(description = "商品单价")
    private BigDecimal saleAmount;

    @Schema(description = "数量单位")
    @ExcelProperty("数量单位")
    private String unitName;

    @Schema(description = "数量")
    @ExcelProperty("数量")
    private BigDecimal quantity;

    @Schema(description = "个数（个）")
    @ExcelProperty("个数（个）")
    private BigDecimal piecesQty;

    @Schema(description = "成品单个金额（元）")
    @ExcelProperty("成品单个金额（元）")
    private BigDecimal oneProductAmount;

    @Schema(description = "昨日单个金额（元）")
    @ExcelProperty("昨日单个金额（元）")
    private BigDecimal originOneProductAmount;

    @Schema(description = "金额差额（元）")
    @ExcelProperty("金额差额（元）")
    private BigDecimal amountDiff;

    @Schema(description = "数量差额")
    @ExcelProperty("数量差额")
    private BigDecimal quantityDiff;

}