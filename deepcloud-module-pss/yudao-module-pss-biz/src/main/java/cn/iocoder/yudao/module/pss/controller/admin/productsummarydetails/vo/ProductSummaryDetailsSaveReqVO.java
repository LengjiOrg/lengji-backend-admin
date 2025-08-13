package cn.iocoder.yudao.module.pss.controller.admin.productsummarydetails.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @author Administrator
 */
@Schema(description = "管理后台 - 成品产量汇总明细新增/修改 Request VO")
@Data
public class ProductSummaryDetailsSaveReqVO {

    @Schema(description = "id")
    private Integer id;

    @Schema(description = "生产日期")
    private String productionDate;

    @Schema(description = "商品编码")
    private String productCode;

    @Schema(description = "昨日零星入库")
    private BigDecimal yesterdayInBound;

    @Schema(description = "今日零星入库")
    private BigDecimal todayInBound;

    @Schema(description = "分拣量合计")
    private BigDecimal distributeSummary;

    @Schema(description = "厂部外卖量")
    private BigDecimal factoryTakeout;

    @Schema(description = "其他领用")
    private BigDecimal otherRequisition;

    @Schema(description = "今日产量")
    private BigDecimal todayOutput;

}