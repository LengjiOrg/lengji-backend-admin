package cn.iocoder.yudao.module.erp.service.pyService;

import cn.iocoder.yudao.module.erp.service.pyService.dto.ForecastFQFPDailyRatioDTO;
import cn.iocoder.yudao.module.erp.service.pyService.dto.ForecastFQFPDailyTotalDTO;
import java.time.LocalDate;
import java.util.List;

/**
 * @author zong peng
 * @since 2025-08-08
 */
public interface PyFunctionService {

  /**
   * 按日期预测夫妻肺片的全天总量
   *
   * @param forecastStartDate 预测起始日期
   * @param forecastEndDate 预测起始日期
   */
  List<ForecastFQFPDailyTotalDTO> forecastFQFPDailyQty(LocalDate forecastStartDate, LocalDate forecastEndDate);

  /**
   * 按日期预测夫妻肺片的全天各小单品的占比
   *
   * @param forecastStartDate 预测起始日期
   * @param forecastEndDate 预测起始日期
   */
  List<ForecastFQFPDailyRatioDTO> forecastFQFPDailyRatio(LocalDate forecastStartDate, LocalDate forecastEndDate);

}
