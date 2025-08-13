package cn.iocoder.yudao.module.pss.controller.admin.distributeresult.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @author Administrator
 */
@Schema(description = "管理后台 - 分拣 Response VO")
@Data
public class DistributeResultScaleSummaryRespVO {

    @Schema(description = "序号")
    private Integer scaleSort;

    @Schema(description = "商品编码")
    private String productCode;

    @Schema(description = "商品名称")
    private String productName;

    @Schema(description = "线路")
    private Integer lineNo;

    @Schema(description = "计划数量")
    private BigDecimal planQty;

    @Schema(description = "订货数量")
    private BigDecimal orderQty;

    @Schema(description = "已分拣门店数量")
    private Integer sortStoreCount;

    @Schema(description = "计划门店数量")
    private Integer planStoreCount;

}