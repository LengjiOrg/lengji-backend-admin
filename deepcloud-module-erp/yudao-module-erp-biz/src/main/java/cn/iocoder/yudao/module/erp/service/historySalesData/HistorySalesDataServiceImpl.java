package cn.iocoder.yudao.module.erp.service.historySalesData;

import cn.hutool.core.util.StrUtil;
import cn.iocoder.yudao.module.erp.controller.admin.forecastDailyTotal.vo.HistoryDailySalesVO;
import cn.iocoder.yudao.module.erp.controller.admin.forecastSales.vo.staticSales.ErpForecastHisShopItemReqVO;
import cn.iocoder.yudao.module.erp.controller.admin.forecastSales.vo.staticSales.ErpForecastHisShopItemRespVO;
import cn.iocoder.yudao.module.erp.controller.admin.historySalesData.vo.CacheKeyVO;
import cn.iocoder.yudao.module.erp.controller.admin.historySalesData.vo.TimeSalePatternVO;
import cn.iocoder.yudao.module.erp.controller.admin.historySalesData.vo.TimeSaleVO;
import cn.iocoder.yudao.module.erp.dal.dataobject.forecastHoliday.ForecastHolidayDO;
import cn.iocoder.yudao.module.erp.dal.dataobject.forecastInfluence.ForecastInfluenceDO;
import cn.iocoder.yudao.module.erp.dal.dataobject.forecastTemplateStore.ForecastTemplateStoreDO;
import cn.iocoder.yudao.module.erp.dal.mysql.forecastInfluence.ForecastInfluenceMapper;
import cn.iocoder.yudao.module.erp.dal.mysql.forecastSales.ErpForecastSalesMapper;
import cn.iocoder.yudao.module.erp.dal.mysql.forecastTemplateStore.ForecastTemplateStoreMapper;
import cn.iocoder.yudao.module.erp.service.clickhouseDataSource.ClickhouseDataSourceService;
import cn.iocoder.yudao.module.pss.api.productinfo.ProductInfoApi;
import cn.iocoder.yudao.module.pss.api.productinfo.dto.ProductInfoDto;
import cn.iocoder.yudao.module.pss.api.storeinfo.StoreInfoApi;
import cn.iocoder.yudao.module.pss.api.storeinfo.dto.StoreInfoRespDto;
import jakarta.annotation.Resource;
import java.lang.reflect.Field;
import java.math.BigDecimal;
import java.math.MathContext;
import java.math.RoundingMode;
import java.time.DayOfWeek;
import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.stream.Collectors;
import java.util.stream.LongStream;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

/**
 * @author zong peng
 * @since 2025-07-04
 */
@Service
@Validated
@Slf4j
public class HistorySalesDataServiceImpl implements HistorySalesDataService {

  @Resource
  private ErpForecastSalesMapper forecastSalesMapper;

  @Resource
  private ProductInfoApi productInfoApi;
  @Resource
  private StoreInfoApi storeInfoApi;

  @Resource
  private ClickhouseDataSourceService clickhouseDataSourceService;

  @Resource
  private ForecastInfluenceMapper influenceMapper;
  @Resource
  private ForecastTemplateStoreMapper forecastTemplateStoreMapper;

  // 关键时间点常量
  private static final LocalTime MORNING_END = LocalTime.of(15, 0);
  private static final LocalTime AFTERNOON_END = LocalTime.of(19, 0);
  private static final int REFERENCE_HOURS = 3;

  // 反射字段缓存 -- 根据时间点获取对应时点销量的字段
  private static final Map<String, Field> FIELD_CACHE = new ConcurrentHashMap<>();

  // 时间点 映射字段名
  private static final Map<LocalTime, String> TIME_POINTS = Map.ofEntries(
      Map.entry(LocalTime.of(7, 0), "saleQty7"),
      Map.entry(LocalTime.of(8, 0), "saleQty8"),
      Map.entry(LocalTime.of(9, 0), "saleQty9"),
      Map.entry(LocalTime.of(10, 0), "saleQty10"),
      Map.entry(LocalTime.of(11, 0), "saleQty11"),
      Map.entry(LocalTime.of(12, 0), "saleQty12"),
      Map.entry(LocalTime.of(13, 0), "saleQty13"),
      Map.entry(LocalTime.of(14, 0), "saleQty14"),
      Map.entry(LocalTime.of(15, 0), "saleQty15"),
      Map.entry(LocalTime.of(16, 0), "saleQty16"),
      Map.entry(LocalTime.of(17, 0), "saleQty17"),
      Map.entry(LocalTime.of(18, 0), "saleQty18"),
      Map.entry(LocalTime.of(19, 0), "saleQty19"),
      Map.entry(LocalTime.of(20, 0), "saleQty20"),
      Map.entry(LocalTime.of(21, 0), "saleQty21")
  );

  private static final MathContext MC = MathContext.DECIMAL128;
  private static final BigDecimal TWO = BigDecimal.valueOf(2);
  private static final BigDecimal MIN_LOG_VALUE = BigDecimal.valueOf(1);
  private static final BigDecimal T_THRESHOLD = BigDecimal.valueOf(2.0);

  @Override
  public List<ErpForecastHisShopItemRespVO> getHistoricalSalesDetailList(
      LocalDate hisSalesEnd, Integer emptyRestoreFlag, List<ProductInfoDto> items) {

    LocalDate hisSalesBegin = hisSalesEnd.minusDays(10000);

    // 无需修复空盘
    if (emptyRestoreFlag == null || emptyRestoreFlag == 0) {
      return forecastSalesMapper.selectSalesDataListByReqVO(
          new ErpForecastHisShopItemReqVO()
              .setStartDate(hisSalesBegin)
              .setEndDate(hisSalesEnd)
              .setQueryByItemFlag(Boolean.TRUE)
              .setIgnorePercentFlag(Boolean.FALSE));
    }

    return forecastSalesMapper.selectRestoreSalesDataListByReqVO(
        new ErpForecastHisShopItemReqVO()
            .setStartDate(hisSalesBegin)
            .setEndDate(hisSalesEnd));
  }

  @Override
  // 修正空盘数据核心方法
  public void restoreEmptyPlate(LocalDate startDate, LocalDate endDate) {

    // 获取商品信息 -- 排除下架商品和酱料卤水
    List<ProductInfoDto> items = productInfoApi.getProductInfoList().getCheckedData().stream()
        .filter(x -> x.getOffShelf() != Boolean.TRUE && x.getProductType() != 3).toList();

    // 构建商品映射表
    Map<String, ProductInfoDto> itemMap = items.stream()
        .collect(Collectors.toMap(ProductInfoDto::getProductCode, item -> item));

    // 并行处理每个商品
    /*items.parallelStream().forEach(item -> {
      processItem(item, startDate, endDate, historyBeginDate, historyEndDate, itemMap);
    });*/

    // 限制并发数
    int maxConcurrency = 10;
    ExecutorService executor = Executors.newFixedThreadPool(maxConcurrency);

    try {
      List<CompletableFuture<Void>> futures = items.stream()
          .map(item -> CompletableFuture.runAsync(() ->
                  processItem(item, startDate, endDate, itemMap),
              executor
          ))
          .toList();

      // 等待所有任务完成
      CompletableFuture.allOf(futures.toArray(new CompletableFuture[0])).join();
    } finally {
      executor.shutdown();
    }
  }

  protected void processItem(ProductInfoDto item, LocalDate startDate, LocalDate endDate,
      Map<String, ProductInfoDto> itemMap) {

    // 使用前14后14的日期，作为非空盘查询的日期范围（截止日期最晚允许取当前日期的前一天的销售数据）
    LocalDate historyBeginDate = startDate.minusDays(14);
    LocalDate historyEndDate =
        endDate.plusDays(14).isAfter(LocalDate.now().minusDays(1)) ? endDate.plusDays(14)
            : LocalDate.now().minusDays(1);

    log.info("[历史空盘还原] 开始处理 {}", item.getProductName());
    // 根据开始日期和截止日期，构建日期集合
    List<LocalDate> hisDateList = LongStream.range(0, ChronoUnit.DAYS.between(historyBeginDate, historyEndDate) + 1)
        .mapToObj(historyBeginDate::plusDays).toList();
    // 根据日期集合获取历史销售数据
    List<ErpForecastHisShopItemRespVO> historicalSales = clickhouseDataSourceService.fetchHistoricalDateRangeSalesWithJdbc(
        item.getProductCode(), hisDateList);

    // 构建历史数据缓存
    Map<CacheKeyVO, List<TimeSalePatternVO>> historyCache = historicalSales.parallelStream()
        .filter(data -> !hasEmptyPlate(data) && data.getSaleAllDay().compareTo(BigDecimal.ZERO) > 0)
        .collect(Collectors.groupingByConcurrent(
            data -> new CacheKeyVO(data.getShopCode(), data.getItemCode(),
                getDayGroup(data.getSaleDate())), Collectors.mapping(
                data -> new TimeSalePatternVO(data.getSaleDate(), getTimeSales(data)),
                Collectors.toList())));

    // 修正目标日期范围内的空盘数据
    List<ErpForecastHisShopItemRespVO> restoredSalesAllList = historicalSales.stream()
        .filter(
            sale -> !sale.getSaleDate().isBefore(startDate) && !sale.getSaleDate().isAfter(endDate))
        .map(sale -> processSaleRecord(sale, itemMap, historyCache))
        .toList();

    // 批量删除旧数据并插入修正数据
    if (!restoredSalesAllList.isEmpty()) {
      log.info("[历史空盘还原] 开始清空 {}", item.getProductName());
      clickhouseDataSourceService.executeBatchDelete(startDate, endDate, item.getProductCode());

      log.info("[历史空盘还原] 开始插入 {}", item.getProductName());
      final int insertBatchSize = 50000;
      for (int i = 0; i < restoredSalesAllList.size(); i += insertBatchSize) {
        clickhouseDataSourceService.executeBatchInsert(restoredSalesAllList.subList(i,
            Math.min(i + insertBatchSize, restoredSalesAllList.size())));
      }
    }
    log.info("[历史空盘还原] 完成处理 {}", item.getProductName());
  }

  private ErpForecastHisShopItemRespVO processSaleRecord(ErpForecastHisShopItemRespVO sale,
      Map<String, ProductInfoDto> itemMap, Map<CacheKeyVO, List<TimeSalePatternVO>> historyCache) {
    // 无需修正时直接返回
    if (!requiresCorrection(sale, itemMap)) {
      return applySupplementToSale(sale, BigDecimal.ZERO, BigDecimal.ZERO);
    }

    ProductInfoDto itemInfo = itemMap.get(sale.getItemCode());
    List<TimeSaleVO> timeSales = getTimeSales(sale);

    // 计算上午和下午补充量
    BigDecimal morningSupplement = calculateSupplement(sale, timeSales, historyCache, itemInfo,
        MORNING_END);
    BigDecimal afternoonSupplement = calculateSupplement(sale, timeSales, historyCache, itemInfo,
        AFTERNOON_END);

    // 应用修正到销售数据（sale）
    return applySupplementToSale(sale, morningSupplement, afternoonSupplement);
  }

  private boolean requiresCorrection(ErpForecastHisShopItemRespVO sale,
      Map<String, ProductInfoDto> itemMap) {
    return hasEmptyPlate(sale) &&
        itemMap.containsKey(sale.getItemCode()) &&
        itemMap.get(sale.getItemCode()).getSaleTransform().compareTo(BigDecimal.ZERO) > 0;
  }

  private BigDecimal calculateSupplement(ErpForecastHisShopItemRespVO sale,
      List<TimeSaleVO> timeSales, Map<CacheKeyVO, List<TimeSalePatternVO>> historyCache,
      ProductInfoDto itemInfo, LocalTime periodEnd) {

    // 确定目标量和阈值
    BigDecimal target = calculateTarget(sale, itemInfo, periodEnd);
    BigDecimal threshold = itemInfo.getSaleLeastNum();
    boolean isMorning = periodEnd.equals(MORNING_END);

    // 检测空盘点
    TimeSaleVO emptyPoint = detectEmptyPoint(timeSales, target, threshold, periodEnd, isMorning);
    if (emptyPoint == null) {
      return BigDecimal.ZERO;
    }

    // 确定补充时间段
    LocalTime restoredTimeStart = emptyPoint.getTime();
    LocalTime restoredTimeEnd = isMorning ? MORNING_END : AFTERNOON_END;

    // 获取历史模式
    int dayGroup = getDayGroup(sale.getSaleDate());
    CacheKeyVO key = new CacheKeyVO(sale.getShopCode(), sale.getItemCode(), dayGroup);
    List<TimeSalePatternVO> patterns = historyCache.getOrDefault(key, Collections.emptyList());

    // 修正数据日期的前后14天范围
    LocalDate rangeMinDate = sale.getSaleDate().minusDays(14);
    LocalDate rangeMaxDate = sale.getSaleDate().plusDays(14);
    // 提前过滤出在日期范围内的历史数据
    List<TimeSalePatternVO> filteredPatterns = patterns.stream().filter(
        pattern -> !pattern.getBusinessDate().isBefore(rangeMinDate) && !pattern.getBusinessDate()
            .isAfter(rangeMaxDate)).toList();

    // 优先使用历史同期时点销售数据计算补充量
    if (!filteredPatterns.isEmpty()) {
      BigDecimal historicalRatio = calculateHistoricalRatio(filteredPatterns, restoredTimeStart,
          restoredTimeEnd);
      // 根据历史销售数据中，需要修复的空盘时段区间销量占全天总量的占比，推理出修复量
      if (historicalRatio.compareTo(BigDecimal.ZERO) >= 0) {
        // 计算当前修复量
        BigDecimal supplementQty = estimateSupplement(sale.getSaleAllDay(), historicalRatio);

        // 获取历史差额列表
        List<BigDecimal> historicalSegments = getHistoricalSegmentSales(filteredPatterns,
            restoredTimeStart,
            restoredTimeEnd);

        if (!historicalSegments.isEmpty()) {
          // 获取历史最大差额
          BigDecimal maxSegment = Collections.max(historicalSegments);

          // 比较并决定最终修复量
          if (supplementQty.compareTo(maxSegment) > 0) {
            // 使用中位数替代
            return calculateMedian(historicalSegments);
          }
        }
        return supplementQty;
      }
    }

    // 若历史同期销售数据不符合要求，则使用最近前后14天的数据，忽略同期类型取差额中位数进行还原
    List<TimeSalePatternVO> patternsAll = new ArrayList<>();
    for (int i = 1; i <= 3; i++) {
      patternsAll.addAll(
          historyCache.getOrDefault(new CacheKeyVO(sale.getShopCode(), sale.getItemCode(), i),
              Collections.emptyList()));
    }
    List<TimeSalePatternVO> filteredPatterns1 = patternsAll.stream()
        .filter(pattern -> {
          LocalDate businessDate = pattern.getBusinessDate();
          return !businessDate.isBefore(rangeMinDate) && !businessDate.isAfter(rangeMaxDate);
        })
        .toList();

    // 获取历史差额列表
    List<BigDecimal> historicalSegments = getHistoricalSegmentSales(filteredPatterns1,
        restoredTimeStart, restoredTimeEnd);

    if (!historicalSegments.isEmpty()) {

      // 使用中位数替代
      return calculateMedian(historicalSegments);
    }

    // 无历史模式时使用默认算法
    return calculateDefaultSupplement(timeSales, restoredTimeStart, restoredTimeEnd);
  }

  // 获取历史相同时段的销售额差额列表
  private List<BigDecimal> getHistoricalSegmentSales(List<TimeSalePatternVO> patterns,
      LocalTime start, LocalTime end) {
    List<BigDecimal> segmentSales = new ArrayList<>();
    for (TimeSalePatternVO pattern : patterns) {
      BigDecimal startQty = getQtyAtTime(pattern.getTimeSales(), start);
      BigDecimal endQty = getQtyAtTime(pattern.getTimeSales(), end);
      BigDecimal totalQty = pattern.getTimeSales().get(pattern.getTimeSales().size() - 1)
          .getCumulativeQty();

      if (totalQty.compareTo(BigDecimal.ZERO) > 0) {
        BigDecimal segmentSale = endQty.subtract(startQty);
        segmentSales.add(segmentSale);
      }
    }
    return segmentSales;
  }

  // 计算BigDecimal列表的中位数
  private BigDecimal calculateMedian(List<BigDecimal> values) {
    List<BigDecimal> sorted = new ArrayList<>(values);
    Collections.sort(sorted);

    int size = sorted.size();
    if (size % 2 == 0) {
      BigDecimal mid1 = sorted.get(size / 2 - 1);
      BigDecimal mid2 = sorted.get(size / 2);
      return mid1.add(mid2).divide(BigDecimal.valueOf(2), 4, RoundingMode.HALF_UP);
    } else {
      return sorted.get(size / 2);
    }
  }

  private BigDecimal calculateTarget(ErpForecastHisShopItemRespVO sale, ProductInfoDto itemInfo,
      LocalTime periodEnd) {
    // 提取销售转化率，得到理论可销售量
    BigDecimal transform = itemInfo.getSaleTransform();

    if (periodEnd.equals(MORNING_END)) {
      return sale.getDeliveryMorning().add(sale.getInventoryYesterday())
          .subtract(sale.getOrderAtMorning()).multiply(transform);
    }

    return sale.getDeliveryMorning().add(sale.getDeliveryNoon()).add(sale.getInventoryYesterday())
        .subtract(sale.getOrderAtMorning()).subtract(sale.getOrderAtAfternoon())
        .multiply(transform);
  }

  private TimeSaleVO detectEmptyPoint(List<TimeSaleVO> timeSales, BigDecimal target,
      BigDecimal threshold, LocalTime endTime, boolean isMorning) {
    // 检测空盘时间点，上午空盘按传入截止时点统计，下午空盘统计范围限制在上午销售截止时点之后
    // 使用理论可销售量 - 时点累计销量，与最小可销售量进行对比，小于最小可销售量则视为发生空盘
    return timeSales.stream()
        .filter(ts -> isMorning || ts.getTime().isAfter(MORNING_END))
        .filter(ts -> !ts.getTime().isAfter(endTime))
        .filter(ts -> target.subtract(ts.getCumulativeQty()).compareTo(threshold) < 0)
        .findFirst().orElse(null);
  }

  private BigDecimal calculateHistoricalRatio(List<TimeSalePatternVO> patterns, LocalTime start,
      LocalTime end) {
    List<BigDecimal> validRatios = new ArrayList<>();
    for (TimeSalePatternVO pattern : patterns) {
      BigDecimal startQty = getQtyAtTime(pattern.getTimeSales(), start);
      BigDecimal endQty = getQtyAtTime(pattern.getTimeSales(), end);
      BigDecimal totalQty = pattern.getTimeSales().get(pattern.getTimeSales().size() - 1)
          .getCumulativeQty();

      if (totalQty.compareTo(BigDecimal.ZERO) > 0) {
        BigDecimal segmentSale = endQty.subtract(startQty);
        BigDecimal ratio = segmentSale.divide(totalQty, 4, RoundingMode.HALF_UP);
        validRatios.add(ratio);
      }
    }

    if (validRatios.isEmpty()) {
      return BigDecimal.ZERO;
    }

    BigDecimal sum = validRatios.stream().reduce(BigDecimal.ZERO, BigDecimal::add);

    return sum.divide(BigDecimal.valueOf(validRatios.size()), 4, RoundingMode.HALF_UP);
  }

  private BigDecimal estimateSupplement(BigDecimal recordedSale, BigDecimal ratio) {
    if (ratio.compareTo(BigDecimal.ONE) == 0 || ratio.compareTo(BigDecimal.ZERO) == 0) {
      return recordedSale;
    }

    // 将待修复总量按缺失比例还原成修复总量后，再基于修复总量计算缺失部分
    return recordedSale.multiply(ratio)
        .divide(BigDecimal.ONE.subtract(ratio), 4, RoundingMode.HALF_UP);
  }

  // 按空盘前的增长率递推未来增长，此方法得到的结果普遍偏大
  private BigDecimal calculateDefaultSupplement(List<TimeSaleVO> timeSales, LocalTime start,
      LocalTime end) {
    // 获取参考时间段（空盘前3小时）
    LocalTime referenceStart = start.minusHours(REFERENCE_HOURS);
    List<TimeSaleVO> referenceData = timeSales.stream()
        .filter(ts -> !ts.getTime().isBefore(referenceStart) && ts.getTime().isBefore(start))
        .toList();

    if (referenceData.size() < 2) {
      return BigDecimal.ZERO;
    }

    // 计算参考销量
    BigDecimal referenceSales = referenceData.get(referenceData.size() - 1).getCumulativeQty()
        .subtract(referenceData.get(0).getCumulativeQty());

    // 计算参考时长（最小1小时）
    long referenceHours = Math.max(1, Duration.between(referenceData.get(0).getTime(),
        referenceData.get(referenceData.size() - 1).getTime()
    ).toHours());

    // 计算销售速率
    BigDecimal hourlyRate = referenceSales.divide(
        BigDecimal.valueOf(referenceHours), 4, RoundingMode.HALF_UP);

    // 计算补充时长
    long supplementHours = Duration.between(start, end).toHours();
    return hourlyRate.multiply(BigDecimal.valueOf(supplementHours));
  }

  private ErpForecastHisShopItemRespVO applySupplementToSale(ErpForecastHisShopItemRespVO sale,
      BigDecimal morningSupplement, BigDecimal afternoonSupplement) {
    // 计算修正后的全天销量 => 原始全天销量 + 上午修正补充量 + 下午修正补充量
    BigDecimal adjustedTotal = sale.getSaleAllDay().add(morningSupplement).add(afternoonSupplement);

    // 更新销量字段 => 全天销售总量 上午销售 下午销售
    sale.setSaleAllDay(adjustedTotal);
    sale.setSalesAtMorning(sale.getSaleQty15().add(morningSupplement));
    sale.setSalesAtAfternoon(
        sale.getSaleQty21().add(afternoonSupplement).subtract(sale.getSalesAtMorning()));
    return sale;
  }

  private List<TimeSaleVO> getTimeSales(ErpForecastHisShopItemRespVO sale) {
    return TIME_POINTS.entrySet().stream()
        .map(entry -> new TimeSaleVO(entry.getKey(), getTimeSaleQty(sale, entry.getValue())))
        .sorted(Comparator.comparing(TimeSaleVO::getTime)).collect(Collectors.toList());
  }

  // 根据时间映射对应时点销售的字段名，并取数
  private BigDecimal getTimeSaleQty(ErpForecastHisShopItemRespVO sale, String property) {
    try {
      Field field = FIELD_CACHE.computeIfAbsent(property, k -> {
        try {
          Field f = sale.getClass().getDeclaredField(k);
          f.setAccessible(true);
          return f;
        } catch (NoSuchFieldException e) {
          throw new RuntimeException("Field not found: " + k, e);
        }
      });
      return (BigDecimal) field.get(sale);
    } catch (IllegalAccessException e) {
      throw new RuntimeException("Access failed for property: " + property, e);
    }
  }

  private boolean hasEmptyPlate(ErpForecastHisShopItemRespVO data) {
    try {
      // 上午空盘检测
      BigDecimal morningEmpty = new BigDecimal(data.getEmptyMorning());
      if (BigDecimal.ZERO.compareTo(morningEmpty) < 0
          && morningEmpty.compareTo(BigDecimal.valueOf(15)) < 0) {
        return true;
      }
    } catch (Exception e) {
      // 转换异常视作无空盘
    }

    try {
      // 下午空盘检测
      BigDecimal lunchEmpty = new BigDecimal(data.getEmptyAfternoon());
      return BigDecimal.ZERO.compareTo(lunchEmpty) < 0
          && lunchEmpty.compareTo(BigDecimal.valueOf(19)) < 0;
    } catch (Exception e) {
      return false;
    }
  }

  // 按星期手动分组
  private int getDayGroup(LocalDate date) {
    DayOfWeek dayOfWeek = date.getDayOfWeek();
    if (dayOfWeek.getValue() <= DayOfWeek.THURSDAY.getValue()) {
      return 1;
    }
    if (dayOfWeek == DayOfWeek.FRIDAY) {
      return 2;
    }
    return 3;
  }

  private BigDecimal getQtyAtTime(List<TimeSaleVO> timeSales, LocalTime time) {
    return timeSales.stream()
        .filter(ts -> ts.getTime().equals(time)).findFirst()
        .map(TimeSaleVO::getCumulativeQty).orElse(BigDecimal.ZERO);
  }

  @Override
  public List<HistoryDailySalesVO> buildHistoricalSalesData(
      List<ErpForecastHisShopItemRespVO> historyItemSalesDataList) {
    // 创建日期分组
    Map<LocalDate, HistoryDailySalesVO> dailySalesMap = new HashMap<>();

    for (ErpForecastHisShopItemRespVO vo : historyItemSalesDataList) {
      LocalDate date = vo.getSaleDate();
      String productCode = vo.getItemCode();
      BigDecimal saleQuantity = vo.getSaleQty();

      // 如果还没有创建当天的 HistoryDailySalesVO，则初始化一个
      dailySalesMap.putIfAbsent(date,
          new HistoryDailySalesVO(date, BigDecimal.ZERO, new HashMap<>()));

      HistoryDailySalesVO dailySales = dailySalesMap.get(date);
      // 累加当天的总销售数量
      dailySales.setTotalQuantity(dailySales.getTotalQuantity().add(saleQuantity));
      // 添加单品销售数据
      dailySales.addProductSale(productCode, saleQuantity);
    }

    // 将 Map 转换为 List，同时填充缺失的数据
    return fillMissingDates(dailySalesMap.values().stream()
        .sorted(Comparator.comparing(HistoryDailySalesVO::getDate)).collect(Collectors.toList()));
  }

  private List<HistoryDailySalesVO> fillMissingDates(List<HistoryDailySalesVO> historicalSales) {
    if (historicalSales.isEmpty()) {
      return historicalSales;
    }

    // 按日期排序
    historicalSales.sort(Comparator.comparing(HistoryDailySalesVO::getDate));

    List<HistoryDailySalesVO> filledSales = new ArrayList<>();
    filledSales.add(historicalSales.get(0)); // 添加第一个数据

    for (int i = 0; i < historicalSales.size() - 1; i++) {
      HistoryDailySalesVO currentSale = historicalSales.get(i);
      HistoryDailySalesVO nextSale = historicalSales.get(i + 1);

      // 检查日期是否连续
      long daysBetween = ChronoUnit.DAYS.between(currentSale.getDate(), nextSale.getDate());
      if (daysBetween > 1) {
        // 日期不连续，插入缺失的日期
        LocalDate currentDate = currentSale.getDate();

        // 复制最近一条数据的商品结构（key保持不变，value设为0）
        Map<String, BigDecimal> templateProducts = new HashMap<>();
        if (currentSale.getProductSales() != null) {
          for (String productId : currentSale.getProductSales().keySet()) {
            templateProducts.put(productId, BigDecimal.ZERO);
          }
        }

        // 填充缺失日期
        for (int j = 1; j < daysBetween; j++) {
          LocalDate missingDate = currentDate.plusDays(j);
          HistoryDailySalesVO missingSale = new HistoryDailySalesVO(
              missingDate,
              BigDecimal.ZERO,
              new HashMap<>(templateProducts)
          );
          filledSales.add(missingSale);
        }
      }
      filledSales.add(nextSale);
    }
    return filledSales;
  }

  @Override
  public Map<String, BigDecimal> calculateWeatherCoefficients(
      List<HistoryDailySalesVO> salesData, List<ForecastHolidayDO> festivalPeriods) {

    // 重组数据结构：商品 -> (温度, 销售额)
    Map<String, List<TemperatureSalePair>> productDataMap = new HashMap<>();

    List<ForecastInfluenceDO> forecastInfluenceDOList = influenceMapper.selectList();
    List<String> excludeCodeList = new ArrayList<>(List.of("10201000", "10202000", "10203000"));


    // 遍历每一天的数据
    for (HistoryDailySalesVO dailyData : salesData) {
      LocalDate date = dailyData.getDate();
      BigDecimal temperature = forecastInfluenceDOList.stream()
          .filter(x -> x.getInfluenceDate().equals(date)).map(ForecastInfluenceDO::getTemp)
          .findFirst().orElse(BigDecimal.ZERO);

      // 处理每个单品的销售数据
      for (Map.Entry<String, BigDecimal> entry : dailyData.getProductSales().entrySet()) {
        String productId = entry.getKey();
        BigDecimal saleAmount = entry.getValue();

        // 过滤无效数据
        if (saleAmount == null || saleAmount.compareTo(BigDecimal.ZERO) <= 0) {
          continue;
        }

        // 节日范围内的销售数据不参与温度影响系数计算
        if(festivalPeriods.stream().anyMatch(fp -> fp.contains(date))){
          continue;
        }

        // 指定 牛肚、花肚、百叶 计算的时间范围都从2025-01-01开始
        if (excludeCodeList.contains(productId) && date.isBefore(LocalDate.of(2025, 1, 1))) {
          continue;
        }

        // 添加到对应商品的数据集
        productDataMap
            .computeIfAbsent(productId, k -> new ArrayList<>())
            .add(new TemperatureSalePair(temperature, saleAmount));
      }
    }

    // 计算每个商品的回归系数
    Map<String, BigDecimal> coefficients = new HashMap<>();
    for (Map.Entry<String, List<TemperatureSalePair>> entry : productDataMap.entrySet()) {
      String productId = entry.getKey();
      List<TemperatureSalePair> dataPairs = entry.getValue();

      // 至少需要2个数据点才能回归
      if (dataPairs.size() < 2) {
        coefficients.put(productId, BigDecimal.ZERO);
        continue;
      }

      BigDecimal beta = performRegression(dataPairs);
      coefficients.put(productId, beta);
    }

    return coefficients;
  }

  // 温度-销售数据对
  private record TemperatureSalePair(BigDecimal temperature, BigDecimal saleAmount) {

  }

  private BigDecimal performRegression(List<TemperatureSalePair> dataPairs) {
    // 准备数据
    List<BigDecimal> xList = new ArrayList<>();
    List<BigDecimal> yList = new ArrayList<>();

    for (TemperatureSalePair pair : dataPairs) {
      // 确保销售金额不小于1
      BigDecimal clippedValue = pair.saleAmount.max(MIN_LOG_VALUE);

      // 对销售金额取自然对数
      BigDecimal logValue = BigDecimal.valueOf(Math.log(clippedValue.doubleValue()));

      xList.add(pair.temperature);
      yList.add(logValue);
    }

    // 计算均值
    BigDecimal xMean = calculateMean(xList);
    BigDecimal yMean = calculateMean(yList);

    // 计算离差平方和及交叉积
    BigDecimal ssxx = BigDecimal.ZERO;
    BigDecimal ssxy = BigDecimal.ZERO;

    for (int i = 0; i < xList.size(); i++) {
      BigDecimal xDev = xList.get(i).subtract(xMean, MC);
      BigDecimal yDev = yList.get(i).subtract(yMean, MC);

      ssxx = ssxx.add(xDev.pow(2, MC), MC);
      ssxy = ssxy.add(xDev.multiply(yDev, MC), MC);
    }

    // 计算回归系数
    BigDecimal beta = BigDecimal.ZERO;
    if (ssxx.compareTo(BigDecimal.ZERO) != 0) {
      beta = ssxy.divide(ssxx, MC);
    }

    // 计算t统计量
    BigDecimal tValue = calculateTValue(xList, yList, xMean, yMean, beta, ssxx);

    // 根据t值判断显著性 (|t| < 2 视为不显著)
    return tValue.abs().compareTo(T_THRESHOLD) < 0 ?
        BigDecimal.ZERO :
        beta.setScale(8, RoundingMode.HALF_UP);
  }

  private BigDecimal calculateMean(List<BigDecimal> values) {
    if (values.isEmpty()) {
      return BigDecimal.ZERO;
    }

    BigDecimal sum = BigDecimal.ZERO;
    for (BigDecimal value : values) {
      sum = sum.add(value, MC);
    }
    return sum.divide(BigDecimal.valueOf(values.size()), MC);
  }

  private BigDecimal calculateTValue(List<BigDecimal> xList, List<BigDecimal> yList,
      BigDecimal xMean, BigDecimal yMean,
      BigDecimal beta, BigDecimal ssxx) {
    int n = xList.size();
    if (n <= 2) {
      return BigDecimal.ZERO;
    }

    // 计算残差平方和
    BigDecimal rss = BigDecimal.ZERO;
    for (int i = 0; i < n; i++) {
      BigDecimal predicted = yMean.add(beta.multiply(xList.get(i).subtract(xMean, MC), MC));
      BigDecimal residual = yList.get(i).subtract(predicted, MC);
      rss = rss.add(residual.pow(2, MC), MC);
    }

    // 计算标准误
    BigDecimal df = BigDecimal.valueOf(n - 2);
    BigDecimal variance = rss.divide(df, MC);
    BigDecimal se = sqrt(variance).divide(sqrt(ssxx), MC);

    return se.compareTo(BigDecimal.ZERO) == 0 ?
        BigDecimal.ZERO :
        beta.divide(se, MC);
  }

  // BigDecimal平方根计算
  private BigDecimal sqrt(BigDecimal value) {
    if (value.compareTo(BigDecimal.ZERO) < 0) {
      return BigDecimal.ZERO;
    }
    // 使用double值近似计算，然后使用牛顿迭代法提高精度
    BigDecimal x = new BigDecimal(Math.sqrt(value.doubleValue()), MC);
    return x.add(value.subtract(x.multiply(x, MC))
        .divide(x.multiply(TWO), MC), MC);
  }

  @Override
  public List<ErpForecastHisShopItemRespVO> getChSaleForPercent(List<LocalDate> dateList, LocalDate businessDate) {

    // 从数据库查询
    List<ErpForecastHisShopItemRespVO> sales = clickhouseDataSourceService.fetchHistoricalDateRangeSalesWithJdbc(null, dateList);

    // 获取商品列表
    List<ProductInfoDto> itemList = productInfoApi.getProductInfoList().getCheckedData().stream()
        .filter(x -> !x.getOffShelf() && !x.getSaleProportion())
        .sorted(Comparator.comparing(ProductInfoDto::getProductCode)).toList();

    // 获取门店列表
    List<StoreInfoRespDto> shopList = storeInfoApi.getStoreInfoList().getCheckedData().stream()
        .filter(x -> !x.getCalculateProportion() && !x.getCloseStore() && !x.getOpenTime().isAfter(businessDate))
        .sorted(Comparator.comparing(StoreInfoRespDto::getStoreCode)).toList();

    // 过滤无效数据
    sales.removeIf(sale ->
        itemList.stream().noneMatch(item -> item.getProductCode().equals(sale.getItemCode())) ||
            shopList.stream().noneMatch(shop -> shop.getStoreCode().equals(sale.getShopCode()))
    );

    StringBuilder description = new StringBuilder();

    // 处理模板数据
    for (LocalDate date : dateList) {
      // 模板门店替换
      List<StoreInfoRespDto> tempShops = shopList.stream().filter(
          shop -> StrUtil.isNotBlank(shop.getStoreTempCode()) && shop.getBeginTime() != null
              && shop.getBeginTime().isAfter(date)).toList();

      sales.removeIf(sale -> sale.getSaleDate().equals(date) && tempShops.stream()
          .anyMatch(shop -> shop.getStoreCode().equals(sale.getShopCode()))
      );

      for (StoreInfoRespDto shop : tempShops) {
        List<ErpForecastHisShopItemRespVO> templateSales = sales.stream()
            .filter(s -> s.getShopCode().equals(shop.getStoreTempCode()) && date.equals(s.getSaleDate()))
            .map(s -> s.templateShopClone(shop.getStoreCode(), shop.getStoreName())).toList();

        sales.addAll(templateSales);
        description.append(date).append(shop.getStoreName()).append("使用模板门店,");
      }

      // 模板商品替换
      List<ProductInfoDto> tempItems = itemList.stream().filter(
          item -> StrUtil.isNotBlank(item.getProductTempCode()) && item.getProductShelfDate() != null && item.getProductShelfDate()
              .isAfter(date)).toList();

      sales.removeIf(sale ->
          date.equals(sale.getSaleDate()) &&
              tempItems.stream().anyMatch(item -> item.getProductCode().equals(sale.getItemCode()))
      );

      for (ProductInfoDto item : tempItems) {
        List<ErpForecastHisShopItemRespVO> templateSales = sales.stream()
            .filter(s -> s.getItemCode().equals(item.getProductTempCode()) && s.getSaleDate().equals(date))
            .map(s -> s.templateItemClone(item.getProductCode(), item.getProductName())).toList();

        sales.addAll(templateSales);
        description.append(date).append(item.getProductName()).append("使用模板商品,");
      }

      // 指定日期的门店替换
      List<ForecastTemplateStoreDO> replaceShops = forecastTemplateStoreMapper.selectList(
          ForecastTemplateStoreDO::getDate, date);

      for (ForecastTemplateStoreDO rep : replaceShops) {
        List<ErpForecastHisShopItemRespVO> replacementSales = sales.stream()
            .filter(s -> s.getShopCode().equals(rep.getTemplateStoreCode()) && s.getSaleDate().equals(date))
            .map(s -> s.templateShopClone(rep.getStoreCode(), rep.getStoreName()))
            .toList();

        sales.removeIf(s -> s.getShopCode().equals(rep.getStoreCode()) && s.getSaleDate().equals(date));
        sales.addAll(replacementSales);
      }
    }

    // 确保所有门店和商品都有销售数据，通过记录条数校验
    if (sales.size() == dateList.size() * itemList.size() * shopList.size()) {
      log.info(description.toString());
      return sales;
    }

    // 填充缺失的销售数据
    for (LocalDate date : dateList) {
      for (ProductInfoDto item : itemList) {
        for (StoreInfoRespDto shop : shopList) {
          boolean exists = sales.stream().anyMatch(
              s -> s.getSaleDate().equals(date) && s.getItemCode().equals(item.getProductCode())
                  && s.getShopCode().equals(shop.getStoreCode()));

          if (!exists) {
            description.append(date).append(shop.getStoreCode()).append(item.getProductName())
                .append("缺失销售数据,");

            ErpForecastHisShopItemRespVO newSale = new ErpForecastHisShopItemRespVO();
            newSale.setShopCode(shop.getStoreCode());
            newSale.setShopName(shop.getStoreName());
            newSale.setItemCode(item.getProductCode());
            newSale.setItemName(item.getProductName());
            newSale.setItemPrice(item.getSaleAmount());
            newSale.setSaleDate(date);
            sales.add(newSale);
          }
        }
      }
    }

    log.info(description.toString());
    return sales;
  }
}
