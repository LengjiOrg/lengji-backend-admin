package cn.iocoder.yudao.module.erp.controller.admin.forecastDailyTotal.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Map;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Schema(description = "管理后台 - ERP 预测模型-年关预测数据分组辅助类 VO")
@Data
@ToString(callSuper = true)
@NoArgsConstructor
@AllArgsConstructor
public class LunarGroupVO {
  LocalDate startDate;
  LocalDate endDate;
  BigDecimal totalQty;
  Map<LocalDate, BigDecimal> dailyQty; // 每日数量
  Map<LocalDate, Map<String, BigDecimal>> dailyProductRatios; // 每日商品占比
}
