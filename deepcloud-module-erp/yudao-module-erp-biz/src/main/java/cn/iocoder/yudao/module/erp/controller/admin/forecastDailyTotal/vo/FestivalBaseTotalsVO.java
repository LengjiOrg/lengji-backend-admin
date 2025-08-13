package cn.iocoder.yudao.module.erp.controller.admin.forecastDailyTotal.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.ToString;

import java.math.BigDecimal;

@Schema(description = "管理后台 - ERP 预测模型-当前节日基数数据 VO")
@Data
@ToString(callSuper = true)
public class FestivalBaseTotalsVO {
    private BigDecimal preWeekTotal;    // 节前基数周总量
    private BigDecimal mainBaseTotal;   // 正节日基数总量
    private BigDecimal postWeekTotal;   // 节后基数周总量
}
