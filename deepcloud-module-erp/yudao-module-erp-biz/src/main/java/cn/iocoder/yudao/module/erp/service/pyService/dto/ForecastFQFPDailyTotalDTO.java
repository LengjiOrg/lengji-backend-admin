package cn.iocoder.yudao.module.erp.service.pyService.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import lombok.Data;

/**
 * @author zong peng
 * @since 2025-08-08
 */
@Data
public class ForecastFQFPDailyTotalDTO {

  @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
  private LocalDate ds;
  private BigDecimal prediction;


  public void setDs(String ds) {
    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss.SSS");
    this.ds = LocalDate.parse(ds, formatter);
  }


  public void setPrediction(BigDecimal prediction) {
    this.prediction = prediction.setScale(0, RoundingMode.HALF_UP);
  }
}
