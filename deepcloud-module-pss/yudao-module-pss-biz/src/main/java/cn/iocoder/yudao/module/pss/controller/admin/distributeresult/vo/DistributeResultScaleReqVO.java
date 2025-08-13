package cn.iocoder.yudao.module.pss.controller.admin.distributeresult.vo;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

/**
 * @author Administrator
 */
@Schema(description = "管理后台 - 分拣 Request VO")
@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class DistributeResultScaleReqVO {

    @Schema(description = "id")
    @NotNull(message = "id不能为空")
    private Integer id;

    @Schema(description = "配送类型")
    @NotNull(message = "配送类型不能为空")
    private Integer type;

    @Schema(description = "日期")
    @NotNull(message = "日期不能为空")
    private String resultDate;

    @Schema(description = "商品编码")
    private String productCode;

    @Schema(description = "门店编码")
    private String storeCode;

    @Schema(description = "实际称重量")
    @NotNull(message = "实际称重量不能为空")
    private BigDecimal actualWeight;

    @Schema(description = "称重人员")
    @NotNull(message = "称重人员不能为空")
    private String operatorId;

    @Schema(description = "秤编码")
    @NotNull(message = "秤编码不能为空")
    private String scaleCode;

    @Schema(description = "分拣集合")
    private List<DistributeResultScaleReqVO> distributeList;

}