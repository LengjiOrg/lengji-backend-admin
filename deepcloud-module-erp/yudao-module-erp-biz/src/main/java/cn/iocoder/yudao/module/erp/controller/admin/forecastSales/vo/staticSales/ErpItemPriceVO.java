package cn.iocoder.yudao.module.erp.controller.admin.forecastSales.vo.staticSales;

import io.swagger.v3.oas.annotations.media.Schema;
import java.math.BigDecimal;
import lombok.Data;

@Schema(description = "门店或商品列表 Request VO")
@Data
public class ErpItemPriceVO {
    @Schema(description = "商品编码", example = "10101000")
    private String itemCode;

    @Schema(description = "商品名称", example = "冷记卤牛肉")
    private String itemName;

    @Schema(description = "商品价格", example = "198.80")
    private BigDecimal itemPrice;
}
