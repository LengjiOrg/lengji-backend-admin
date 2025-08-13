package cn.iocoder.yudao.module.erp.controller.admin.forecastDailySalePlanProductDetail;

import static cn.iocoder.yudao.framework.apilog.core.enums.OperateTypeEnum.EXPORT;
import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;
import static cn.iocoder.yudao.framework.common.pojo.PageParam.PAGE_SIZE_NONE;

import cn.iocoder.yudao.framework.apilog.core.annotation.ApiAccessLog;
import cn.iocoder.yudao.framework.common.exception.enums.GlobalErrorCodeConstants;
import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.excel.core.util.ExcelUtils;
import cn.iocoder.yudao.module.erp.controller.admin.forecastDailySalePlanProductDetail.vo.ForecastDailySalePlanProductDetailPageReqVO;
import cn.iocoder.yudao.module.erp.controller.admin.forecastDailySalePlanProductDetail.vo.ForecastDailySalePlanProductDetailRespVO;
import cn.iocoder.yudao.module.erp.controller.admin.forecastDailySalePlanProductDetail.vo.ForecastDailySalePlanProductDetailSaveReqVO;
import cn.iocoder.yudao.module.erp.controller.admin.forecastDailySalePlanProductDetail.vo.ForecastDailySalePlanProductImportExcelVO;
import cn.iocoder.yudao.module.erp.dal.dataobject.forecastDailySalePlanProductDetail.ForecastDailySalePlanProductDetailDO;
import cn.iocoder.yudao.module.erp.service.forecastDailySalePlanProductDetail.ForecastDailySalePlanProductDetailService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.annotation.security.PermitAll;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.Arrays;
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

@Tag(name = "管理后台 - ERP 预测模型-每日各商品销售总量计划记录")
@RestController
@RequestMapping("/erp/forecast-daily-sale-plan-product-detail")
@Validated
public class ForecastDailySalePlanProductDetailController {

  @Resource
  private ForecastDailySalePlanProductDetailService forecastDailySalePlanProductDetailService;

  @PostMapping("/create")
  @Operation(summary = "创建ERP 预测模型-每日各商品销售总量计划记录")
  @PreAuthorize("@ss.hasPermission('erp:forecast-daily-sale-plan-product-detail:create')")
  public CommonResult<Long> createForecastDailySalePlanProductDetail(
      @Valid @RequestBody ForecastDailySalePlanProductDetailSaveReqVO createReqVO) {
    return success(
        forecastDailySalePlanProductDetailService.createForecastDailySalePlanProductDetail(
            createReqVO));
  }

  @PostMapping("/createOrUpdate-batch")
  @Operation(summary = "更新ERP 预测模型-每日各商品销售总量计划记录")
  @PreAuthorize("@ss.hasPermission('erp:forecast-daily-sale-plan-product-detail:update')")
  public CommonResult<List<ForecastDailySalePlanProductDetailRespVO>> createOrUpdateForecastDailySalePlanProductDetail(
      @RequestParam("planId") Long planId,
      @Valid @RequestBody List<ForecastDailySalePlanProductDetailSaveReqVO> createOrUpdateReqList) {
    return success(
        forecastDailySalePlanProductDetailService.createOrUpdateForecastDailySalePlanProductDetail(
            planId, createOrUpdateReqList));
  }

  @DeleteMapping("/delete")
  @Operation(summary = "删除ERP 预测模型-每日各商品销售总量计划记录")
  @Parameter(name = "id", description = "编号", required = true)
  @PreAuthorize("@ss.hasPermission('erp:forecast-daily-sale-plan-product-detail:delete')")
  public CommonResult<Boolean> deleteForecastDailySalePlanProductDetail(
      @RequestParam("id") Long id) {
    forecastDailySalePlanProductDetailService.deleteForecastDailySalePlanProductDetail(id);
    return success(true);
  }

  @GetMapping("/get")
  @Operation(summary = "获得ERP 预测模型-每日各商品销售总量计划记录")
  @Parameter(name = "id", description = "编号", required = true, example = "1024")
  @PreAuthorize("@ss.hasPermission('erp:forecast-daily-sale-plan-product-detail:query')")
  public CommonResult<ForecastDailySalePlanProductDetailRespVO> getForecastDailySalePlanProductDetail(
      @RequestParam("id") Long id) {
    ForecastDailySalePlanProductDetailDO forecastDailySalePlanProductDetail = forecastDailySalePlanProductDetailService.getForecastDailySalePlanProductDetail(
        id);
    return success(BeanUtils.toBean(forecastDailySalePlanProductDetail,
        ForecastDailySalePlanProductDetailRespVO.class));
  }

  @GetMapping("/page")
  @Operation(summary = "获得ERP 预测模型-每日各商品销售总量计划记录分页")
  @PreAuthorize("@ss.hasPermission('erp:forecast-daily-sale-plan-product-detail:query')")
  public CommonResult<PageResult<ForecastDailySalePlanProductDetailRespVO>> getForecastDailySalePlanProductDetailPage(
      @Valid ForecastDailySalePlanProductDetailPageReqVO pageReqVO) {
    pageReqVO.setPageSize(PAGE_SIZE_NONE);
    PageResult<ForecastDailySalePlanProductDetailDO> pageResult = forecastDailySalePlanProductDetailService.getForecastDailySalePlanProductDetailPage(
        pageReqVO);
    return success(BeanUtils.toBean(pageResult, ForecastDailySalePlanProductDetailRespVO.class));
  }

  @PostMapping("/syncForecastDailyProductDetail")
  @Operation(summary = "同步ERP 预测模型-同步单天各商品预测量")
  @PreAuthorize("@ss.hasPermission('erp:forecast-daily-sale-plan-product-detail:create')")
  public CommonResult<List<ForecastDailySalePlanProductDetailRespVO>> syncForecastDailyProductDetail(
      @RequestBody ForecastDailySalePlanProductDetailSaveReqVO reqVO) {
    return success(forecastDailySalePlanProductDetailService.syncForecastDailyProductDetail(reqVO));
  }

  @GetMapping("/export-excel")
  @Operation(summary = "导出ERP 预测模型-每日各商品销售总量计划记录 Excel")
  @PreAuthorize("@ss.hasPermission('erp:forecast-daily-sale-plan-product-detail:export')")
  @ApiAccessLog(operateType = EXPORT)
  public void exportForecastDailySalePlanProductDetailExcel(
      @Valid ForecastDailySalePlanProductDetailPageReqVO pageReqVO,
      HttpServletResponse response) throws IOException {
    pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
    List<ForecastDailySalePlanProductDetailDO> list = forecastDailySalePlanProductDetailService.getForecastDailySalePlanProductDetailPage(
        pageReqVO).getList();
    // 导出 Excel
    ExcelUtils.write(response, "ERP 预测模型-每日各商品销售总量计划记录.xls", "数据",
        ForecastDailySalePlanProductDetailRespVO.class,
        BeanUtils.toBean(list, ForecastDailySalePlanProductDetailRespVO.class));
  }


  @PostMapping("/import")
  @Operation(summary = "导入 预测模型-导入商品预测总量 Excel")
  @PreAuthorize("@ss.hasPermission('erp:forecast-daily-product-total:update')")
  public CommonResult<String> importDailyProduct(@RequestParam("file") MultipartFile file,
      @RequestParam("id") Long id) throws Exception {
    List<ForecastDailySalePlanProductImportExcelVO> list = ExcelUtils.read(file,
        ForecastDailySalePlanProductImportExcelVO.class);
    forecastDailySalePlanProductDetailService.importDailyProduct(id, list);
    return success(GlobalErrorCodeConstants.SUCCESS.getMsg());
  }

  @GetMapping("/get-import-template")
  @Operation(summary = "获得导入商品预测总量模板")
  @PermitAll
  public void importTemplate(HttpServletResponse response) throws IOException {
    // 手动创建导出 demo
    List<ForecastDailySalePlanProductImportExcelVO> list = Arrays.asList(
        ForecastDailySalePlanProductImportExcelVO.builder().productCode("10101000")
            .productName("冷记卤牛肉")
            .productQty(BigDecimal.ONE).build(),
        ForecastDailySalePlanProductImportExcelVO.builder().productCode("10102000")
            .productName("冷记卤牛腱")
            .productQty(BigDecimal.TEN).build());
    // 输出
    ExcelUtils.write(response, "商品预测总量导入模板.xls", "数据",
        ForecastDailySalePlanProductImportExcelVO.class, list);
  }

}