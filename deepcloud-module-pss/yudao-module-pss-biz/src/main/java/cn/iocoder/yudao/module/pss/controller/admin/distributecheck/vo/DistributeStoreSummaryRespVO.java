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
public class DistributeStoreSummaryRespVO {

    @Schema(description = "门店编码")
    @ExcelProperty("门店编码")
    private String storeCode;

    @Schema(description = "门店名称")
    @ExcelProperty("门店名称")
    private String storeName;

    @Schema(description = "早配金额（元）")
    @ExcelProperty("早配金额（元）")
    private BigDecimal morningAmount;

    @Schema(description = "午配金额（元）")
    @ExcelProperty("午配金额（元）")
    private BigDecimal afternoonAmount;

    @Schema(description = "全天合计（kg）")
    @ExcelProperty("全天合计（kg）")
    private BigDecimal totalAmount;

}