package cn.iocoder.yudao.module.erp.controller.admin.py;

import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.module.erp.service.pyService.PyFunctionService;
import cn.iocoder.yudao.module.erp.service.pyService.dto.ForecastFQFPDailyRatioDTO;
import cn.iocoder.yudao.module.erp.service.pyService.dto.ForecastFQFPDailyTotalDTO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.annotation.security.PermitAll;
import java.time.LocalDate;
import java.util.List;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * @author zong peng
 * @since 2025-08-08
 */
@Tag(name = "管理后台 - ERP py脚本")
@RestController
@RequestMapping("/erp/py")
@Validated
public class pyServiceController {

  @Resource
  private PyFunctionService pyFunctionService;

  @GetMapping("/fqfp-daily-total")
  @Operation(summary = "夫妻肺片全天总量")
  @PermitAll
  public CommonResult<List<ForecastFQFPDailyTotalDTO>> getForecastFQFPDailyQty(
      @RequestParam("forecastStartDate") LocalDate forecastStartDate,
      @RequestParam("forecastEndDate") LocalDate forecastEndDate) {
    return success(pyFunctionService.forecastFQFPDailyQty(forecastStartDate, forecastEndDate));
  }

  @GetMapping("/fqfp-daily-ratio")
  @Operation(summary = "夫妻肺片全天总量")
  @PermitAll
  public CommonResult<List<ForecastFQFPDailyRatioDTO>> getForecastFQFPDailyRatio(
      @RequestParam("forecastStartDate") LocalDate forecastStartDate,
      @RequestParam("forecastEndDate") LocalDate forecastEndDate) {
    return success(pyFunctionService.forecastFQFPDailyRatio(forecastStartDate, forecastEndDate));
  }
}
