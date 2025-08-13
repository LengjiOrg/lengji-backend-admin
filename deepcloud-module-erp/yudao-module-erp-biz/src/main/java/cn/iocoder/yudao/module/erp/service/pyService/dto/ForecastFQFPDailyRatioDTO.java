package cn.iocoder.yudao.module.erp.service.pyService.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import lombok.Data;

/**
 * @author zong peng
 * @since 2025-08-09
 */
@Data
public class ForecastFQFPDailyRatioDTO {
  @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
  private LocalDate date;
  private String itemCode;
  private BigDecimal ratio;

  public void setDate(String date) {
    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss.SSS");
    this.date = LocalDate.parse(date, formatter);
  }
}
