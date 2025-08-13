package cn.iocoder.yudao.module.pss.controller.admin.productinfo.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author Administrator
 */
@Schema(description = "管理后台 - 商品信息 Response VO")
@Data
public class ProductRespVO {

    @Schema(description = "商品编码")
    private String productCode;

    @Schema(description = "商品名称")
    private String productName;

}
