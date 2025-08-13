package cn.iocoder.yudao.module.erp.service.forecastDailySalePlanProductShopMorningDetail;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;
import static cn.iocoder.yudao.module.erp.enums.ErrorCodeConstants.FORECAST_DAILY_SALE_PLAN_PRODUCT_SHOP_MORNING_DETAIL_NOT_EXISTS;
import static cn.iocoder.yudao.module.erp.enums.ErrorCodeConstants.FORECAST_MORNING_DISTRIBUTE_PRODUCT_STORE_REPEAT;
import static cn.iocoder.yudao.module.erp.enums.LogRecordConstants.ERP_FORECAST_EDIT_DAILY_MORNING_DISTRIBUTE_SUCCESS;
import static cn.iocoder.yudao.module.erp.enums.LogRecordConstants.ERP_FORECAST_EDIT_DAILY_SALE_TYPE;
import static cn.iocoder.yudao.module.erp.enums.LogRecordConstants.ERP_FORECAST_TYPE;

import cn.hutool.core.collection.CollUtil;
import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.mybatis.core.query.MPJLambdaWrapperX;
import cn.iocoder.yudao.module.erp.api.forecastSales.dto.ForecastMorningDistributeDto;
import cn.iocoder.yudao.module.erp.controller.admin.forecastDailySalePlanProductShopMorningDetail.vo.ForecastDailySalePlanProductShopMorningDetailPageReqVO;
import cn.iocoder.yudao.module.erp.controller.admin.forecastDailySalePlanProductShopMorningDetail.vo.ForecastDailySalePlanProductShopMorningDetailRespVO;
import cn.iocoder.yudao.module.erp.controller.admin.forecastDailySalePlanProductShopMorningDetail.vo.ForecastDailySalePlanProductShopMorningDetailSaveReqVO;
import cn.iocoder.yudao.module.erp.controller.admin.forecastSales.vo.staticSales.ErpForecastHisShopItemRespVO;
import cn.iocoder.yudao.module.erp.dal.dataobject.forecastDailySalePlan1.ForecastDailySalePlanDO;
import cn.iocoder.yudao.module.erp.dal.dataobject.forecastDailySalePlanProductShopDetail.ForecastDailySalePlanProductShopDetailDO;
import cn.iocoder.yudao.module.erp.dal.dataobject.forecastDailySalePlanProductShopMorningDetail.ForecastDailySalePlanProductShopMorningDetailDO;
import cn.iocoder.yudao.module.erp.dal.dataobject.forecastMorningDistributeRatio.ForecastMorningDistributeRatioDO;
import cn.iocoder.yudao.module.erp.dal.mysql.forecastDailySalePlan.ForecastDailySalePlanMapper;
import cn.iocoder.yudao.module.erp.dal.mysql.forecastDailySalePlanProductShopMorningDetail.ForecastDailySalePlanProductShopMorningDetailMapper;
import cn.iocoder.yudao.module.erp.dal.mysql.forecastMorningDistributeRatio.ForecastMorningDistributeRatioMapper;
import cn.iocoder.yudao.module.erp.framework.util.ForecastUtil;
import cn.iocoder.yudao.module.erp.service.historySalesData.HistorySalesDataService;
import cn.iocoder.yudao.module.pss.api.productinfo.ProductInfoApi;
import cn.iocoder.yudao.module.pss.api.productinfo.dto.ProductInfoDto;
import cn.iocoder.yudao.module.pss.api.storeinfo.StoreInfoApi;
import cn.iocoder.yudao.module.pss.api.storeinfo.dto.StoreInfoRespDto;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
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
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

/**
 * ERP 预测模型-每日各商品各门店早配计划记录 Service 实现类
 *
 * @author zong peng
 */
@Service
@Validated
public class ForecastDailySalePlanProductShopMorningDetailServiceImpl implements
    ForecastDailySalePlanProductShopMorningDetailService {

  @Resource
  private ForecastDailySalePlanProductShopMorningDetailMapper forecastDailySalePlanProductShopMorningDetailMapper;
  @Resource
  private ForecastDailySalePlanMapper forecastDailySalePlanMapper;
  @Resource
  private HistorySalesDataService historySalesDataService;
  @Resource
  private ForecastMorningDistributeRatioMapper forecastMorningDistributeRatioMapper;
  @Resource
  private StoreInfoApi storeInfoApi;
  @Resource
  private ProductInfoApi productInfoApi;


  @Override
  public Long createForecastDailySalePlanProductShopMorningDetail(
      ForecastDailySalePlanProductShopMorningDetailSaveReqVO createReqVO) {
    // 插入
    ForecastDailySalePlanProductShopMorningDetailDO forecastDailySalePlanProductShopMorningDetail = BeanUtils.toBean(
        createReqVO, ForecastDailySalePlanProductShopMorningDetailDO.class);
    forecastDailySalePlanProductShopMorningDetailMapper.insert(
        forecastDailySalePlanProductShopMorningDetail);
    // 返回
    return forecastDailySalePlanProductShopMorningDetail.getId();
  }

  @Override
  @Transactional(rollbackFor = Exception.class)
  @LogRecord(type = ERP_FORECAST_TYPE, subType = ERP_FORECAST_EDIT_DAILY_SALE_TYPE, bizNo = "{{#planId}}",
      success = ERP_FORECAST_EDIT_DAILY_MORNING_DISTRIBUTE_SUCCESS)
  public List<ForecastDailySalePlanProductShopMorningDetailRespVO> updateForecastDailySalePlanProductShopMorningDetail(
      Long planId, LocalDate[] hisSalesDateList,
      List<ForecastDailySalePlanProductShopDetailDO> forecastProductShopDetailList,
      List<ForecastDailySalePlanProductShopMorningDetailSaveReqVO> updateReqList) {

    // 1. 获取主计划数据
    ForecastDailySalePlanDO forecastDailySalePlanDO = forecastDailySalePlanMapper.selectById(
        planId);
    if (forecastDailySalePlanDO == null) {
      return Collections.emptyList();
    }

    // 2. 检查是否存在早配数据
    boolean hasMorningData = forecastDailySalePlanProductShopMorningDetailMapper.selectCount(
        ForecastDailySalePlanProductShopMorningDetailDO::getPlanId, planId) > 0;

    // 3. 无早配数据时初始化
    if (!hasMorningData) {
      calculateMorningDistributeDetail(forecastDailySalePlanDO,forecastProductShopDetailList, Collections.emptyList());
      return Collections.emptyList();
    }

    // 4. 日期校验
    if (hisSalesDateList == null || hisSalesDateList.length != 3) {
      return Collections.emptyList();
    }

    // 5. 检查日期是否变化或是否为第二步编辑
    Set<LocalDate> newDateSet = new HashSet<>(Arrays.asList(hisSalesDateList));
    Set<LocalDate> oldDateSet = new HashSet<>(Arrays.asList(
        forecastDailySalePlanDO.getShopItemMorningDisDate1(),
        forecastDailySalePlanDO.getShopItemMorningDisDate2(),
        forecastDailySalePlanDO.getShopItemMorningDisDate3()
    ));

    if (!oldDateSet.equals(newDateSet) || !forecastProductShopDetailList.isEmpty()) {
      // 更新历史日期
      List<LocalDate> sortedDates = new ArrayList<>(newDateSet);
      Collections.sort(sortedDates);
      forecastDailySalePlanDO.setShopItemMorningDisDate1(sortedDates.get(0));
      forecastDailySalePlanDO.setShopItemMorningDisDate2(sortedDates.get(1));
      forecastDailySalePlanDO.setShopItemMorningDisDate3(sortedDates.get(2));

      calculateMorningDistributeDetail(forecastDailySalePlanDO, forecastProductShopDetailList,updateReqList);
      return Collections.emptyList();
    }

    // 6. 无更新数据直接返回
    if (CollUtil.isEmpty(updateReqList)) {
      return Collections.emptyList();
    }

    // 7. 检查商品+门店组合重复
    Set<String> combinationSet = new HashSet<>();
    for (ForecastDailySalePlanProductShopMorningDetailSaveReqVO req : updateReqList) {
      String key = req.getProductCode() + "-" + req.getShopCode();
      if (!combinationSet.add(key)) {
        throw exception(FORECAST_MORNING_DISTRIBUTE_PRODUCT_STORE_REPEAT);
      }
    }

    // 8. 获取现有明细
    List<ForecastDailySalePlanProductShopMorningDetailDO> existingDetails = forecastDailySalePlanProductShopMorningDetailMapper.selectList(
        new LambdaQueryWrapper<ForecastDailySalePlanProductShopMorningDetailDO>()
            .eq(ForecastDailySalePlanProductShopMorningDetailDO::getPlanId, planId));

    Set<Long> existingIds = existingDetails.stream()
        .map(ForecastDailySalePlanProductShopMorningDetailDO::getId)
        .collect(Collectors.toSet());

    // 9. 准备更新数据
    List<ForecastDailySalePlanProductShopMorningDetailDO> updateList = new ArrayList<>();
    for (ForecastDailySalePlanProductShopMorningDetailSaveReqVO req : updateReqList) {
      // 只处理已存在且有效的记录
      if (req.getId() != null && req.getId() != 0 && existingIds.contains(req.getId())) {
        ForecastDailySalePlanProductShopMorningDetailDO detail = BeanUtils.toBean(req,
            ForecastDailySalePlanProductShopMorningDetailDO.class);
        detail.setPlanId(planId);
        updateList.add(detail);
      }
    }

    // 10. 批量更新
    if (!updateList.isEmpty()) {
      forecastDailySalePlanProductShopMorningDetailMapper.updateBatch(updateList);
    }

    // 11. 设置日志上下文
    LogRecordContext.putVariable("planDate", forecastDailySalePlanDO.getDate());

    // 12. 返回响应数据
    return updateList.stream()
        .sorted(
            Comparator.comparing(ForecastDailySalePlanProductShopMorningDetailDO::getProductCode))
        .map(detail -> BeanUtils.toBean(detail,
            ForecastDailySalePlanProductShopMorningDetailRespVO.class))
        .collect(Collectors.toList());
  }

  private void calculateMorningDistributeDetail(ForecastDailySalePlanDO forecastDailySalePlanDO,
      List<ForecastDailySalePlanProductShopDetailDO> forecastShopProductDailySaleList,
      List<ForecastDailySalePlanProductShopMorningDetailSaveReqVO> updateReqList) {

      if (forecastDailySalePlanDO == null) {
          return;
      }

    // 初始化历史参考日期
    if (forecastDailySalePlanDO.getShopItemMorningDisDate1() == null ||
        forecastDailySalePlanDO.getShopItemMorningDisDate2() == null ||
        forecastDailySalePlanDO.getShopItemMorningDisDate3() == null) {

      LocalDate forecastDate = forecastDailySalePlanDO.getDate();
      forecastDailySalePlanDO.setShopItemMorningDisDate1(forecastDate.minusDays(7));
      forecastDailySalePlanDO.setShopItemMorningDisDate2(forecastDate.minusDays(14));
      forecastDailySalePlanDO.setShopItemMorningDisDate3(ForecastUtil.adjustDate(forecastDate));
    }

    Long planId = forecastDailySalePlanDO.getId();
    // 获取现有早配明细
    List<ForecastDailySalePlanProductShopMorningDetailDO> morningDetailDOList =
        forecastDailySalePlanProductShopMorningDetailMapper.selectList(
            ForecastDailySalePlanProductShopMorningDetailDO::getPlanId, planId);

    // 将最新提交的更新明细数据（若存在）转为map存储
    Map<String, ForecastDailySalePlanProductShopMorningDetailSaveReqVO> reqMap = new HashMap<>();
    if (CollUtil.isNotEmpty(updateReqList)) {
      for (ForecastDailySalePlanProductShopMorningDetailSaveReqVO req : updateReqList) {
        reqMap.put(req.getShopCode() + "_" + req.getProductCode(), req);
      }

      // 应用手动调整量
      for (ForecastDailySalePlanProductShopMorningDetailDO detail : morningDetailDOList) {
        String key = detail.getShopCode() + "_" + detail.getProductCode();
        ForecastDailySalePlanProductShopMorningDetailSaveReqVO req = reqMap.get(key);
        if (req != null) {
          detail.setFixRatio(req.getFixRatio());
          detail.setFixValue(req.getFixValue());
        }
      }
    }

    // 准备历史数据
    List<LocalDate> historyDates = Arrays.asList(
        forecastDailySalePlanDO.getShopItemMorningDisDate1(),
        forecastDailySalePlanDO.getShopItemMorningDisDate2(),
        forecastDailySalePlanDO.getShopItemMorningDisDate3());

    LocalDate yesterday = forecastDailySalePlanDO.getDate().minusDays(1);

    // 合并历史日期和昨日日期（去重）
    List<LocalDate> allDates = Stream.concat(historyDates.stream(), Stream.of(yesterday))
        .distinct().collect(Collectors.toList());

    // 一次性查询所有日期数据
    List<ErpForecastHisShopItemRespVO> allSales =
        historySalesDataService.getChSaleForPercent(allDates, forecastDailySalePlanDO.getDate());

    // 使用流处理创建历史销售数据映射
    Map<String, List<ErpForecastHisShopItemRespVO>> salesHistoryMap = allSales.stream()
        .filter(data -> historyDates.contains(data.getSaleDate()))
        .collect(Collectors.groupingBy(data -> data.getShopCode() + "_" + data.getItemCode(),
            Collectors.toList()
        ));

    // 使用流处理创建昨日销售数据映射
    Map<String, ErpForecastHisShopItemRespVO> yesterdaySaleMap = allSales.stream()
        .filter(data -> yesterday.equals(data.getSaleDate()))
        .collect(Collectors.toMap(data -> data.getShopCode() + "_" + data.getItemCode(),
            Function.identity(), (existing, replacement) -> replacement
        ));

    // 获取配置数据
    List<ForecastMorningDistributeRatioDO> rateList = forecastMorningDistributeRatioMapper.selectList();
    List<StoreInfoRespDto> shopInfos = storeInfoApi.getStoreInfoList().getCheckedData();
    List<ProductInfoDto> productInfos = productInfoApi.getProductInfoList().getCheckedData();

    // 创建快速查找映射
    Map<String, ProductInfoDto> productMap = new HashMap<>();
    for (ProductInfoDto product : productInfos) {
      productMap.put(product.getProductCode(), product);
    }

    Map<String, StoreInfoRespDto> shopMap = new HashMap<>();
    for (StoreInfoRespDto shop : shopInfos) {
      shopMap.put(shop.getStoreCode(), shop);
    }

    // 处理每个门店商品明细 - 每一条门店商品全天预估量都需要转为对应早配的量
    List<ForecastDailySalePlanProductShopMorningDetailDO> results = new ArrayList<>();
    for (ForecastDailySalePlanProductShopDetailDO dis : forecastShopProductDailySaleList) {
      ForecastDailySalePlanProductShopMorningDetailDO detail = processShopProduct(
          dis, morningDetailDOList, salesHistoryMap, yesterdaySaleMap,
          productMap, shopMap, rateList, forecastDailySalePlanDO);
      results.add(detail);
    }

    // 更新主表（预测日期）
    forecastDailySalePlanMapper.updateById(forecastDailySalePlanDO);

    // 批量保存早配明细
    batchSaveMorningDetails(results);
  }

    /**
     * 处理单个门店商品的早配分配
     */
  private ForecastDailySalePlanProductShopMorningDetailDO processShopProduct(
      ForecastDailySalePlanProductShopDetailDO dis,
      List<ForecastDailySalePlanProductShopMorningDetailDO> existingDetails,
      Map<String, List<ErpForecastHisShopItemRespVO>> salesHistoryMap,
      Map<String, ErpForecastHisShopItemRespVO> yesterdaySaleMap,
      Map<String, ProductInfoDto> productMap,
      Map<String, StoreInfoRespDto> shopMap,
      List<ForecastMorningDistributeRatioDO> rateList,
      ForecastDailySalePlanDO plan) {

    // 1. 查找或创建明细对象
    ForecastDailySalePlanProductShopMorningDetailDO row = getOrCreateMorningDetail(
        dis, existingDetails, plan.getId());

    // 2. 设置全天计划总量
    row.setDailyTotalPlan(dis.getProductShopConfirmPlan());

    // 3. 处理调整系数为0的情况
    if (row.getFixRatio() != null && row.getFixRatio().compareTo(BigDecimal.ZERO) == 0) {
      row.setFixRatio(BigDecimal.ONE);
    }

    // 4. 获取商品配置
    ProductInfoDto productInfo = productMap.get(dis.getProductCode());
    BigDecimal roundRate = (productInfo != null && productInfo.getEarlyQuantity() != null)
        ? productInfo.getEarlyQuantity() : new BigDecimal("0.5");

    // 5. 计算15点平均占比
    String historyKey = dis.getShopCode() + "_" + dis.getProductCode();
    BigDecimal avgPercentAt15 = calculateAvgPercentAt15(
        salesHistoryMap.get(historyKey));

    // 6. 确定早配比例
    StoreInfoRespDto storeInfo = shopMap.get(dis.getShopCode());
    BigDecimal morningRate = determineMorningRate(storeInfo, avgPercentAt15, rateList);
    row.setMorningPlanRatio(morningRate);

    // 7. 计算早配数量
    BigDecimal actualQty = getActualQty(dis, morningRate, productInfo);

    // 8. 计算库存数量
    BigDecimal inventoryQty = BigDecimal.ZERO;
    ErpForecastHisShopItemRespVO yesterdayData = yesterdaySaleMap.get(historyKey);
    if (yesterdayData != null && yesterdayData.getInventoryToday() != null) {
      inventoryQty = yesterdayData.getInventoryToday();
    }
    row.setYesterdayInventory(inventoryQty);

    // 9. 计算减库存后的早配金额
    BigDecimal actQty = actualQty.subtract(inventoryQty);
    if (actQty.compareTo(BigDecimal.ZERO) < 0) {
      actQty = BigDecimal.ZERO;
    }
    row.setMorningPlan(actQty);

    // 10. 应用手工调整
    BigDecimal adjustedQty = actQty.multiply(row.getFixRatio()).add(row.getFixValue());
    if (adjustedQty.compareTo(BigDecimal.ZERO) < 0) {
      adjustedQty = BigDecimal.ZERO;
    }

    // 11. 计算单品最小配送规格，并转为最终配送量
    BigDecimal finalConfirmPlan = getFinalConfirmPlan(productInfo, adjustedQty, roundRate);
    row.setMorningConfirmPlan(finalConfirmPlan);

    return row;
  }

  private static BigDecimal getFinalConfirmPlan(ProductInfoDto productInfo, BigDecimal adjustedQty,
      BigDecimal roundRate) {
    BigDecimal itemMinQty = BigDecimal.ZERO;
    if (productInfo != null && productInfo.getDeliveryLeastAmount() != null &&
        productInfo.getSaleAmount() != null &&
        productInfo.getSaleAmount().compareTo(BigDecimal.ZERO) != 0) {
      itemMinQty = productInfo.getDeliveryLeastAmount()
          .divide(productInfo.getSaleAmount(), 2, RoundingMode.HALF_UP);
    }

    // 计算取整后的配送份数
    int pcsCount = 0;
    if (itemMinQty.compareTo(BigDecimal.ZERO) > 0) {
      BigDecimal count = adjustedQty.divide(itemMinQty, 4, RoundingMode.HALF_UP);
      BigDecimal integerPart = count.setScale(0, RoundingMode.DOWN);
      BigDecimal fractionalPart = count.subtract(integerPart);

      pcsCount = fractionalPart.compareTo(roundRate) >= 0
          ? integerPart.intValue() + 1
          : integerPart.intValue();
    }

    // 计算最终配送量
    return itemMinQty.multiply(BigDecimal.valueOf(pcsCount));
  }

  private static BigDecimal getActualQty(ForecastDailySalePlanProductShopDetailDO dis,
      BigDecimal morningRate, ProductInfoDto productInfo) {

    BigDecimal forecastQty = dis.getProductShopConfirmPlan().multiply(morningRate);

    BigDecimal shopMinQty = BigDecimal.ZERO;
    if (productInfo != null && productInfo.getStoreLeastAmount() != null &&
        productInfo.getSaleAmount() != null &&
        productInfo.getSaleAmount().compareTo(BigDecimal.ZERO) != 0) {
      shopMinQty = productInfo.getStoreLeastAmount()
          .divide(productInfo.getSaleAmount(), 2, RoundingMode.HALF_UP);
    }

    return forecastQty.compareTo(shopMinQty) >= 0 ? forecastQty : shopMinQty;
  }

  private ForecastDailySalePlanProductShopMorningDetailDO getOrCreateMorningDetail(
      ForecastDailySalePlanProductShopDetailDO dis,
      List<ForecastDailySalePlanProductShopMorningDetailDO> existingDetails,
      Long planId) {

    return existingDetails.stream()
        .filter(d -> d.getShopCode().equals(dis.getShopCode()) &&
            d.getProductCode().equals(dis.getProductCode()))
        .findFirst().orElseGet(() -> {
          ForecastDailySalePlanProductShopMorningDetailDO newDetail = new ForecastDailySalePlanProductShopMorningDetailDO()
              .setPlanId(planId)
              .setShopCode(dis.getShopCode())
              .setShopName(dis.getShopName())
              .setProductCode(dis.getProductCode())
              .setProductName(dis.getProductName())
              .setFixRatio(BigDecimal.ONE)
              .setFixValue(BigDecimal.ZERO);
          existingDetails.add(newDetail);
          return newDetail;
        });
  }

  /**
   * 根据15点销售数据，计算销量不为0的记录的平均占比
   */
  private BigDecimal calculateAvgPercentAt15(List<ErpForecastHisShopItemRespVO> salesData) {
    if (CollUtil.isEmpty(salesData)) {
      return BigDecimal.ZERO;
    }

    BigDecimal totalPercent = BigDecimal.ZERO;
    int validCount = 0;

    for (ErpForecastHisShopItemRespVO sale : salesData) {
      if (sale.getSaleAllDay() != null && sale.getSaleAllDay().compareTo(BigDecimal.ZERO) > 0 &&
          sale.getSaleQty15() != null) {

        BigDecimal percent = sale.getSaleQty15().divide(
            sale.getSaleAllDay(), 4, RoundingMode.HALF_UP);
        totalPercent = totalPercent.add(percent);
        validCount++;
      }
    }

    return validCount > 0
        ? totalPercent.divide(BigDecimal.valueOf(validCount), 4, RoundingMode.HALF_UP)
        : BigDecimal.ZERO;
  }

  /**
   * 根据销售占比映射早配系数的配置表，按有序顺序寻找匹配的早配系数；若门店配置了早配系数则门店系数优先级更高。
   */
  private BigDecimal determineMorningRate(StoreInfoRespDto store, BigDecimal avgPercentAt15,
      List<ForecastMorningDistributeRatioDO> rateList) {
    // 如果门店有固定比例
    if (store != null && store.getMorningRateFlag() && store.getMorningRate() != null) {
      return store.getMorningRate();
    }

    // 使用规则表计算
    BigDecimal morningRate = BigDecimal.ZERO;
    for (ForecastMorningDistributeRatioDO ratio : rateList) {
        if (ratio.getSalesPercent() == null) {
            continue;
        }

      if (avgPercentAt15.compareTo(ratio.getSalesPercent()) >= 0) {
        morningRate = ratio.getMorningDistributeRatio();
      } else {
        // 规则表按占比升序排列，找到第一个不满足的即可停止
        break;
      }
    }
    return morningRate;
  }

  private void batchSaveMorningDetails(
      List<ForecastDailySalePlanProductShopMorningDetailDO> details) {
    List<ForecastDailySalePlanProductShopMorningDetailDO> insertList = details.stream()
        .filter(d -> d.getId() == null || d.getId() == 0)
        .toList();

    List<ForecastDailySalePlanProductShopMorningDetailDO> updateList = details.stream()
        .filter(d -> d.getId() != null && d.getId() != 0)
        .toList();

    if (CollUtil.isNotEmpty(insertList)) {
      forecastDailySalePlanProductShopMorningDetailMapper.insertBatch(insertList, 5000);
    }
    if (CollUtil.isNotEmpty(updateList)) {
      forecastDailySalePlanProductShopMorningDetailMapper.updateBatch(updateList, 5000);
    }
  }

  @Override
  public void deleteForecastDailySalePlanProductShopMorningDetail(Long id) {
    // 校验存在
    validateForecastDailySalePlanProductShopMorningDetailExists(id);
    // 删除
    forecastDailySalePlanProductShopMorningDetailMapper.deleteById(id);
  }

  private void validateForecastDailySalePlanProductShopMorningDetailExists(Long id) {
    if (forecastDailySalePlanProductShopMorningDetailMapper.selectById(id) == null) {
      throw exception(FORECAST_DAILY_SALE_PLAN_PRODUCT_SHOP_MORNING_DETAIL_NOT_EXISTS);
    }
  }

  @Override
  public ForecastDailySalePlanProductShopMorningDetailDO getForecastDailySalePlanProductShopMorningDetail(
      Long id) {
    return forecastDailySalePlanProductShopMorningDetailMapper.selectById(id);
  }

  @Override
  public PageResult<ForecastDailySalePlanProductShopMorningDetailDO> getForecastDailySalePlanProductShopMorningDetailPage(
      ForecastDailySalePlanProductShopMorningDetailPageReqVO pageReqVO) {
    return forecastDailySalePlanProductShopMorningDetailMapper.selectPage(pageReqVO);
  }

  @Override
  public Long queryForecastMorningDistributeDetailCountByPlanId(Long planId) {
    return forecastDailySalePlanProductShopMorningDetailMapper.selectCount(
        ForecastDailySalePlanProductShopMorningDetailDO::getPlanId, planId);
  }

  @Override
  public List<ForecastMorningDistributeDto> getMorningDistributeList(LocalDate date) {
    MPJLambdaWrapperX<ForecastDailySalePlanProductShopMorningDetailDO> wrapper = new MPJLambdaWrapperX<ForecastDailySalePlanProductShopMorningDetailDO>()
        .innerJoin(ForecastDailySalePlanDO.class, ForecastDailySalePlanDO::getId,
            ForecastDailySalePlanProductShopMorningDetailDO::getPlanId)
        .selectAll(ForecastDailySalePlanProductShopMorningDetailDO.class)
        .eq(ForecastDailySalePlanDO::getDate, date);

    return forecastDailySalePlanProductShopMorningDetailMapper.selectJoinList(
        ForecastMorningDistributeDto.class, wrapper);
  }

}