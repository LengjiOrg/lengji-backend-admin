package cn.iocoder.yudao.module.pss.controller.admin.distributecheck.vo;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @author Administrator
 */
@Schema(description = "管理后台 - 分拣 Request VO")
@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class DistributeCheckScaleWeightVO {

    @Schema(description = "车重量")
    @NotNull(message = "车重量不能为空")
    private BigDecimal carWeight;

    @Schema(description = "盒重量")
    @NotNull(message = "盒重量不能为空")
    private BigDecimal boxWeight;

    @Schema(description = "盒数量")
    @NotNull(message = "盒数量不能为空")
    private BigDecimal boxPiecesQty;

    @Schema(description = "净重量")
    @NotNull(message = "净重量不能为空")
    private BigDecimal netWeight;

    @Schema(description = "称重人员")
    @NotNull(message = "称重人员不能为空")
    private String operatorId;

    @Schema(description = "秤编码")
    @NotNull(message = "秤编码不能为空")
    private String scaleCode;

}