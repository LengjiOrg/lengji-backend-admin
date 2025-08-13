package cn.iocoder.yudao.module.pss.controller.admin.weightdetails.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import org.joda.time.DateTime;

import java.math.BigDecimal;

@Schema(description = "管理后台 - 称重明细新增/修改 Request VO")
@Data
public class WeightDetailsSaveReqVO {

    @Schema(description = "Id", requiredMode = Schema.RequiredMode.REQUIRED, example = "3689")
    private Integer id;

    @Schema(description = "版本号", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "版本号不能为空")
    private Integer version;

    @Schema(description = "来源单据号", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "来源单据号不能为空")
    private String sourceNo;

    @Schema(description = "净重量", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "净重量不能为空")
    private BigDecimal netWeight;

    @Schema(description = "件数", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "件数不能为空")
    private BigDecimal piecesQty;

    @Schema(description = "推车皮重", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "推车皮重不能为空")
    private BigDecimal tareTrolley;

    @Schema(description = "包装皮重", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "包装皮重不能为空")
    private BigDecimal tarePackage;

    @Schema(description = "秤台编码", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "秤台编码不能为空")
    private String scaleCode;

    @Schema(description = "称重时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "称重时间不能为空")
    private DateTime scaleTime;

    @Schema(description = "操作员编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "10986")
    @NotEmpty(message = "操作员编号不能为空")
    private String operatorId;

}