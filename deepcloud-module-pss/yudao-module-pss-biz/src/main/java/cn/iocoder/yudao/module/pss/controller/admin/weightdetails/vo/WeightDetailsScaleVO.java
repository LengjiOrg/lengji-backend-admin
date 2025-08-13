package cn.iocoder.yudao.module.pss.controller.admin.weightdetails.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.Date;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class WeightDetailsScaleVO {
    @Schema(description = "来源单据号")
    private String sourceNo;

    @Schema(description = "净重量")
    private BigDecimal netWeight;

    @Schema(description = "件数")
    private BigDecimal piecesQty;

    @Schema(description = "推车皮重")
    private BigDecimal tareTrolley;

    @Schema(description = "包装皮重")
    private BigDecimal tarePackage;

    @Schema(description = "秤台编码")
    private String scaleCode;

    @Schema(description = "操作员编号")
    private String operatorId;

    @Schema(description = "称重时间")
    private Date scaleTime;
}
