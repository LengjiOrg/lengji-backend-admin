package cn.iocoder.yudao.module.pss.controller.admin.distributecheck.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @author Administrator
 */
@Schema(description = "管理后台 - 分拣与复核差异 Response VO")
@Data
public class DistributeCheckRespVO {

    @Schema(description = "日期")
    private String resultDate;

    @Schema(description = "类型:1晨配;2早配;3午配;4九点配")
    private Integer type;

    @Schema(description = "类型")
    private String typeName;

    @Schema(description = "门店编码")
    private String storeCode;

    @Schema(description = "门店名称")
    private String storeName;

    @Schema(description = "秤编码")
    private String scaleCode;

    @Schema(description = "操作员")
    private String operatorId;

    @Schema(description = "净重量")
    private BigDecimal netWeight;

    @Schema(description = "车重量")
    private BigDecimal carWeight;

    @Schema(description = "盒重量")
    private BigDecimal boxWeight;

    @Schema(description = "盒数量")
    private BigDecimal boxPiecesQty;

    @Schema(description = "单品重量")
    private BigDecimal singleProductWeight;

    @Schema(description = "差异")
    private BigDecimal weightDiff;

}