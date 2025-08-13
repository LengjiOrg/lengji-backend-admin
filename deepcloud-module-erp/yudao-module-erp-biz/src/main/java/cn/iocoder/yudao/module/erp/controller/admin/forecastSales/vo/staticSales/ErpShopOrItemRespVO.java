package cn.iocoder.yudao.module.erp.controller.admin.forecastSales.vo.staticSales;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(description = "门店或商品列表 Request VO")
@Data
public class ErpShopOrItemRespVO {
    @Schema(description = "编码", example = "313001、10101000")
    private String value;

    @Schema(description = "名称", example = "民意市场店、牛肉")
    private String label;
}
