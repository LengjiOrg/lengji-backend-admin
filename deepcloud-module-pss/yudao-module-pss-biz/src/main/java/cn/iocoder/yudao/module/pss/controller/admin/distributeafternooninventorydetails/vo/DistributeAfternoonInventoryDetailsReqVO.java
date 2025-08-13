package cn.iocoder.yudao.module.pss.controller.admin.distributeafternooninventorydetails.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @author Administrator
 */
@Schema(description = "管理后台 - 午配库存明细分页 Request VO")
@Data
public class DistributeAfternoonInventoryDetailsReqVO {

    @Schema(description = "id")
    private Integer id;

    @Schema(description = "午配结果单号")
    private String inventoryNo;

    @Schema(description = "午配库存合计金额（元）")
    private BigDecimal afternoonInventoryTotalAmount;

    @Schema(description = "商品编码")
    private String productCode;

    @Schema(description = "商品名称")
    private String productName;
}