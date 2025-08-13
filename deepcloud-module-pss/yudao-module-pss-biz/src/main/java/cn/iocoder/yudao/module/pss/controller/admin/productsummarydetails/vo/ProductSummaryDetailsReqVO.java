package cn.iocoder.yudao.module.pss.controller.admin.productsummarydetails.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author Administrator
 */
@Schema(description = "管理后台 - 成品产量汇总明细分页 Request VO")
@Data
public class ProductSummaryDetailsReqVO {

    @Schema(description = "id")
    private Integer id;

    @Schema(description = "商品编码")
    private String productCode;

    @Schema(description = "商品名称")
    private String productName;

}