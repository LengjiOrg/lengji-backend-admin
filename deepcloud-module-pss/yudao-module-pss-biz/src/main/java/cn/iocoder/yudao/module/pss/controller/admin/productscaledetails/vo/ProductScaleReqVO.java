package cn.iocoder.yudao.module.pss.controller.admin.productscaledetails.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @author Administrator
 */
@Schema(description = "管理后台 - 成品单个称重 Request VO")
@Data
public class ProductScaleReqVO {

    @Schema(description = "日期")
    @NotNull(message = "日期不能为空")
    private String scaleDate;

    @Schema(description = "商品编码")
    @NotNull(message = "商品编码不能为空")
    private String productCode;

    @Schema(description = "数量")
    @NotNull(message = "数量不能为空")
    private BigDecimal quantity;

    @Schema(description = "件数")
    @NotNull(message = "件数不能为空")
    private BigDecimal piecesQty;
}