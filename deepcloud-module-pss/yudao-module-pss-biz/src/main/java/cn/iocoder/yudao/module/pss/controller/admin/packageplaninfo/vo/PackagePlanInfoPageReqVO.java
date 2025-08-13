package cn.iocoder.yudao.module.pss.controller.admin.packageplaninfo.vo;

import cn.iocoder.yudao.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.math.BigDecimal;

/**
 * @author Administrator
 */
@Schema(description = "管理后台 - 包装计划模版信息分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class PackagePlanInfoPageReqVO extends PageParam {

    @Schema(description = "商品编码")
    private String productCode;

    @Schema(description = "包装规格")
    private String spec;

    @Schema(description = "重量（Kg）")
    private BigDecimal weight;

}