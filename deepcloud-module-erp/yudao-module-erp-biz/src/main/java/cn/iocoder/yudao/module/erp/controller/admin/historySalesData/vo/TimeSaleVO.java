package cn.iocoder.yudao.module.erp.controller.admin.historySalesData.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import java.math.BigDecimal;
import java.time.LocalTime;
import lombok.Data;
import lombok.ToString;

/**
 * @author zong peng
 * @since 2025-07-11
 */
@Schema(description = "管理后台 - ERP 预测模型-具体时点销售数据 VO")
@Data
@ToString(callSuper = true)
public class TimeSaleVO {
  private LocalTime time;
  private BigDecimal cumulativeQty;

  public TimeSaleVO(LocalTime time, BigDecimal cumulativeQty) {
    this.time = time;
    this.cumulativeQty = cumulativeQty == null ? BigDecimal.ZERO : cumulativeQty;
  }
}
