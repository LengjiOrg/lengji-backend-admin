package cn.iocoder.yudao.module.erp.controller.admin.forecastDailyTotal.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.ToString;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Map;

@Schema(description = "管理后台 - ERP 预测模型-历史节日比率数据结构 VO")
@Data
@ToString(callSuper = true)
public class FestivalRatiosVO {
    private BigDecimal preEffectRatio;   // 节前影响期比率
    private BigDecimal mainFestivalRatio; // 正节日比率
    private BigDecimal postEffectRatio;  // 节后影响期比率
    private Map<LocalDate, BigDecimal> preEffectDailyRatios; // 节前每日占比
    private Map<LocalDate, BigDecimal> mainFestivalDailyRatios; // 正节日每日占比
    private Map<LocalDate, BigDecimal> postEffectDailyRatios; // 节后每日占比
}
