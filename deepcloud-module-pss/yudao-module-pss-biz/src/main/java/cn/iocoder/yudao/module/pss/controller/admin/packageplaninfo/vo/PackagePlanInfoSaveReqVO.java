package cn.iocoder.yudao.module.pss.controller.admin.packageplaninfo.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @author Administrator
 */
@Schema(description = "管理后台 - 包装计划模版信息新增/修改 Request VO")
@Data
public class PackagePlanInfoSaveReqVO {

    @Schema(description = "id")
    private Integer id;

    @Schema(description = "商品编码")
    private String productCode;

    @Schema(description = "包装规格")
    private String spec;

    @Schema(description = "重量（Kg）")
    private BigDecimal weight;

}