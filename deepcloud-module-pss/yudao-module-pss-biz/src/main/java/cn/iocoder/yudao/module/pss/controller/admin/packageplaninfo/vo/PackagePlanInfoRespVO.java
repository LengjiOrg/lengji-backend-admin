package cn.iocoder.yudao.module.pss.controller.admin.packageplaninfo.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @author Administrator
 */
@Schema(description = "管理后台 - 包装计划模版信息 Response VO")
@Data
@ExcelIgnoreUnannotated
public class PackagePlanInfoRespVO {

    @Schema(description = "id")
    @ExcelProperty("id")
    private Integer id;

    @Schema(description = "商品编码")
    @ExcelProperty("商品编码")
    private String productCode;

    @Schema(description = "商品名")
    @ExcelProperty("商品名")
    private String productName;

    @Schema(description = "包装规格")
    @ExcelProperty("包装规格")
    private String spec;

    @Schema(description = "重量（Kg）")
    @ExcelProperty("重量（Kg）")
    private BigDecimal weight;

}