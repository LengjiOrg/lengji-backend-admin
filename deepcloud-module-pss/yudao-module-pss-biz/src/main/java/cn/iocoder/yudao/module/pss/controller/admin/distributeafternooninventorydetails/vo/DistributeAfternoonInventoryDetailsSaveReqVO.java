package cn.iocoder.yudao.module.pss.controller.admin.distributeafternooninventorydetails.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

/**
 * @author Administrator
 */
@Schema(description = "管理后台 - 午配库存明细新增/修改 Request VO")
@Data
public class DistributeAfternoonInventoryDetailsSaveReqVO {

    @Schema(description = "id")
    private Integer id;

    @Schema(description = "午配库存单号")
    private String inventoryNo;

    @Schema(description = "商品编码")
    private String productCode;

    @Schema(description = "单价（元）")
    private BigDecimal saleAmount;

    @Schema(description = "午配库存")
    private BigDecimal afternoonInventory;

    @Schema(description = "预留量")
    private BigDecimal reservedQuantity;

    @Schema(description = "实际分配库存")
    private BigDecimal actualDistributeInventory;

    @Schema(description = "午配库存金额（元）")
    private BigDecimal afternoonInventoryAmount;

    @Schema(description = "午配库存明细列表")
    private List<DistributeAfternoonInventoryDetailsSaveReqVO> list;
}