package cn.iocoder.yudao.module.erp.controller.admin.forecastDailySalePlanProductShopDetail;

import static cn.iocoder.yudao.framework.apilog.core.enums.OperateTypeEnum.EXPORT;
import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

import cn.iocoder.yudao.framework.apilog.core.annotation.ApiAccessLog;
import cn.iocoder.yudao.framework.common.exception.enums.GlobalErrorCodeConstants;
import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.excel.core.util.ExcelUtils;
import cn.iocoder.yudao.module.erp.controller.admin.forecastDailySalePlanProductShopDetail.vo.ForecastDailySalePlanProductShopDetailPageReqVO;
import cn.iocoder.yudao.module.erp.controller.admin.forecastDailySalePlanProductShopDetail.vo.ForecastDailySalePlanProductShopDetailRespVO;
import cn.iocoder.yudao.module.erp.controller.admin.forecastDailySalePlanProductShopDetail.vo.ForecastDailySalePlanProductShopDetailSaveReqVO;
import cn.iocoder.yudao.module.erp.controller.admin.forecastDailySalePlanProductShopDetail.vo.ForecastDailySalePlanProductShopImportExcelVO;
import cn.iocoder.yudao.module.erp.dal.dataobject.forecastDailySalePlanProductShopDetail.ForecastDailySalePlanProductShopDetailDO;
import cn.iocoder.yudao.module.erp.service.forecastDailySalePlanProductShopDetail.ForecastDailySalePlanProductShopDetailService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.annotation.security.PermitAll;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import java.io.IOException;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

@Tag(name = "管理后台 - ERP 预测模型-每日各商品各门店销售总量计划记录")
@RestController
@RequestMapping("/erp/forecast-daily-sale-plan-product-shop-detail")
@Validated
public class ForecastDailySalePlanProductShopDetailController {

  @Resource
  private ForecastDailySalePlanProductShopDetailService forecastDailySalePlanProductShopDetailService;

  @PostMapping("/create")
  @Operation(summary = "创建ERP 预测模型-每日各商品各门店销售总量计划记录")
  @PreAuthorize("@ss.hasPermission('erp:forecast-daily-sale-plan-product-shop-detail:create')")
  public CommonResult<Long> createForecastDailySalePlanProductShopDetail(
      @Valid @RequestBody ForecastDailySalePlanProductShopDetailSaveReqVO createReqVO) {
    return success(
        forecastDailySalePlanProductShopDetailService.createForecastDailySalePlanProductShopDetail(
            createReqVO));
  }

  @PostMapping("/update-batch")
  @Operation(summary = "更新ERP 预测模型-每日各商品各门店销售总量计划记录")
  @PreAuthorize("@ss.hasPermission('erp:forecast-daily-sale-plan-product-shop-detail:update')")
  public CommonResult<List<ForecastDailySalePlanProductShopDetailRespVO>> updateForecastDailySalePlanProductShopDetail(@RequestParam("planId") Long planId,
      @RequestParam("hisSalesDateList") LocalDate[] hisSalesDateList,
      @Valid @RequestBody List<ForecastDailySalePlanProductShopDetailSaveReqVO> updateReqList) {
    return success(forecastDailySalePlanProductShopDetailService.updateForecastDailySalePlanProductShopDetail(planId,hisSalesDateList,
        Collections.emptyList(), updateReqList));
  }

  @DeleteMapping("/delete")
  @Operation(summary = "删除ERP 预测模型-每日各商品各门店销售总量计划记录")
  @Parameter(name = "id", description = "编号", required = true)
  @PreAuthorize("@ss.hasPermission('erp:forecast-daily-sale-plan-product-shop-detail:delete')")
  public CommonResult<Boolean> deleteForecastDailySalePlanProductShopDetail(
      @RequestParam("id") Long id) {
    forecastDailySalePlanProductShopDetailService.deleteForecastDailySalePlanProductShopDetail(id);
    return success(true);
  }

  @GetMapping("/get")
  @Operation(summary = "获得ERP 预测模型-每日各商品各门店销售总量计划记录")
  @Parameter(name = "id", description = "编号", required = true, example = "1024")
  @PreAuthorize("@ss.hasPermission('erp:forecast-daily-sale-plan-product-shop-detail:query')")
  public CommonResult<ForecastDailySalePlanProductShopDetailRespVO> getForecastDailySalePlanProductShopDetail(
      @RequestParam("id") Long id) {
    ForecastDailySalePlanProductShopDetailDO forecastDailySalePlanProductShopDetail = forecastDailySalePlanProductShopDetailService.getForecastDailySalePlanProductShopDetail(
        id);
    return success(BeanUtils.toBean(forecastDailySalePlanProductShopDetail,
        ForecastDailySalePlanProductShopDetailRespVO.class));
  }

  @GetMapping("/page")
  @Operation(summary = "获得ERP 预测模型-每日各商品各门店销售总量计划记录分页")
  @PreAuthorize("@ss.hasPermission('erp:forecast-daily-sale-plan-product-shop-detail:query')")
  public CommonResult<PageResult<ForecastDailySalePlanProductShopDetailRespVO>> getForecastDailySalePlanProductShopDetailPage(
      @Valid ForecastDailySalePlanProductShopDetailPageReqVO pageReqVO) {
    PageResult<ForecastDailySalePlanProductShopDetailDO> pageResult = forecastDailySalePlanProductShopDetailService.getForecastDailySalePlanProductShopDetailPage(
        pageReqVO);
    return success(
        BeanUtils.toBean(pageResult, ForecastDailySalePlanProductShopDetailRespVO.class));
  }

  @GetMapping("/export-excel")
  @Operation(summary = "导出ERP 预测模型-每日各商品各门店销售总量计划记录 Excel")
  @PreAuthorize("@ss.hasPermission('erp:forecast-daily-sale-plan-product-shop-detail:export')")
  @ApiAccessLog(operateType = EXPORT)
  public void exportForecastDailySalePlanProductShopDetailExcel(
      @Valid ForecastDailySalePlanProductShopDetailPageReqVO pageReqVO,
      HttpServletResponse response) throws IOException {
    pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
    List<ForecastDailySalePlanProductShopDetailDO> list = forecastDailySalePlanProductShopDetailService.getForecastDailySalePlanProductShopDetailPage(
        pageReqVO).getList();
    // 导出 Excel
    ExcelUtils.write(response, "ERP 预测模型-每日各商品各门店销售总量计划记录.xls", "数据",
        ForecastDailySalePlanProductShopDetailRespVO.class,
        BeanUtils.toBean(list, ForecastDailySalePlanProductShopDetailRespVO.class));
  }

  @PostMapping("/import")
  @Operation(summary = "导入 预测模型-导入商品门店预测总量 Excel")
  @PreAuthorize("@ss.hasPermission('erp:forecast-daily-sale-plan-product-shop-detail:update')")
  public CommonResult<String> importDailyProduct(@RequestParam("file") MultipartFile file,
      @RequestParam("id") Long id) throws Exception {
    List<ForecastDailySalePlanProductShopImportExcelVO> list = ExcelUtils.read(file,
        ForecastDailySalePlanProductShopImportExcelVO.class);
    forecastDailySalePlanProductShopDetailService.importDailyProduct(id, list);
    return success(GlobalErrorCodeConstants.SUCCESS.getMsg());
  }

  @GetMapping("/get-import-template")
  @Operation(summary = "获得导入商品门店预测总量模板")
  @PermitAll
  public void importTemplate(HttpServletResponse response) throws IOException {
    // 手动创建导出 demo
    List<ForecastDailySalePlanProductShopImportExcelVO> list = Arrays.asList(
        ForecastDailySalePlanProductShopImportExcelVO.builder().productCode("10101000")
            .productName("冷记卤牛肉")
            .shopCode("313001").shopName("民意市场店").productQty(BigDecimal.ONE).build(),
        ForecastDailySalePlanProductShopImportExcelVO.builder().productCode("10102000")
            .productName("冷记卤牛腱")
            .shopCode("313001").shopName("民意市场店").productQty(BigDecimal.TEN).build());
    // 输出
    ExcelUtils.write(response, "商品门店预测总量导入模板.xls", "数据",
        ForecastDailySalePlanProductShopImportExcelVO.class, list);
  }

}