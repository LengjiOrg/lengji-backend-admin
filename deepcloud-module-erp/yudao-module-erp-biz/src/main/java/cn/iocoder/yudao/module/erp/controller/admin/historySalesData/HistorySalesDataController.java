package cn.iocoder.yudao.module.erp.controller.admin.historySalesData;

import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.module.erp.service.historySalesData.HistorySalesDataService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.annotation.security.PermitAll;
import java.time.LocalDate;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * @author zong peng
 * @since 2025-07-08
 */
@Tag(name = "管理后台 - ERP 预测模型-历史数据模块")
@RestController
@RequestMapping("/erp/history")
@Validated
public class HistorySalesDataController {

  @Resource
  private HistorySalesDataService historySalesDataService;

  @GetMapping("/restore-empty")
  @Operation(summary = "ERP 预测模型-修复空盘数据")
  @PermitAll
  public CommonResult<String> restoreEmptyPlate(
      @RequestParam("startDate") LocalDate startDate, @RequestParam("endDate") LocalDate endDate) {
    historySalesDataService.restoreEmptyPlate(startDate, endDate);
    return success("");
  }
}
