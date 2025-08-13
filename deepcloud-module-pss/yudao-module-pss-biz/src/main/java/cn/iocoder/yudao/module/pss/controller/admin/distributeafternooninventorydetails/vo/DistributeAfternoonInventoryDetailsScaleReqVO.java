package cn.iocoder.yudao.module.pss.controller.admin.distributeafternooninventorydetails.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @author Administrator
 */
@Schema(description = "管理后台 - 午配库存明细新增/修改 Request VO")
@Data
public class DistributeAfternoonInventoryDetailsScaleReqVO {

    @Schema(description = "日期")
    private String inventoryDate;

    @Schema(description = "商品编码")
    private String productCode;

    @Schema(description = "午配库存")
    private BigDecimal afternoonInventory;

}