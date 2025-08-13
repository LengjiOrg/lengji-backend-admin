package cn.iocoder.yudao.module.pss.controller.admin.distributecheck.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @author Administrator
 */
@Schema(description = "管理后台 - 分拣 Response VO")
@Data
public class DistributeResultDiffRespVO {

    @Schema(description = "配送类型")
    private Integer type;

    @Schema(description = "商品编码")
    private String productCode;

    @Schema(description = "商品")
    private String productName;

    @Schema(description = "门店编码")
    private String storeCode;

    @Schema(description = "门店名称")
    private String storeName;

    @Schema(description = "差异")
    private BigDecimal quantityDiff;

    @Schema(description = "早晨配差异")
    private BigDecimal morningQuantityDiff;

    @Schema(description = "九点配差异")
    private BigDecimal nineQuantityDiff;

}