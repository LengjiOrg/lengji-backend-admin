package cn.iocoder.yudao.module.pss.controller.admin.distributeresult.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @author Administrator
 */
@Schema(description = "管理后台 - 分拣 Response VO")
@Data
public class DistributeResultStoreInfoVO {

    @Schema(description = "门店编码")
    private String storeCode;

    @Schema(description = "商品编码")
    private String productCode;

    @Schema(description = "线路")
    private Integer lineNo;

    @Schema(description = "实际称重量")
    private BigDecimal actualWeight;

    @Schema(description = "早配实际称重量")
    private BigDecimal morningActualWeight;

    @Schema(description = "九点配实际称重量")
    private BigDecimal nineActualWeight;

}