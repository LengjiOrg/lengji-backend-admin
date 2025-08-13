package cn.iocoder.yudao.module.pss.controller.admin.distributepackageplan.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @author Administrator
 */
@Schema(description = "管理后台 - 早配结果包装计划新增/修改 Request VO")
@Data
public class DistributePackagePlanSaveReqVO {

    @Schema(description = "id", requiredMode = Schema.RequiredMode.REQUIRED, example = "15365")
    private Integer id;

    @Schema(description = "早配结果单号")
    private String resultNo;

    @Schema(description = "日期")
    private String resultDate;

    @Schema(description = "商品编码")
    private String productCode;

    @Schema(description = "包装规格")
    private String spec;

    @Schema(description = "重量（Kg）")
    private BigDecimal weight;

    @Schema(description = "包装个数")
    private BigDecimal piecesQty;

}