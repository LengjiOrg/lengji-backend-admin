package cn.iocoder.yudao.module.erp.service.forecastDailySalePlanProductShopDetail;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.erp.enums.ErrorCodeConstants.FORECAST_DAILY_SALE_PLAN_PRODUCT_DETAIL_PRODUCT_STORE_REPEAT;
import static cn.iocoder.yudao.module.erp.enums.ErrorCodeConstants.FORECAST_DAILY_SALE_PLAN_PRODUCT_SHOP_DETAIL_NOT_EXISTS;
import static cn.iocoder.yudao.module.erp.enums.LogRecordConstants.ERP_FORECAST_EDIT_DAILY_PRODUCT_SHOP_SUCCESS;
import static cn.iocoder.yudao.module.erp.enums.LogRecordConstants.ERP_FORECAST_EDIT_DAILY_SALE_TYPE;
import static cn.iocoder.yudao.module.erp.enums.LogRecordConstants.ERP_FORECAST_TYPE;

import cn.hutool.core.collection.CollUtil;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.mybatis.core.query.MPJLambdaWrapperX;
import cn.iocoder.yudao.module.erp.controller.admin.forecastDailySalePlanProductShopDetail.vo.ForecastDailySalePlanProductShopDetailPageReqVO;
import cn.iocoder.yudao.module.erp.controller.admin.forecastDailySalePlanProductShopDetail.vo.ForecastDailySalePlanProductShopDetailRespVO;
import cn.iocoder.yudao.module.erp.controller.admin.forecastDailySalePlanProductShopDetail.vo.ForecastDailySalePlanProductShopDetailSaveReqVO;
import cn.iocoder.yudao.module.erp.controller.admin.forecastDailySalePlanProductShopDetail.vo.ForecastDailySalePlanProductShopImportExcelVO;
import cn.iocoder.yudao.module.erp.controller.admin.forecastSales.vo.staticSales.ErpForecastHisShopItemRespVO;
import cn.iocoder.yudao.module.erp.dal.dataobject.forecastDailySalePlan1.ForecastDailySalePlanDO;
import cn.iocoder.yudao.module.erp.dal.dataobject.forecastDailySalePlanProductDetail.ForecastDailySalePlanProductDetailDO;
import cn.iocoder.yudao.module.erp.dal.dataobject.forecastDailySalePlanProductShopDetail.ForecastDailySalePlanProductShopDetailDO;
import cn.iocoder.yudao.module.erp.dal.mysql.forecastDailySalePlan.ForecastDailySalePlanMapper;
import cn.iocoder.yudao.module.erp.dal.mysql.forecastDailySalePlanProductShopDetail.ForecastDailySalePlanProductShopDetailMapper;
import cn.iocoder.yudao.module.erp.framework.util.ForecastUtil;
import cn.iocoder.yudao.module.erp.service.forecastDailySalePlanProductShopMorningDetail.ForecastDailySalePlanProductShopMorningDetailService;
import cn.iocoder.yudao.module.erp.service.historySalesData.HistorySalesDataService;
import cn.iocoder.yudao.module.pss.api.productinfo.ProductInfoApi;
import cn.iocoder.yudao.module.pss.api.productinfo.dto.ProductInfoDto;
import cn.iocoder.yudao.module.pss.api.storeinfo.StoreInfoApi;
import cn.iocoder.yudao.module.pss.api.storeinfo.dto.StoreInfoRespDto;
import com.mzt.logapi.context.LogRecordContext;
import com.mzt.logapi.starter.annotation.LogRecord;
import jakarta.annotation.Resource;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

/**
 * ERP 预测模型-每日各商品各门店销售总量计划记录 Service 实现类
 *
 * @author zong peng
 */
@Service
@Validated
public class ForecastDailySalePlanProductShopDetailServiceImpl implements
    ForecastDailySalePlanProductShopDetailService {

  @Resource
  private ForecastDailySalePlanProductShopDetailMapper forecastDailySalePlanProductShopDetailMapper;
  @Resource
  private ForecastDailySalePlanMapper forecastDailySalePlanMapper;
  @Resource
  private ForecastDailySalePlanProductShopMorningDetailService forecastDailySalePlanProductShopMorningDetailService;
  @Resource
  private HistorySalesDataService historySalesDataService;

  @Resource
  private StoreInfoApi storeInfoApi;
  @Resource
  private ProductInfoApi productInfoApi;

  @Override
  public Long createForecastDailySalePlanProductShopDetail(
      ForecastDailySalePlanProductShopDetailSaveReqVO createReqVO) {
    // 插入
    ForecastDailySalePlanProductShopDetailDO forecastDailySalePlanProductShopDetail = BeanUtils.toBean(
        createReqVO, ForecastDailySalePlanProductShopDetailDO.class);
    forecastDailySalePlanProductShopDetailMapper.insert(forecastDailySalePlanProductShopDetail);
    // 返回
    return forecastDailySalePlanProductShopDetail.getId();
  }

  @Override
  @Transactional(rollbackFor = Exception.class)
  @LogRecord(type = ERP_FORECAST_TYPE, subType = ERP_FORECAST_EDIT_DAILY_SALE_TYPE, bizNo = "{{#planId}}",
      success = ERP_FORECAST_EDIT_DAILY_PRODUCT_SHOP_SUCCESS)
  public List<ForecastDailySalePlanProductShopDetailRespVO> updateForecastDailySalePlanProductShopDetail(
      Long planId, LocalDate[] hisSalesDateList,
      List<ForecastDailySalePlanProductDetailDO> forecastProductDetails,
      List<ForecastDailySalePlanProductShopDetailSaveReqVO> updateReqList) {

    // 1. 基础数据准备
    ForecastDailySalePlanDO forecastDailySalePlanDO = forecastDailySalePlanMapper.selectOne(
        ForecastDailySalePlanDO::getId, planId);
    if (forecastDailySalePlanDO == null) {
      return Collections.emptyList();
    }

    // 2. 检查门店商品数据是否存在
    if (!hasProductShopDetails(planId)) {
      initializeEmptyPlanDetails(forecastDailySalePlanDO, forecastProductDetails);
      return Collections.emptyList();
    }

    // 3. 校验历史日期参数
    if (!(hisSalesDateList != null && hisSalesDateList.length == 3)) {
      return Collections.emptyList();
    }

    // 4. 处理历史日期变更或第一步触发的场景
    if (isHistoryDatesChanged(forecastDailySalePlanDO, hisSalesDateList)
        || !forecastProductDetails.isEmpty()) {
      updatePlanWithNewDates(forecastDailySalePlanDO, hisSalesDateList, forecastProductDetails,
          updateReqList);
      return Collections.emptyList();
    }

    // 5. 处理手工调整更新
    if (CollUtil.isEmpty(updateReqList)) {
      return Collections.emptyList();
    }
    // 校验更新记录中是否存在重复，将更新的手工调整量存入数据库，使用最新的全天量继续计算早配
    validateProductShopCombinations(updateReqList);
    List<ForecastDailySalePlanProductShopDetailDO> forecastProductShopDetailList = processManualUpdates(
        planId, updateReqList);
    updateMorningDetails(forecastDailySalePlanDO, forecastProductShopDetailList);

    // 6. 记录日志并返回结果
    LogRecordContext.putVariable("planDate", forecastDailySalePlanDO.getDate());
    return forecastProductShopDetailList.stream()
        .sorted(Comparator.comparing(ForecastDailySalePlanProductShopDetailDO::getProductCode))
        .map(detail -> BeanUtils.toBean(detail, ForecastDailySalePlanProductShopDetailRespVO.class))
        .toList();
  }

  // === 辅助方法 ===
  private boolean hasProductShopDetails(Long planId) {
    ForecastDailySalePlanProductShopDetailPageReqVO reqVO = new ForecastDailySalePlanProductShopDetailPageReqVO();
    reqVO.setPlanId(planId).setPageNo(1).setPageSize(1);

    PageResult<ForecastDailySalePlanProductShopDetailDO> result =
        forecastDailySalePlanProductShopDetailMapper.selectPage(reqVO);

    return CollUtil.isNotEmpty(result.getList());
  }

  private void initializeEmptyPlanDetails(ForecastDailySalePlanDO plan,
      List<ForecastDailySalePlanProductDetailDO> forecastProductDetails) {
    List<ForecastDailySalePlanProductShopDetailDO> forecastProductShopDetailList = calculateDailySalePlanProductShopDetail(
        plan, forecastProductDetails, Collections.emptyList());
    updateMorningDetails(plan, forecastProductShopDetailList);
  }

  private boolean isHistoryDatesChanged(ForecastDailySalePlanDO plan, LocalDate[] newDates) {
    Set<LocalDate> newDateSet = Arrays.stream(newDates).collect(Collectors.toSet());
    Set<LocalDate> oldDateSet = Set.of(
        plan.getShopItemHisDate1(),
        plan.getShopItemHisDate2(),
        plan.getShopItemHisDate3()
    );
    return !oldDateSet.equals(newDateSet);
  }

  private void updatePlanWithNewDates(ForecastDailySalePlanDO plan, LocalDate[] newDates,
      List<ForecastDailySalePlanProductDetailDO> forecastProductDetails,
      List<ForecastDailySalePlanProductShopDetailSaveReqVO> updateList) {
    List<LocalDate> dateList = Arrays.stream(newDates).distinct().toList();
    plan.setShopItemHisDate1(dateList.get(0));
    plan.setShopItemHisDate2(dateList.get(1));
    plan.setShopItemHisDate3(dateList.get(2));

    List<ForecastDailySalePlanProductShopDetailDO> forecastProductShopDetailList = calculateDailySalePlanProductShopDetail(
        plan, forecastProductDetails, updateList);
    updateMorningDetails(plan, forecastProductShopDetailList);
  }

  private void validateProductShopCombinations(
      List<ForecastDailySalePlanProductShopDetailSaveReqVO> list) {
    Map<String, Long> combinationCounts = list.stream()
        .map(req -> req.getProductCode() + "-" + req.getShopCode())
        .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));

    if (combinationCounts.values().stream().anyMatch(count -> count > 1)) {
      throw exception(FORECAST_DAILY_SALE_PLAN_PRODUCT_DETAIL_PRODUCT_STORE_REPEAT);
    }
  }

  private List<ForecastDailySalePlanProductShopDetailDO> processManualUpdates(Long planId,
      List<ForecastDailySalePlanProductShopDetailSaveReqVO> reqList) {
    // 获取现有明细
    List<ForecastDailySalePlanProductShopDetailDO> existingDetails =
        forecastDailySalePlanProductShopDetailMapper.selectList(
            ForecastDailySalePlanProductShopDetailDO::getPlanId, planId);

    Set<Long> existingIds = existingDetails.stream()
        .map(ForecastDailySalePlanProductShopDetailDO::getId)
        .collect(Collectors.toSet());

    // 转换并过滤更新列表
    List<ForecastDailySalePlanProductShopDetailDO> updateList = reqList.stream()
        .map(req -> BeanUtils.toBean(req, ForecastDailySalePlanProductShopDetailDO.class))
        .peek(detail -> detail.setPlanId(planId))
        .filter(detail -> detail.getId() != null && detail.getId() != 0)
        .filter(detail -> existingIds.contains(detail.getId()))
        .toList();

    // 批量更新
    if (CollUtil.isNotEmpty(updateList)) {
      forecastDailySalePlanProductShopDetailMapper.updateBatch(updateList);
    }

    // 将更新列表转换为Map便于快速查找
    Map<Long, ForecastDailySalePlanProductShopDetailDO> updateMap = updateList.stream()
        .collect(Collectors.toMap(
            ForecastDailySalePlanProductShopDetailDO::getId,
            Function.identity()
        ));

    // 更新existingDetails，用于后续早配计算
    existingDetails.forEach(existingDetail -> {
      ForecastDailySalePlanProductShopDetailDO updateDetail = updateMap.get(existingDetail.getId());
      if (updateDetail != null) {
        existingDetail.setFixRatio(updateDetail.getFixRatio());
        existingDetail.setFixValue(updateDetail.getFixValue());
        existingDetail.setProductShopConfirmPlan(updateDetail.getProductShopConfirmPlan());
      }
    });

    return existingDetails;
  }

  /**
   * 基于更新后的门店商品全天量，计算早配预估分配量
   */
  private void updateMorningDetails(ForecastDailySalePlanDO plan,
      List<ForecastDailySalePlanProductShopDetailDO> forecastProductShopDetailList) {
    forecastDailySalePlanProductShopMorningDetailService.updateForecastDailySalePlanProductShopMorningDetail(
        plan.getId(),
        new LocalDate[]{plan.getShopItemMorningDisDate1(), plan.getShopItemMorningDisDate2(),
            plan.getShopItemMorningDisDate3()}, forecastProductShopDetailList, Collections.emptyList()
    );
  }

  // 定义复合键
  record DateProductKey(LocalDate date, String productCode) {

  }

  record DateShopProductKey(LocalDate date, String shopCode, String productCode) {

  }

  private List<ForecastDailySalePlanProductShopDetailDO> calculateDailySalePlanProductShopDetail(
      ForecastDailySalePlanDO forecastDailySalePlanDO,
      List<ForecastDailySalePlanProductDetailDO> forecastProductDetails,
      List<ForecastDailySalePlanProductShopDetailSaveReqVO> updateReqList) {

    if (forecastDailySalePlanDO == null) {
      return Collections.emptyList();
    }

    // 1. 初始化历史日期
    initializeHistoryDates(forecastDailySalePlanDO);

    // 2. 获取基础数据
    List<ErpForecastHisShopItemRespVO> sales = getHistoricalSalesData(forecastDailySalePlanDO);
    List<ProductInfoDto> products = getProductInfos();
    List<StoreInfoRespDto> shops = getShopInfos();
    List<ForecastDailySalePlanProductShopDetailDO> forecastProductShopDetails = getForecastProductShopDetails(
        forecastDailySalePlanDO.getId());

    // 3. 准备销售数据缓存
    Map<DateProductKey, BigDecimal> productSales = buildProductSalesCache(sales);
    Map<DateShopProductKey, BigDecimal> shopProductSales = buildShopProductSalesCache(sales);

    // 4. 应用手工调整量
    applyManualAdjustments(forecastProductShopDetails, updateReqList);

    // 5. 计算分配比例并更新记录
    calculateDistribution(forecastDailySalePlanDO, products, shops, forecastProductDetails,
        forecastProductShopDetails, productSales, shopProductSales);

    // 6. 保存结果
    saveResults(forecastDailySalePlanDO, forecastProductShopDetails);

    return forecastProductShopDetails;
  }

  // === 辅助方法 ===
  private void initializeHistoryDates(ForecastDailySalePlanDO plan) {
    if (plan.getShopItemHisDate1() != null && plan.getShopItemHisDate2() != null &&
        plan.getShopItemHisDate3() != null) {
      return;
    }

    LocalDate forecastDate = plan.getDate();
    plan.setShopItemHisDate1(forecastDate.minusDays(7));
    plan.setShopItemHisDate2(forecastDate.minusDays(14));
    plan.setShopItemHisDate3(ForecastUtil.adjustDate(forecastDate));
  }

  private List<ErpForecastHisShopItemRespVO> getHistoricalSalesData(ForecastDailySalePlanDO plan) {
    return historySalesDataService.getChSaleForPercent(
        Arrays.asList(plan.getShopItemHisDate1(), plan.getShopItemHisDate2(),
            plan.getShopItemHisDate3()), plan.getDate()
    );
  }

  private List<ProductInfoDto> getProductInfos() {
    return productInfoApi.getProductInfoList().getCheckedData().stream()
        .filter(x -> !x.getOffShelf() && !x.getSaleProportion())
        .sorted(Comparator.comparing(ProductInfoDto::getProductCode))
        .toList();
  }

  private List<StoreInfoRespDto> getShopInfos() {
    return storeInfoApi.getStoreInfoList().getCheckedData().stream()
        .filter(x -> !x.getCalculateProportion() && !x.getCloseStore())
        .sorted(Comparator.comparing(StoreInfoRespDto::getStoreCode))
        .toList();
  }

  private List<ForecastDailySalePlanProductShopDetailDO> getForecastProductShopDetails(
      Long planId) {
    return forecastDailySalePlanProductShopDetailMapper.selectList(
        ForecastDailySalePlanProductShopDetailDO::getPlanId, planId);
  }

  private Map<DateProductKey, BigDecimal> buildProductSalesCache(
      List<ErpForecastHisShopItemRespVO> sales) {
    return sales.stream()
        .collect(Collectors.groupingBy(
            s -> new DateProductKey(s.getSaleDate(), s.getItemCode()),
            Collectors.mapping(ErpForecastHisShopItemRespVO::getAbsSaleQty,
                Collectors.reducing(BigDecimal.ZERO, BigDecimal::add))
        ));
  }

  private Map<DateShopProductKey, BigDecimal> buildShopProductSalesCache(
      List<ErpForecastHisShopItemRespVO> sales) {
    return sales.stream()
        .collect(Collectors.groupingBy(
            s -> new DateShopProductKey(s.getSaleDate(), s.getShopCode(), s.getItemCode()),
            Collectors.mapping(ErpForecastHisShopItemRespVO::getAbsSaleQty,
                Collectors.reducing(BigDecimal.ZERO, BigDecimal::add))
        ));
  }

  /**
   * 将手工调整量更新到明细记录里，后期统一计算结果
   */
  private void applyManualAdjustments(
      List<ForecastDailySalePlanProductShopDetailDO> forecastProductShopDetails,
      List<ForecastDailySalePlanProductShopDetailSaveReqVO> updateReqList) {
    Map<String, ForecastDailySalePlanProductShopDetailSaveReqVO> adjustmentMap = updateReqList.stream()
        .collect(Collectors.toMap(
            req -> req.getShopCode() + "_" + req.getProductCode(),
            Function.identity()
        ));

    forecastProductShopDetails.forEach(detail -> {
      String key = detail.getShopCode() + "_" + detail.getProductCode();
      if (adjustmentMap.containsKey(key)) {
        ForecastDailySalePlanProductShopDetailSaveReqVO adjustment = adjustmentMap.get(key);
        detail.setFixRatio(adjustment.getFixRatio());
        detail.setFixValue(adjustment.getFixValue());
      }
    });
  }

  /**
   * 按照商品逐个计算各个门店的全天预估销售量
   */
  private void calculateDistribution(ForecastDailySalePlanDO plan,
      List<ProductInfoDto> products,
      List<StoreInfoRespDto> shops,
      List<ForecastDailySalePlanProductDetailDO> forecastProductDetails,
      List<ForecastDailySalePlanProductShopDetailDO> forecastProductShopDetails,
      Map<DateProductKey, BigDecimal> productSales,
      Map<DateShopProductKey, BigDecimal> shopProductSales) {

    for (ProductInfoDto product : products) {
      // 获取商品总量
      BigDecimal productTotal = forecastProductDetails.stream()
          .filter(d -> d.getProductCode().equals(product.getProductCode()))
          .map(ForecastDailySalePlanProductDetailDO::getProductConfirmPlan)
          .reduce(BigDecimal.ZERO, BigDecimal::add);

      for (StoreInfoRespDto shop : shops) {
        ForecastDailySalePlanProductShopDetailDO detail = getOrCreateDetail(
            forecastProductShopDetails, plan.getId(), shop, product);

        BigDecimal avgPercent = calculateAveragePercentage(
            plan, shop.getStoreCode(), product.getProductCode(), productSales, shopProductSales);

        // 计算预测和确认量
        BigDecimal forecast = avgPercent.multiply(productTotal).setScale(2, RoundingMode.HALF_UP);
        BigDecimal confirmed = forecast.multiply(detail.getFixRatio())
            .add(detail.getFixValue())
            .setScale(2, RoundingMode.HALF_UP);

        detail.setProductShopForecastPlan(forecast);
        detail.setProductShopConfirmPlan(confirmed);
      }
    }
  }

  /**
   * 根据门店商品，筛选已存在记录返回；若不存在则新增一条并返回
   */
  private ForecastDailySalePlanProductShopDetailDO getOrCreateDetail(
      List<ForecastDailySalePlanProductShopDetailDO> details, Long planId,
      StoreInfoRespDto shop, ProductInfoDto product) {

    return details.stream()
        .filter(d -> d.getShopCode().equals(shop.getStoreCode()) &&
            d.getProductCode().equals(product.getProductCode()))
        .findFirst().orElseGet(() -> {
          ForecastDailySalePlanProductShopDetailDO newDetail = new ForecastDailySalePlanProductShopDetailDO()
              .setPlanId(planId)
              .setShopCode(shop.getStoreCode())
              .setShopName(shop.getStoreName())
              .setProductCode(product.getProductCode())
              .setProductName(product.getProductName())
              .setFixRatio(BigDecimal.ONE)
              .setFixValue(BigDecimal.ZERO);
          details.add(newDetail);
          return newDetail;
        });
  }

  /**
   * 计算三个日期的平均占比
   */
  private BigDecimal calculateAveragePercentage(ForecastDailySalePlanDO plan, String shopCode,
      String productCode,
      Map<DateProductKey, BigDecimal> productSales,
      Map<DateShopProductKey, BigDecimal> shopProductSales) {
    // 计算三个日期的占比
    BigDecimal percent1 = calculateDailyPercentage(
        plan.getShopItemHisDate1(), shopCode, productCode, productSales, shopProductSales);
    BigDecimal percent2 = calculateDailyPercentage(
        plan.getShopItemHisDate2(), shopCode, productCode, productSales, shopProductSales);
    BigDecimal percent3 = calculateDailyPercentage(
        plan.getShopItemHisDate3(), shopCode, productCode, productSales, shopProductSales);

    // 计算平均占比
    return percent1.add(percent2).add(percent3)
        .divide(BigDecimal.valueOf(3), 4, RoundingMode.HALF_UP);
  }

  /**
   * 根据传入的门店和商品，计算门店商品占全天商品总销量的占比
   */
  private BigDecimal calculateDailyPercentage(LocalDate date, String shopCode, String productCode,
      Map<DateProductKey, BigDecimal> productSales,
      Map<DateShopProductKey, BigDecimal> shopProductSales) {
    BigDecimal totalSales = productSales.getOrDefault(
        new DateProductKey(date, productCode), BigDecimal.ZERO);

    if (totalSales.compareTo(BigDecimal.ZERO) == 0) {
      return BigDecimal.ZERO;
    }

    BigDecimal shopSales = shopProductSales.getOrDefault(
        new DateShopProductKey(date, shopCode, productCode), BigDecimal.ZERO);

    return shopSales.divide(totalSales, 4, RoundingMode.HALF_UP);
  }

  /**
   * 主表直接更新，明细记录按主键id判断执行插入或更新
   */
  private void saveResults(ForecastDailySalePlanDO plan,
      List<ForecastDailySalePlanProductShopDetailDO> details) {
    forecastDailySalePlanMapper.updateById(plan);

    // 分批处理插入和更新
    List<ForecastDailySalePlanProductShopDetailDO> insertList = details.stream()
        .filter(d -> d.getId() == null || d.getId() == 0)
        .toList();

    List<ForecastDailySalePlanProductShopDetailDO> updateList = details.stream()
        .filter(d -> d.getId() != null && d.getId() != 0)
        .toList();

    if (CollUtil.isNotEmpty(insertList)) {
      forecastDailySalePlanProductShopDetailMapper.insertBatch(insertList, 6000);
    }

    if (CollUtil.isNotEmpty(updateList)) {
      forecastDailySalePlanProductShopDetailMapper.updateBatch(updateList, 6000);
    }
  }

  @Override
  public List<ForecastDailySalePlanProductShopDetailRespVO> getDailySalePlanProductShopDetailBySaleDate(LocalDate date) {
    MPJLambdaWrapperX<ForecastDailySalePlanProductShopDetailDO> wrapper = new MPJLambdaWrapperX<ForecastDailySalePlanProductShopDetailDO>()
        .innerJoin(ForecastDailySalePlanDO.class, ForecastDailySalePlanDO::getId,
            ForecastDailySalePlanProductShopDetailDO::getPlanId)
        .selectAll(ForecastDailySalePlanProductShopDetailDO.class)
        .eq(ForecastDailySalePlanDO::getDate, date);

    return forecastDailySalePlanProductShopDetailMapper.selectJoinList(
        ForecastDailySalePlanProductShopDetailRespVO.class, wrapper);
  }

  @Override
  public void deleteForecastDailySalePlanProductShopDetail(Long id) {
    // 校验存在
    validateForecastDailySalePlanProductShopDetailExists(id);
    // 删除
    forecastDailySalePlanProductShopDetailMapper.deleteById(id);
  }

  private void validateForecastDailySalePlanProductShopDetailExists(Long id) {
    if (forecastDailySalePlanProductShopDetailMapper.selectById(id) == null) {
      throw exception(FORECAST_DAILY_SALE_PLAN_PRODUCT_SHOP_DETAIL_NOT_EXISTS);
    }
  }

  @Override
  public ForecastDailySalePlanProductShopDetailDO getForecastDailySalePlanProductShopDetail(
      Long id) {
    return forecastDailySalePlanProductShopDetailMapper.selectById(id);
  }

  @Override
  public PageResult<ForecastDailySalePlanProductShopDetailDO> getForecastDailySalePlanProductShopDetailPage(
      ForecastDailySalePlanProductShopDetailPageReqVO pageReqVO) {
    return forecastDailySalePlanProductShopDetailMapper.selectPage(pageReqVO);
  }

  @Override
  public void importDailyProduct(Long id,
      List<ForecastDailySalePlanProductShopImportExcelVO> importList) {
    // 1. 根据日计划id查询商品门店总量计划明细，将结果转换为key=productCode|shopCode，value=DO的Map，提升查找效率
    Map<String, ForecastDailySalePlanProductShopDetailDO> existMap = forecastDailySalePlanProductShopDetailMapper.selectList(
        ForecastDailySalePlanProductShopDetailDO::getPlanId, id).stream().collect(
        Collectors.toMap(x -> String.join("|", x.getProductCode(), x.getShopCode()),
            Function.identity()));

    // 2. 预初始化新增列表和更新列表
    List<ForecastDailySalePlanProductShopDetailDO> insertList = new ArrayList<>();
    List<ForecastDailySalePlanProductShopDetailDO> updateList = new ArrayList<>();

    // 3. 遍历导入数据
    for (ForecastDailySalePlanProductShopImportExcelVO importVO : importList) {
      // 3.1 生成复合键,直接从Map中查找
      String compositeKey = String.join("|", importVO.getProductCode(), importVO.getShopCode());
      ForecastDailySalePlanProductShopDetailDO existDO = existMap.get(compositeKey);

      if (existDO == null) {
        // 新增：创建新对象并加入新增列表，新增的调整系数默认为1，调整量默认为0,导入数据即确认数据
        insertList.add(new ForecastDailySalePlanProductShopDetailDO()
            .setPlanId(id)
            .setShopCode(importVO.getShopCode())
            .setProductCode(importVO.getProductCode())
            .setProductName(importVO.getProductName())
            .setProductShopForecastPlan(importVO.getProductQty())
            .setFixRatio(BigDecimal.ONE)
            .setFixValue(BigDecimal.ZERO)
            .setProductShopConfirmPlan(importVO.getProductQty()));
      } else {
        // 更新：仅当数量变化时才更新，避免无效更新。采用导入数据的调整系数和调整量重置为初始值1和0
        if (!Objects.equals(existDO.getProductShopForecastPlan(), importVO.getProductQty())) {
          updateList.add(existDO
              .setProductShopForecastPlan(importVO.getProductQty())
              .setFixRatio(BigDecimal.ONE)
              .setFixValue(BigDecimal.ZERO)
              .setProductShopConfirmPlan(importVO.getProductQty()));
        }
      }
    }

    // 4. 批量操作
    if (!insertList.isEmpty()) {
      forecastDailySalePlanProductShopDetailMapper.insertBatch(insertList);
    }
    if (!updateList.isEmpty()) {
      forecastDailySalePlanProductShopDetailMapper.updateBatch(updateList);
    }
  }

  @Override
  public Long queryForecastProductShopDetailCountByPlanId(Long planId) {
    return forecastDailySalePlanProductShopDetailMapper.selectCount(
        ForecastDailySalePlanProductShopDetailDO::getPlanId, planId);
  }
}