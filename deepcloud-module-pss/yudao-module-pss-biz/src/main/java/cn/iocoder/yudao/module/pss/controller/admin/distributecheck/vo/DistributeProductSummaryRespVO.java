package cn.iocoder.yudao.module.pss.controller.admin.distributecheck.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @author Administrator
 */
@Schema(description = "管理后台 - 每日配送数据汇总分页 Request VO")
@Data
public class DistributeProductSummaryRespVO {

    @Schema(description = "商品编码")
    @ExcelProperty("商品编码")
    private String productCode;

    @Schema(description = "商品名称")
    @ExcelProperty("商品名称")
    private String productName;

    @Schema(description = "晨配（kg）")
    @ExcelProperty("晨配（kg）")
    private BigDecimal earlyMorningWeight;

    @Schema(description = "早配（kg）")
    @ExcelProperty("早配（kg）")
    private BigDecimal morningWeight;

    @Schema(description = "九点配（kg）")
    @ExcelProperty("九点配（kg）")
    private BigDecimal nineWeight;

    @Schema(description = "午配（kg）")
    @ExcelProperty("午配（kg）")
    private BigDecimal afternoonWeight;

    @Schema(description = "全天合计（kg）")
    @ExcelProperty("全天合计（kg）")
    private BigDecimal totalWeight;

    @Schema(description = "晨配比例")
    @ExcelProperty("晨配比例")
    private BigDecimal earlyMorningRatio;

    @Schema(description = "早配比例")
    @ExcelProperty("早配比例")
    private BigDecimal morningRatio;

    @Schema(description = "九点配比例")
    @ExcelProperty("九点配比例")
    private BigDecimal nineRatio;

    @Schema(description = "午配比例")
    @ExcelProperty("午配比例")
    private BigDecimal afternoonRatio;

}