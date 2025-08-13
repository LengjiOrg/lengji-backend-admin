package cn.iocoder.yudao.module.pss.controller.admin.distributepackageplan.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @author Administrator
 */
@Schema(description = "管理后台 - 早配结果包装计划 Response VO")
@Data
@ExcelIgnoreUnannotated
public class DistributePackagePlanRespVO {

    @Schema(description = "id")
    @ExcelProperty("id")
    private Integer id;

    @Schema(description = "早配结果单号")
    @ExcelProperty("早配结果单号")
    private String morningResultNo;

    @Schema(description = "日期")
    @ExcelProperty("日期")
    private String resultDate;

    @Schema(description = "商品编码")
    @ExcelProperty("商品编码")
    private String productCode;

    @Schema(description = "商品名称")
    @ExcelProperty("商品名称")
    private String productName;

    @Schema(description = "包装规格")
    @ExcelProperty("包装规格")
    private String spec;

    @Schema(description = "重量（Kg）")
    @ExcelProperty("重量（Kg）")
    private BigDecimal weight;

    @Schema(description = "包装个数")
    @ExcelProperty("包装个数")
    private BigDecimal piecesQty;

}