package cn.iocoder.yudao.module.erp.controller.admin.forecastDailyTotal.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Map;

@Schema(description = "管理后台 - ERP 预测模型-历史销售数据和各单品明细 VO")
@Data
@ToString(callSuper = true)
@NoArgsConstructor
@AllArgsConstructor
public class HistoryDailySalesVO {
    private LocalDate date;
    private BigDecimal totalQuantity;
    private Map<String, BigDecimal> productSales; // 单品销售数据

    public void addProductSale(String productId, BigDecimal amount) {
        productSales.put(productId, amount);
    }
}
