package cn.iocoder.yudao.module.erp.controller.admin.forecastDailyTotal.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Schema(description = "管理后台 - ERP 预测模型-年关预测上下文辅助类 VO")
@Data
@ToString(callSuper = true)
@NoArgsConstructor
@AllArgsConstructor
public class LunarForecastContextVO {
  private List<LunarGroupVO> historicalGroups = new ArrayList<>();
  private List<LunarGroupVO> currentGroups = new ArrayList<>();
  private LocalDate historicalFestivalStart;
  private LocalDate historicalFestivalEnd;
  private LocalDate currentFestivalStart;
  private LocalDate currentFestivalEnd;
  private int festivalGroupStartIndex = -1; // 年关五周起始组索引
  private int festivalGroupEndIndex = -1;   // 年关五周结束组索引
}
