package cn.iocoder.yudao.module.erp.controller.admin.forecastDailyTotal.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.ToString;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;

@Schema(description = "管理后台 - ERP 预测模型-每日全天预测总量和各单品量 VO")
@Data
@ToString(callSuper = true)
public class ForecastDailyResultVO {
    private LocalDate date;
    private BigDecimal totalQuantity;
    private Map<String, BigDecimal> productForecast;

    public ForecastDailyResultVO(LocalDate date) {
        this.date = date;
        this.productForecast = new HashMap<>();
    }
}
