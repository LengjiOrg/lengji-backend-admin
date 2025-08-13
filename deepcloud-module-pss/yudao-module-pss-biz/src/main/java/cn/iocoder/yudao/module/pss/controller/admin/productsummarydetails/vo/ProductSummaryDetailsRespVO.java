package cn.iocoder.yudao.module.pss.controller.admin.productsummarydetails.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @author Administrator
 */
@Schema(description = "管理后台 - 成品产量汇总明细 Response VO")
@Data
@ExcelIgnoreUnannotated
public class ProductSummaryDetailsRespVO {

    @Schema(description = "id")
    private Integer id;

    @Schema(description = "生产日期")
    private String productionDate;

    @Schema(description = "商品编码")
    @ExcelProperty("商品编码")
    private String productCode;

    @Schema(description = "商品名称")
    @ExcelProperty("商品名称")
    private String productName;

    @Schema(description = "数量单位")
    @ExcelProperty("数量单位")
    private String unitName;

    @Schema(description = "昨日零星入库")
    @ExcelProperty("昨日零星入库")
    private BigDecimal yesterdayInBound;

    @Schema(description = "今日零星入库")
    @ExcelProperty("今日零星入库")
    private BigDecimal todayInBound;

    @Schema(description = "分拣量合计")
    @ExcelProperty("分拣量合计")
    private BigDecimal distributeSummary;

    @Schema(description = "厂部外卖量")
    @ExcelProperty("厂部外卖量")
    private BigDecimal factoryTakeout;

    @Schema(description = "其他领用")
    @ExcelProperty("其他领用")
    private BigDecimal otherRequisition;

    @Schema(description = "今日产量")
    @ExcelProperty("今日产量")
    private BigDecimal todayOutput;

}