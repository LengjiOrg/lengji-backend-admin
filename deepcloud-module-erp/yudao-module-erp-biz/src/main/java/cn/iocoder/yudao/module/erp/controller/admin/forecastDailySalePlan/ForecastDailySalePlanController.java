package cn.iocoder.yudao.module.erp.controller.admin.forecastDailySalePlan;

import static cn.iocoder.yudao.framework.apilog.core.enums.OperateTypeEnum.EXPORT;
import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

import cn.iocoder.yudao.framework.apilog.core.annotation.ApiAccessLog;
import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.excel.core.util.ExcelUtils;
import cn.iocoder.yudao.module.erp.controller.admin.forecastDailySalePlan.vo.ForecastDailySalePlanPageReqVO;
import cn.iocoder.yudao.module.erp.controller.admin.forecastDailySalePlan.vo.ForecastDailySalePlanRespVO;
import cn.iocoder.yudao.module.erp.controller.admin.forecastDailySalePlan.vo.ForecastDailySalePlanSaveReqVO;
import cn.iocoder.yudao.module.erp.dal.dataobject.forecastDailySalePlan1.ForecastDailySalePlanDO;
import cn.iocoder.yudao.module.erp.service.forecastDailySalePlan.ForecastDailySalePlanService;
import cn.iocoder.yudao.module.erp.service.forecastDailySalePlanProductShopDetail.ForecastDailySalePlanProductShopDetailService;
import cn.iocoder.yudao.module.erp.service.forecastDailySalePlanProductShopMorningDetail.ForecastDailySalePlanProductShopMorningDetailService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import java.io.IOException;
import java.util.List;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@Tag(name = "管理后台 - ERP 预测模型-每日销售计划记录")
@RestController
@RequestMapping("/erp/forecast-daily-sale-plan")
@Validated
public class ForecastDailySalePlanController {

  @Resource
  private ForecastDailySalePlanService forecastDailySalePlanService;
  @Resource
  private ForecastDailySalePlanProductShopDetailService forecastDailySalePlanProductShopDetailService;
  @Resource
  private ForecastDailySalePlanProductShopMorningDetailService forecastDailySalePlanProductShopMorningDetailService;

  @PostMapping("/create")
  @Operation(summary = "创建ERP 预测模型-每日销售计划记录")
  @PreAuthorize("@ss.hasPermission('erp:forecast-daily-sale-plan:create')")
  public CommonResult<Long> createForecastDailySalePlan(
      @Valid @RequestBody ForecastDailySalePlanSaveReqVO createReqVO) {
    return success(forecastDailySalePlanService.createForecastDailySalePlan(createReqVO));
  }

  @PutMapping("/update")
  @Operation(summary = "更新ERP 预测模型-每日销售计划记录")
  @PreAuthorize("@ss.hasPermission('erp:forecast-daily-sale-plan:update')")
  public CommonResult<Boolean> updateForecastDailySalePlan(
      @Valid @RequestBody ForecastDailySalePlanSaveReqVO updateReqVO) {
    forecastDailySalePlanService.updateForecastDailySalePlan(updateReqVO);
    return success(true);
  }

  @DeleteMapping("/delete")
  @Operation(summary = "删除ERP 预测模型-每日销售计划记录")
  @Parameter(name = "id", description = "编号", required = true)
  @PreAuthorize("@ss.hasPermission('erp:forecast-daily-sale-plan:delete')")
  public CommonResult<Boolean> deleteForecastDailySalePlan(@RequestParam("id") Long id) {
    forecastDailySalePlanService.deleteForecastDailySalePlan(id);
    return success(true);
  }

  @GetMapping("/get")
  @Operation(summary = "获得ERP 预测模型-每日销售计划记录")
  @Parameter(name = "id", description = "编号", required = true, example = "1024")
  @PreAuthorize("@ss.hasPermission('erp:forecast-daily-sale-plan:query')")
  public CommonResult<ForecastDailySalePlanRespVO> getForecastDailySalePlan(
      @RequestParam("id") Long id) {
    ForecastDailySalePlanDO forecastDailySalePlan = forecastDailySalePlanService.getForecastDailySalePlan(
        id);
    Long productShopDetailCount = forecastDailySalePlanProductShopDetailService.queryForecastProductShopDetailCountByPlanId(
        id);
    Long morningDistributeDetailCount = forecastDailySalePlanProductShopMorningDetailService.queryForecastMorningDistributeDetailCountByPlanId(
        id);
    ForecastDailySalePlanRespVO respVO = BeanUtils.toBean(forecastDailySalePlan,
        ForecastDailySalePlanRespVO.class);

    respVO.setProductShopDetailCount(productShopDetailCount);
    respVO.setProductShopMorningDisDetailCount(morningDistributeDetailCount);

    return success(respVO);
  }

  @GetMapping("/page")
  @Operation(summary = "获得ERP 预测模型-每日销售计划记录分页")
  @PreAuthorize("@ss.hasPermission('erp:forecast-daily-sale-plan:query')")
  public CommonResult<PageResult<ForecastDailySalePlanRespVO>> getForecastDailySalePlanPage(
      @Valid ForecastDailySalePlanPageReqVO pageReqVO) {
    PageResult<ForecastDailySalePlanDO> pageResult = forecastDailySalePlanService.getForecastDailySalePlanPage(
        pageReqVO);
    return success(BeanUtils.toBean(pageResult, ForecastDailySalePlanRespVO.class));
  }

  @GetMapping("/export-excel")
  @Operation(summary = "导出ERP 预测模型-每日销售计划记录 Excel")
  @PreAuthorize("@ss.hasPermission('erp:forecast-daily-sale-plan:export')")
  @ApiAccessLog(operateType = EXPORT)
  public void exportForecastDailySalePlanExcel(@Valid ForecastDailySalePlanPageReqVO pageReqVO,
      HttpServletResponse response) throws IOException {
    pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
    List<ForecastDailySalePlanDO> list = forecastDailySalePlanService.getForecastDailySalePlanPage(
        pageReqVO).getList();
    // 导出 Excel
    ExcelUtils.write(response, "ERP 预测模型-每日销售计划记录.xls", "数据",
        ForecastDailySalePlanRespVO.class,
        BeanUtils.toBean(list, ForecastDailySalePlanRespVO.class));
  }

}