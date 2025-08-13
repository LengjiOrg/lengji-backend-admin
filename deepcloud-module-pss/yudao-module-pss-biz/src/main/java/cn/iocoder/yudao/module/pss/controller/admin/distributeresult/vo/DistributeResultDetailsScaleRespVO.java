package cn.iocoder.yudao.module.pss.controller.admin.distributeresult.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @author Administrator
 */
@Schema(description = "管理后台 - 分拣数据总览 Response VO")
@Data
public class DistributeResultDetailsScaleRespVO {

    @Schema(description = "id")
    private Integer id;

    @Schema(description = "配送类型")
    private Integer type;

    @Schema(description = "日期")
    private String resultDate;

    @Schema(description = "线路")
    private Integer branchLine;

    @Schema(description = "配送序号")
    private Integer deliveryNo;

    @Schema(description = "门店编码")
    private String storeCode;

    @Schema(description = "门店名称")
    private String storeName;

    @Schema(description = "商品编码")
    private String productCode;

    @Schema(description = "商品名称")
    private String productName;

    @Schema(description = "计划数量")
    private BigDecimal planQty;

    @Schema(description = "订货数量")
    private BigDecimal orderQty;

    @Schema(description = "实际称重量")
    private BigDecimal actualWeight;

    @Schema(description = "早配实际称重量")
    private BigDecimal morningActualWeight;

    @Schema(description = "九点配实际称重量")
    private BigDecimal nineActualWeight;

}