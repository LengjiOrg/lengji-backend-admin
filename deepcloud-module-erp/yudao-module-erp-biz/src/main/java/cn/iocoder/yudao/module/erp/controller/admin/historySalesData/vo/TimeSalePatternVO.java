package cn.iocoder.yudao.module.erp.controller.admin.historySalesData.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import java.time.LocalDate;
import java.util.List;
import lombok.Data;
import lombok.ToString;

/**
 * @author zong peng
 * @since 2025-07-11
 */
@Schema(description = "管理后台 - ERP 预测模型- 日期时点销售数据 VO")
@Data
@ToString(callSuper = true)
public class TimeSalePatternVO {
  private LocalDate businessDate;
  private List<TimeSaleVO> timeSales;

  public TimeSalePatternVO(LocalDate businessDate, List<TimeSaleVO> timeSales) {
    this.businessDate = businessDate;
    this.timeSales = timeSales;
  }
}
