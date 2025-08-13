package cn.iocoder.yudao.module.erp.service.forecastDailyProductTotal;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY;
import static cn.iocoder.yudao.module.erp.enums.ErrorCodeConstants.FORECAST_DAILY_GENERATE_INPUT_ERROR;
import static cn.iocoder.yudao.module.erp.enums.ErrorCodeConstants.FORECAST_DAILY_PRODUCT_TOTAL_NOT_EXISTS;
import static cn.iocoder.yudao.module.erp.enums.ErrorCodeConstants.FORECAST_DAILY_TOTAL_HISTORY_WEEKLY_EMPTY;
import static cn.iocoder.yudao.module.erp.enums.ErrorCodeConstants.FORECAST_DAILY_TOTAL_HISTORY_WEEKLY_RATE_EMPTY;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.date.ChineseDate;
import cn.hutool.core.util.StrUtil;
import cn.iocoder.yudao.framework.common.exception.enums.GlobalErrorCodeConstants;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.erp.api.forecastSales.dto.ForecastDailyProductSalesDto;
import cn.iocoder.yudao.module.erp.controller.admin.forecastDailyProductTotal.vo.ForecastDailyProductTotalPageReqVO;
import cn.iocoder.yudao.module.erp.controller.admin.forecastDailyProductTotal.vo.ForecastDailyProductTotalRespVO;
import cn.iocoder.yudao.module.erp.controller.admin.forecastDailyProductTotal.vo.ForecastDailyProductTotalSaveReqVO;
import cn.iocoder.yudao.module.erp.controller.admin.forecastDailyTotal.vo.FestivalBaseTotalsVO;
import cn.iocoder.yudao.module.erp.controller.admin.forecastDailyTotal.vo.FestivalRatiosVO;
import cn.iocoder.yudao.module.erp.controller.admin.forecastDailyTotal.vo.ForecastDailyResultVO;
import cn.iocoder.yudao.module.erp.controller.admin.forecastDailyTotal.vo.ForecastDailyTotalPageReqVO;
import cn.iocoder.yudao.module.erp.controller.admin.forecastDailyTotal.vo.HistoryDailySalesVO;
import cn.iocoder.yudao.module.erp.controller.admin.forecastDailyTotal.vo.LunarForecastContextVO;
import cn.iocoder.yudao.module.erp.controller.admin.forecastDailyTotal.vo.LunarGroupVO;
import cn.iocoder.yudao.module.erp.controller.admin.forecastSales.vo.staticSales.ErpForecastHisShopItemRespVO;
import cn.iocoder.yudao.module.erp.controller.admin.forecastSales.vo.staticSales.ErpItemPriceVO;
import cn.iocoder.yudao.module.erp.dal.dataobject.forecastDailyProductTotal.ForecastDailyProductTotalDO;
import cn.iocoder.yudao.module.erp.dal.dataobject.forecastDailyTotal.ForecastDailyTotalDO;
import cn.iocoder.yudao.module.erp.dal.dataobject.forecastHoliday.ForecastHolidayDO;
import cn.iocoder.yudao.module.erp.dal.dataobject.forecastInfluence.ForecastInfluenceDO;
import cn.iocoder.yudao.module.erp.dal.dataobject.forecastYearWeekSetting.ForecastYearWeekSettingDO;
import cn.iocoder.yudao.module.erp.dal.mysql.forecastDailyProductTotal.ForecastDailyProductTotalMapper;
import cn.iocoder.yudao.module.erp.dal.mysql.forecastDailyTotal.ForecastDailyTotalMapper;
import cn.iocoder.yudao.module.erp.dal.mysql.forecastHoliday.ForecastHolidayMapper;
import cn.iocoder.yudao.module.erp.dal.mysql.forecastInfluence.ForecastInfluenceMapper;
import cn.iocoder.yudao.module.erp.dal.mysql.forecastSales.ErpForecastSalesMapper;
import cn.iocoder.yudao.module.erp.dal.mysql.forecastYearWeekSetting.ForecastYearWeekSettingMapper;
import cn.iocoder.yudao.module.erp.service.historySalesData.HistorySalesDataService;
import cn.iocoder.yudao.module.erp.service.pyService.PyFunctionService;
import cn.iocoder.yudao.module.erp.service.pyService.dto.ForecastFQFPDailyRatioDTO;
import cn.iocoder.yudao.module.erp.service.pyService.dto.ForecastFQFPDailyTotalDTO;
import cn.iocoder.yudao.module.pss.api.productinfo.ProductInfoApi;
import cn.iocoder.yudao.module.pss.api.productinfo.dto.ProductInfoDto;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import jakarta.annotation.Resource;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

/**
 * ERP 预测模型-每日商品预测总量 Service 实现类
 *
 * @author zong peng
 */
@Service
@Validated
@Slf4j
public class ForecastDailyProductTotalServiceImpl implements ForecastDailyProductTotalService {

  @Resource
  private ForecastDailyProductTotalMapper forecastDailyProductTotalMapper;
  @Resource
  private ForecastDailyTotalMapper forecastDailyTotalMapper;
  @Resource
  private ErpForecastSalesMapper forecastSalesMapper;
  @Resource
  private ForecastHolidayMapper forecastHolidayMapper;
  @Resource
  private ForecastYearWeekSettingMapper forecastYearWeekSettingMapper;
  @Resource
  private ForecastInfluenceMapper forecastInfluenceMapper;
  @Resource
  private ProductInfoApi productInfoApi;
  @Resource
  private HistorySalesDataService historySalesDataService;
  @Resource
  private PyFunctionService pyFunctionService;

  @Override
  public Long createForecastDailyProductTotal(ForecastDailyProductTotalSaveReqVO createReqVO) {
    // 插入
    ForecastDailyProductTotalDO forecastDailyProductTotal = BeanUtils.toBean(createReqVO,
        ForecastDailyProductTotalDO.class);
    forecastDailyProductTotalMapper.insert(forecastDailyProductTotal);
    // 返回
    return forecastDailyProductTotal.getId();
  }

  @Override
  public void updateForecastDailyProductTotal(ForecastDailyProductTotalSaveReqVO updateReqVO) {
    // 校验存在
    validateForecastDailyProductTotalExists(updateReqVO.getId());
    // 更新
    ForecastDailyProductTotalDO updateObj = BeanUtils.toBean(updateReqVO,
        ForecastDailyProductTotalDO.class);
    forecastDailyProductTotalMapper.updateById(updateObj);
  }

  @Override
  public void deleteForecastDailyProductTotal(Long id) {
    // 校验存在
    validateForecastDailyProductTotalExists(id);
    // 删除
    forecastDailyProductTotalMapper.deleteById(id);
  }

  private void validateForecastDailyProductTotalExists(Long id) {
    if (forecastDailyProductTotalMapper.selectById(id) == null) {
      throw exception(FORECAST_DAILY_PRODUCT_TOTAL_NOT_EXISTS);
    }
  }

  @Override
  public ForecastDailyProductTotalDO getForecastDailyProductTotal(Long id) {
    return forecastDailyProductTotalMapper.selectById(id);
  }

  @Override
  public PageResult<ForecastDailyProductTotalDO> getForecastDailyProductTotalPage(
      ForecastDailyProductTotalPageReqVO pageReqVO) {
    return forecastDailyProductTotalMapper.selectPage(pageReqVO);
  }

  @Override
  public List<ForecastDailyProductTotalRespVO> getForecastDailyProductTotalAmount(
      ForecastDailyProductTotalPageReqVO pageReqVO) {
    List<ForecastDailyProductTotalDO> forecastDailyProductTotalList = getForecastDailyProductTotalPage(
        pageReqVO).getList();
    // 获取商品价格
    List<ErpItemPriceVO> items = forecastSalesMapper.selectItemPriceList();

    // 步骤1：创建商品单价映射表（商品code -> 单价）
    Map<String, BigDecimal> itemPriceMap = items.stream()
        .collect(Collectors.toMap(
            ErpItemPriceVO::getItemCode,
            ErpItemPriceVO::getItemPrice,
            (existing, replacement) -> existing
        ));

    // 步骤2：按日期分组计算每日销售总额
    Map<LocalDate, BigDecimal> dailyTotalMap = forecastDailyProductTotalList.parallelStream()
        .collect(Collectors.groupingBy(
            ForecastDailyProductTotalDO::getForecastDate,
            Collectors.reducing(
                BigDecimal.ZERO,
                sale -> {
                  BigDecimal price = itemPriceMap.getOrDefault(sale.getItemCode(), BigDecimal.ZERO);
                  return price.multiply(sale.getForecastDailyItemTotal())
                      .setScale(2, RoundingMode.HALF_UP);
                },
                BigDecimal::add
            )
        ));

    return dailyTotalMap.entrySet().stream().sorted(Map.Entry.comparingByKey())
        .map(entry -> new ForecastDailyProductTotalRespVO().setForecastDate(entry.getKey())
            .setAmount(entry.getValue()))
        .collect(Collectors.toList());
  }

  @Override
  public String generateForecastDailyTotal(ForecastDailyTotalPageReqVO pageReqVO) {
    /* 全天总量/全天单品总量预测 =>
     *    1.清洗历史数据，将节日包含前后影响天数，均替换为非节
     *    2.按替换后的非节的销售数据，归类周趋势，并将周趋势应用于未来的预测范围
     *    3.将预测周的总量，按历史同期周内每日占比拆分到预测天
     *    4.将预测的天总量，按最近实际销售的相同星期的单品销售占全天占比，拆分为单品
     * 普通节日增量修正逻辑=>
     *    1.通过节假日维护档案，匹配历史上与预测节日放假规则一致的历史节日
     *    2.基于去年的节前、正节、节后的实际销售，对比相应的基数周，得到各阶段的节日增量系数
     *    3.通过今年的节前销售数据（基数），和历史同规则节日的同期节日各阶段增量，得到预测的节日各阶段的预测总量
     *    4.同理根据历史同期各阶段内的每天的占比，将今年各阶段总量拆分到阶段内的每天
     *    5.全天拆分到单品时取最近实际销售的7天范围，每天单品占当天的销售占比，按星期映射到预测范围
     * 年关节日修正逻辑=>
     *    1.若年关前后的非节日期，在往年属于年关内，无法通过普通周变化趋势推理出年关前的基数，则将每年的年关五周作为中心点，
     *      同时向前推理N组7天一组的数据，截止到今年的某组日期映射到去年完全不属于年关五周内，再根据各组距离年关五周的距离，
     *      得到一份距离增量关系，基于去年的增量，再配合今年的基数，推出年关五周前的非节完整预测数据，既保留年季节性也符合年关五周前的节日趋势
     *    2.年关五周定义，将正月初一定为年关五周中第三周的第一天，则向前向后扩充两周，共35天
     *    3.使用去年年关五周总量比上最近7天(基数周)得到年关五周总增量，再通过五周内各周占比拆分到具体周，根据具体某一周内的第几天拆分到日，
     *      再根据同期日的各商品占比拆分到具体单品。该环节和最近7天的商品销售占比无关，与去年年关内的销售有关
     *    4.年后同理，若年关五周后的非节日期在往年属于年关五周，则基于年关五周的最后一周作为基数，通过去年的趋势将今年无法计算的范围进行预测
     * 夫妻肺片=>
     *    1.单独使用模型进行计算，由模型分析历史夫妻肺片的销量走势，得到未来的肺片总量预估值，
     *    2.通过预估未来每一天的各个组成单品的占比系数，将预估总量拆分为各个具体单品的预估量
     *    3.将各组成单品的预估量和其他商品一并存储，作为预估商品销量的数据
     */
    if (pageReqVO == null || pageReqVO.getForecastDate() == null) {
      throw new IllegalArgumentException("Invalid request parameters");
    }

    // 1. 从查询数组中获取预测日期范围(当预测起始日期和实际销售日期之间出现缺口时，默认以实际销售的第二天作为预测起始日期)
    LocalDate forecastStartDate = Arrays.stream(pageReqVO.getForecastDate())
        .min(LocalDate::compareTo)
        .map(x -> LocalDate.now().plusDays(1).isBefore(x) ? LocalDate.now().plusDays(1) : x)
        .orElseThrow(() -> exception(FORECAST_DAILY_GENERATE_INPUT_ERROR));
    LocalDate forecastEndDate = Arrays.stream(pageReqVO.getForecastDate())
        .max(LocalDate::compareTo).orElseThrow();

    // 2. 初始化配置 -- 周配置、节假日范围、历史每日销售修正系数
    List<ForecastYearWeekSettingDO> weekConfigs = forecastYearWeekSettingMapper.selectList();
    List<ForecastHolidayDO> festivalPeriods = forecastHolidayMapper.selectList();
    List<ForecastInfluenceDO> forecastInfluences = forecastInfluenceMapper.selectList();

    // 3. 执行预测流程
    List<ForecastDailyResultVO> forecastResults = forecastDailyTotals(
        forecastStartDate, forecastEndDate, weekConfigs, festivalPeriods, forecastInfluences,
        pageReqVO);

    // 3.1 夫妻肺片采用模型预测方法进行总量计算以及拆分到组成单品的比例系数，将结果合并存入forecastResults
    fqfpForecast(forecastStartDate, forecastEndDate,forecastResults);

    // 4. 将预测结果分类存储
    saveForecastData(forecastResults);

    return GlobalErrorCodeConstants.SUCCESS.getMsg();
  }

  private void fqfpForecast(LocalDate forecastStartDate, LocalDate forecastEndDate, List<ForecastDailyResultVO> forecastResults) {
    try {
      // 获取每日总量和比例系数数据
      List<ForecastFQFPDailyTotalDTO> totalDTOs = pyFunctionService.forecastFQFPDailyQty(forecastStartDate, forecastEndDate);
      List<ForecastFQFPDailyRatioDTO> ratioDTOs = pyFunctionService.forecastFQFPDailyRatio(forecastStartDate, forecastEndDate);

      // 若预测总量为空或比例系数为空，则不做任何处理
      if (CollUtil.isEmpty(totalDTOs) || CollUtil.isEmpty(ratioDTOs)){
        return;
      }

      // 按日期排序总量数据（从小到大）
      totalDTOs.sort(Comparator.comparing(ForecastFQFPDailyTotalDTO::getDs));

      // 创建结果集的日期索引映射
      Map<LocalDate, ForecastDailyResultVO> resultMap = new HashMap<>();
      for (ForecastDailyResultVO vo : forecastResults) {
        resultMap.put(vo.getDate(), vo);
      }

      // 按日期分组比例数据
      Map<LocalDate, List<ForecastFQFPDailyRatioDTO>> ratioMap = ratioDTOs.stream()
          .collect(Collectors.groupingBy(ForecastFQFPDailyRatioDTO::getDate));

      // 按日期顺序处理每个总量条目
      for (ForecastFQFPDailyTotalDTO totalDTO : totalDTOs) {
        LocalDate date = totalDTO.getDs();
        BigDecimal dailyTotal = totalDTO.getPrediction();

        // 获取该日期的比例数据
        List<ForecastFQFPDailyRatioDTO> ratioList = ratioMap.getOrDefault(date, Collections.emptyList());

        // 获取或创建该日期的结果对象
        ForecastDailyResultVO resultVO = resultMap.get(date);
        if (resultVO == null) {
          resultVO = new ForecastDailyResultVO(date);
          resultVO.setTotalQuantity(BigDecimal.ZERO);
          resultMap.put(date, resultVO);
          forecastResults.add(resultVO);
        }

        // 处理该日期的每个商品比例
        for (ForecastFQFPDailyRatioDTO ratioDTO : ratioList) {
          String productCode = ratioDTO.getItemCode();
          BigDecimal ratio = ratioDTO.getRatio();

          // 商品数量 = 总量 × 比例系数
          BigDecimal productQty = dailyTotal.multiply(ratio);

          // 更新总数量
          resultVO.setTotalQuantity(resultVO.getTotalQuantity().add(productQty));

          // 更新商品预测数量
          Map<String, BigDecimal> productForecast = resultVO.getProductForecast();
          productForecast.put(productCode, productQty);
        }
      }
    }catch (Exception e){
      log.error("[forecast]夫妻肺片计算出错：{}", e.getMessage());
    }

  }

  private void saveForecastData(List<ForecastDailyResultVO> forecastResults) {
    // 获取所有商品档案
    List<ProductInfoDto> itemList = productInfoApi.getProductInfoList().getCheckedData();

    // 根据预测数据的最早最晚日期，获取待新增或更新数据
    LocalDate forecastStartDate = forecastResults.stream()
        .min(Comparator.comparing(ForecastDailyResultVO::getDate)).orElseThrow().getDate();
    LocalDate forecastEndDate = forecastResults.stream()
        .max(Comparator.comparing(ForecastDailyResultVO::getDate)).orElseThrow().getDate();

    // 获取待新增或更新数据
    List<ForecastDailyTotalDO> forecastDailyTotalList = forecastDailyTotalMapper.selectList(
        new LambdaQueryWrapperX<ForecastDailyTotalDO>().between(ForecastDailyTotalDO::getForecastDate, forecastStartDate,
            forecastEndDate));
    List<ForecastDailyProductTotalDO> forecastDailyProductTotalList = forecastDailyProductTotalMapper.selectList(
        new LambdaQueryWrapperX<ForecastDailyProductTotalDO>().between(ForecastDailyProductTotalDO::getForecastDate, forecastStartDate,
            forecastEndDate));

    // 构建历史数据的分组Map
    Map<LocalDate, ForecastDailyTotalDO> totalMap = forecastDailyTotalList.parallelStream()
        .collect(Collectors.toMap(ForecastDailyTotalDO::getForecastDate, Function.identity()));

    Map<String, ForecastDailyProductTotalDO> productMap = forecastDailyProductTotalList.stream()
        .collect(Collectors.toMap(
            item -> String.join("|", item.getForecastDate().toString(), item.getItemCode()),
            Function.identity()
        ));

    // 处理预测结果
    List<ForecastDailyTotalDO> totalQuantityList = new ArrayList<>();
    List<ForecastDailyProductTotalDO> productForecastList = new ArrayList<>();
    for (ForecastDailyResultVO forecast : forecastResults) {
      LocalDate date = forecast.getDate();

      // 处理全天总量记录，更新全天总量
      ForecastDailyTotalDO totalDO = totalMap.getOrDefault(date,
          new ForecastDailyTotalDO().setForecastDate(date));
      totalDO.setForecastDailyTotal(forecast.getTotalQuantity().setScale(0, RoundingMode.HALF_UP));
      totalQuantityList.add(totalDO);

      // 处理每日商品预测量
      for (Map.Entry<String, BigDecimal> entry : forecast.getProductForecast().entrySet()) {
        String productId = entry.getKey();
        BigDecimal qty = entry.getValue();

        // 获取商品名称
        String productName = itemList.stream()
            .filter(item -> productId.equals(item.getProductCode()))
            .findFirst()
            .map(ProductInfoDto::getProductName)
            .orElse("未知商品");

        // 构建日期商品的唯一键
        String compositeKey = String.join("|", date.toString(), productId);

        // 匹配预测数据，若无预测数据则新增一条
        ForecastDailyProductTotalDO productDO = productMap.getOrDefault(compositeKey,
            new ForecastDailyProductTotalDO().setForecastDate(date).setItemCode(productId)
                .setItemName(productName));
        productDO.setForecastDailyItemTotal(qty.setScale(0, RoundingMode.HALF_UP));
        productForecastList.add(productDO);
      }
    }

    // 对预测数据进行新增或更新
    // 对 forecastDailyTotalMapper 操作
    List<ForecastDailyTotalDO> insertList = totalQuantityList.stream()
        .filter(x -> x.getId() == null || x.getId() == 0)
        .collect(Collectors.toList());
    if (!insertList.isEmpty()) {
      forecastDailyTotalMapper.insertBatch(insertList);
    }

    List<ForecastDailyTotalDO> updateList = totalQuantityList.stream()
        .filter(x -> x.getId() != null && x.getId() != 0)
        .collect(Collectors.toList());
    if (!updateList.isEmpty()) {
      forecastDailyTotalMapper.updateBatch(updateList);
    }

// 对 forecastDailyProductTotalMapper 操作
    List<ForecastDailyProductTotalDO> productInsertList = productForecastList.stream()
        .filter(x -> x.getId() == null || x.getId() == 0)
        .collect(Collectors.toList());
    if (!productInsertList.isEmpty()) {
      forecastDailyProductTotalMapper.insertBatch(productInsertList);
    }

    List<ForecastDailyProductTotalDO> productUpdateList = productForecastList.stream()
        .filter(x -> x.getId() != null && x.getId() != 0)
        .collect(Collectors.toList());
    if (!productUpdateList.isEmpty()) {
      forecastDailyProductTotalMapper.updateBatch(productUpdateList);
    }
  }

  /**
   * 全天总量预测主方法 -- 先将所有日期视作非节日进行预测，再生成节日预测量并覆盖原先的非节日预测数据
   *
   * @param forecastStartDate 预测起始日期
   * @param forecastEndDate   预测截止日期
   * @param weekConfigs       周配置列表
   * @param festivalPeriods   节假日范围列表
   * @return 预测结果列表
   */
  private List<ForecastDailyResultVO> forecastDailyTotals(LocalDate forecastStartDate,
      LocalDate forecastEndDate, List<ForecastYearWeekSettingDO> weekConfigs,
      List<ForecastHolidayDO> festivalPeriods, List<ForecastInfluenceDO> forecastInfluences,
      ForecastDailyTotalPageReqVO pageReqVO) {

    Integer groupType = pageReqVO.getType();
    Integer restoreEmptyType = pageReqVO.getRestoreEmptyType();
    Integer temperatureCorrection = pageReqVO.getTemperatureCorrection();

    // 获取商品信息
    List<ProductInfoDto> items = productInfoApi.getProductInfoList().getCheckedData().stream()
        .filter(x -> StrUtil.isNotBlank(x.getPredictedGroup())).collect(Collectors.toList());

    // 步骤1: 获取历史销售数据 (查CK数据库的应计销售)
    List<ErpForecastHisShopItemRespVO> historicalSalesDetailList =
        historySalesDataService.getHistoricalSalesDetailList(forecastStartDate, restoreEmptyType,
            items);

    // 根据 groupType 决定是否分组
    Map<String, List<ProductInfoDto>> groupedItems = new HashMap<>();
    if (groupType == null || groupType == 0) {
      // 不分组，所有商品放入同一个分组
      groupedItems.put("ALL_ITEMS", items);
    } else {
      // 按商品类型分组
      groupedItems = items.stream()
          .collect(Collectors.groupingBy(ProductInfoDto::getPredictedGroup));
    }

    // 初始化最终结果汇总集合结构
    List<ForecastDailyResultVO> allProductForecasts = new ArrayList<>();

    // 遍历每个分组
    for (Map.Entry<String, List<ProductInfoDto>> entry : groupedItems.entrySet()) {
      // 将本轮分组下的所有商品编码提取为set集合
      Set<String> productCodeSet = entry.getValue().stream().map(ProductInfoDto::getProductCode)
          .collect(Collectors.toSet());

      // 从历史销售数据中，筛选本轮分组的商品范围
      List<ErpForecastHisShopItemRespVO> historicalSales = historicalSalesDetailList.stream()
          .filter(x -> productCodeSet.contains(x.getItemCode())).collect(Collectors.toList());

      if (historicalSales.isEmpty()) {
        continue;
//        throw exception(ErrorCodeConstants.FORECAST_DAILY_ACCRUED_SALES_NOT_EXISTS);
      }

      // 将本轮分组的商品范围的销售数据明细，构造为 销售日期、分组合计和商品明细的列表，此处包含填充缺失销售数据的处理
      List<HistoryDailySalesVO> historicalSalesVOList = historySalesDataService.buildHistoricalSalesData(
          historicalSales);

      // 步骤2: 节假日数据清洗（使用分组数据）
      List<HistoryDailySalesVO> cleanedSales = cleanFestivalData(
          historicalSalesVOList, forecastStartDate, festivalPeriods, forecastInfluences
      );

      // 步骤3: 计算周数映射（基于分组数据）
      Map<LocalDate, String> weekNumberMap = buildWeekNumberMap(cleanedSales, weekConfigs);

      // 步骤4: 预测周总量（基于分组数据）
      Map<String, BigDecimal> weeklyForecasts = forecastWeeklyTotals(
          forecastStartDate, forecastEndDate, cleanedSales, weekNumberMap, weekConfigs
      );

      // 步骤5: 拆分到每日总量（基于分组数据）
      Map<LocalDate, BigDecimal> dailyTotals = splitToDailyTotals(cleanedSales, weeklyForecasts,
          forecastStartDate, forecastEndDate, weekConfigs);

      // 步骤6: 拆分到单品预测（基于分组数据）
      List<ForecastDailyResultVO> productForecasts = splitToProductForecasts(cleanedSales,
          dailyTotals, forecastStartDate, weekConfigs, forecastInfluences, temperatureCorrection, festivalPeriods);

      allProductForecasts.addAll(productForecasts);
    }

    // 新增合并步骤：将各分组的预测结果按日期合并
    List<ForecastDailyResultVO> mergedResults = mergeDailyResults(allProductForecasts);

    // 步骤7: 统一修正节假日影响（基于已形成的非节预测数据，配合实际历史真实销量进行处理）
    return adjustForFestivals(mergedResults,
        historySalesDataService.buildHistoricalSalesData(historicalSalesDetailList),
        festivalPeriods,
        forecastStartDate, forecastEndDate);
  }

  private List<ForecastDailyResultVO> mergeDailyResults(
      List<ForecastDailyResultVO> allProductForecasts) {
    // 按日期分组合并结果
    Map<LocalDate, ForecastDailyResultVO> mergedMap = new HashMap<>();

    for (ForecastDailyResultVO dailyResult : allProductForecasts) {
      LocalDate date = dailyResult.getDate();
      BigDecimal qty = dailyResult.getTotalQuantity();
      Map<String, BigDecimal> productMap = dailyResult.getProductForecast();

      // 初始化或获取该日期的合并对象
      ForecastDailyResultVO mergedResult = mergedMap.computeIfAbsent(date, k ->
          new ForecastDailyResultVO(date)
      );

      // 合并总量
      BigDecimal mergedQty = Optional.ofNullable(mergedResult.getTotalQuantity())
          .orElse(BigDecimal.ZERO).add(Optional.ofNullable(qty).orElse(BigDecimal.ZERO));
      mergedResult.setTotalQuantity(mergedQty);

      // 合并单品预测Map
      Map<String, BigDecimal> mergedProductMap = mergedResult.getProductForecast();
      productMap.forEach((productCode, value) ->
          mergedProductMap.merge(
              productCode,
              value,
              BigDecimal::add
          )
      );
    }

    // 转换为列表并按日期排序
    return mergedMap.values().stream()
        .sorted(Comparator.comparing(ForecastDailyResultVO::getDate))
        .collect(Collectors.toList());
  }

  // 数据清洗 - 替换节假日数据
  private List<HistoryDailySalesVO> cleanFestivalData(List<HistoryDailySalesVO> historicalSales,
      LocalDate forecastStartDate, List<ForecastHolidayDO> festivalPeriods,
      List<ForecastInfluenceDO> forecastInfluences) {
    log.info("正在清洗节假日数据...");
    List<HistoryDailySalesVO> cleanedData = new ArrayList<>();

    // 引入历史销售数据修正系数，将 forecastInfluences 转换为 日期 - 系数 方便匹配
    Map<LocalDate, BigDecimal> influenceMap = forecastInfluences.stream()
        .collect(Collectors.toMap(ForecastInfluenceDO::getInfluenceDate,
            ForecastInfluenceDO::getInfluenceRate));

    // 遍历历史销售数据，处理修正系数和节日替换
    for (HistoryDailySalesVO sale : historicalSales) {
      // 跳过预测日期之后的数据
      if (sale.getDate().isAfter(forecastStartDate.minusDays(1))) {
        continue;
      }

      // 若无法获取当前日期的系数，或系数为0，则默认为1，否则使用设置的系数
      BigDecimal influenceRate = !influenceMap.containsKey(sale.getDate()) ||
          influenceMap.get(sale.getDate()).compareTo(BigDecimal.ZERO) < 1 ? BigDecimal.ONE
          : influenceMap.get(sale.getDate());

      // 将历史销售数据除以设定的系数，得到理论还原量 （98 / 0.98 = 100），并将计算结果覆盖历史销售数据
      sale.setTotalQuantity(sale.getTotalQuantity().divide(influenceRate, 4, RoundingMode.HALF_UP));

      // 单品明细同理，进行与总量一致的等比还原
      Map<String, BigDecimal> updatedProductSales = new HashMap<>();
      sale.getProductSales().forEach((productId, qty) ->
          updatedProductSales.put(productId, qty.divide(influenceRate, 4, RoundingMode.HALF_UP))
      );
      sale.setProductSales(updatedProductSales);

      // 检查是否为节假日（范围含节前节后），决定是否需要进行非节替换
      if (isFestival(sale.getDate(), festivalPeriods)) {
        // 获取节前最近非节的相同星期的当日销售数据
        HistoryDailySalesVO replacement = findReplacementSale(historicalSales, sale.getDate(),
            festivalPeriods);
        if (replacement != null) {
          // 替换节日数据时，将历史数据的销售总额和商品销售明细赋值给节日日期的新数据体，并将该数据存入清洗后数据集合
          HistoryDailySalesVO historyDailySalesVO = new HistoryDailySalesVO()
              .setDate(sale.getDate()).setTotalQuantity(replacement.getTotalQuantity())
              .setProductSales(replacement.getProductSales());
          cleanedData.add(historyDailySalesVO);
          log.info("数据清洗： {} [节假日] 替换为 {} [非节假日]", sale.getDate(),
              replacement.getDate());
        } else {
          // 找不到替代数据，保留原数据
          cleanedData.add(sale);
        }
      } else {
        cleanedData.add(sale);
      }
    }
    return cleanedData;
  }

  /**
   * 判断是否为节假日 判断依据为该日期是否介于某个节日的日期范围内（节日范围包含节前和节后影响天数）
   */
  private boolean isFestival(LocalDate date, List<ForecastHolidayDO> festivalPeriods) {
    return festivalPeriods.stream().anyMatch(fp -> fp.contains(date));
  }

  // 根据节日日期和所属节日持续范围，查找节前可以用于替代的销售数据
  private HistoryDailySalesVO findReplacementSale(List<HistoryDailySalesVO> sales,
      LocalDate festivalDate, List<ForecastHolidayDO> festivalPeriods) {
    // 取前三周范围的销售数据，以及当前处理的节日日期所属星期
    LocalDate searchStart = festivalDate.minusWeeks(6);
    int targetDayOfWeek = festivalDate.getDayOfWeek().getValue();

    // 在前三周范围内，筛选相同星期并且非节的历史数据，取最近的一条返回，若无匹配数据则返回空
    return sales.stream()
        .filter(s -> s.getDate().isAfter(searchStart) && s.getDate().isBefore(festivalDate))
        .filter(s -> s.getDate().getDayOfWeek().getValue() == targetDayOfWeek)
        .filter(s -> !isFestival(s.getDate(), festivalPeriods)) // 确保替代日不是节假日
        .max(Comparator.comparing(HistoryDailySalesVO::getDate))
        .orElse(null);
  }

  // 构建周数映射
  private Map<LocalDate, String> buildWeekNumberMap(List<HistoryDailySalesVO> cleanedSales,
      List<ForecastYearWeekSettingDO> weekConfigs) {
    log.info("构建周数映射...");

    // 将清洗后的历史销售数据按日期排序
    cleanedSales.sort(Comparator.comparing(HistoryDailySalesVO::getDate));

    // 构建每日销售日期对应的 年-周 key
    Map<LocalDate, String> weekNumberMap = new HashMap<>();
    for (HistoryDailySalesVO sale : cleanedSales) {
      String weekKey = calculateWeekNumber(sale.getDate(), weekConfigs);
      weekNumberMap.put(sale.getDate(), weekKey);
      log.info(" {} -> {}", sale.getDate(), weekKey);
    }

    return weekNumberMap;
  }

  // 根据日期计算对应的周数
  private static String calculateWeekNumber(LocalDate date,
      List<ForecastYearWeekSettingDO> weekConfigs) {
    // 找到对应年份的起始周日期配置
    ForecastYearWeekSettingDO config = weekConfigs.stream()
        .filter(c -> !c.getBeginDate().isAfter(date))
        .max(Comparator.comparing(ForecastYearWeekSettingDO::getBeginDate))
        .orElseThrow(() -> new IllegalArgumentException("未找到日期：" + date + "的周配置"));

    // 返回带年份的周键
    return config.getWeekKey(date);
  }

  // 预测周总量 -- 去除节日影响的销售总量
  private Map<String, BigDecimal> forecastWeeklyTotals(LocalDate startDate,
      LocalDate endDate, List<HistoryDailySalesVO> cleanedSales,
      Map<LocalDate, String> weekNumberMap, List<ForecastYearWeekSettingDO> weekConfigs) {
    log.info("预测忽略节日的周销售总量...");
    Map<String, BigDecimal> weeklyForecasts = new HashMap<>();

    // 1. 按周键分组历史数据，并过滤不满7天的周（历史数据不满7天的周无法统计某一周与前一周的趋势）
    Map<String, BigDecimal> historyWeeklyTotals = calculateWeeklyTotals(cleanedSales,
        weekNumberMap);

    // 2. 获取预测范围内的带年份的周数周键并排序
    List<String> sortedForecastWeeks = generateSortedWeekKeys(startDate, endDate, weekConfigs);

    // 3. 计算历史周的变化系数
    Map<String, BigDecimal> weeklyChangeFactors = calculateChangeFactors(historyWeeklyTotals);

    // 4. 预测各周总量
    predictWeeklyForecasts(sortedForecastWeeks, historyWeeklyTotals, weeklyChangeFactors,
        weeklyForecasts, weekConfigs);

    return weeklyForecasts;
  }

  // 根据日期范围，生成范围内的年周数周键的列表
  private static List<String> generateSortedWeekKeys(LocalDate startDate, LocalDate endDate,
      List<ForecastYearWeekSettingDO> weekConfigs) {
    return Stream.iterate(startDate, date -> !date.isAfter(endDate), date -> date.plusDays(1))
        .map(date -> calculateWeekNumber(date, weekConfigs))
        .distinct()
        .sorted(Comparator.comparing((String weekKey) -> {
          String[] parts = weekKey.split("-");
          return new WeekKey(Integer.parseInt(parts[0]), Integer.parseInt(parts[1]));
        }))
        .toList();
  }

  // 计算历史周总量
  private static Map<String, BigDecimal> calculateWeeklyTotals(
      List<HistoryDailySalesVO> cleanedSales, Map<LocalDate, String> weekNumberMap) {
    Map<String, List<HistoryDailySalesVO>> weeklySalesMap = cleanedSales.stream()
        .collect(Collectors.groupingBy(sale -> weekNumberMap.get(sale.getDate())));

    // 仅返回分组内记录条数为7条的分组数据，转为map存储
    Map<String, BigDecimal> historyWeeklyTotalMap = weeklySalesMap.entrySet().stream()
        .filter(entry -> entry.getValue().size() == 7).collect(
            Collectors.toMap(Entry::getKey,
                entry -> entry.getValue().stream().map(HistoryDailySalesVO::getTotalQuantity)
                    .reduce(BigDecimal.ZERO, BigDecimal::add)));

    if (historyWeeklyTotalMap.isEmpty()) {
      throw exception(FORECAST_DAILY_TOTAL_HISTORY_WEEKLY_EMPTY);
    }

    return historyWeeklyTotalMap;
  }

  // 计算历史周的变化系数
  private static Map<String, BigDecimal> calculateChangeFactors(
      Map<String, BigDecimal> historyWeeklyTotals) {
    // 将年周数周键，按照年份优先，其次周数的规则进行排序
    List<String> sortedWeeks = historyWeeklyTotals.keySet().stream()
        .sorted(Comparator.comparing((String weekKey) -> {
          String[] parts = weekKey.split("-");
          return new WeekKey(Integer.parseInt(parts[0]), Integer.parseInt(parts[1]));
        }))
        .toList();

    // 遍历有序的年周列表，用后一周比上前一周，获取周变化趋势
    Map<String, BigDecimal> weeklyChangeFactors = new HashMap<>();
    for (int i = 1; i < sortedWeeks.size(); i++) {
      // 获取当前周和前一周的周键
      String currentWeek = sortedWeeks.get(i);
      String prevWeek = sortedWeeks.get(i - 1);
      // 获取当前周和前一周的周总量
      BigDecimal currentTotal = historyWeeklyTotals.get(currentWeek);
      BigDecimal prevTotal = historyWeeklyTotals.get(prevWeek);

      // 仅当前一周的总量大于0时才计算周变化趋势
      if (prevTotal.compareTo(BigDecimal.ZERO) > 0) {
        BigDecimal changeFactor = currentTotal.divide(prevTotal, 2, RoundingMode.HALF_UP);
        weeklyChangeFactors.put(currentWeek, changeFactor);
        log.info("  {} -> {} 变化系数: {}", prevWeek, currentWeek, changeFactor);
      }
    }
    return weeklyChangeFactors;
  }

  // 预测周总量
  private static void predictWeeklyForecasts(List<String> sortedForecastWeeks,
      Map<String, BigDecimal> historyWeeklyTotals, Map<String, BigDecimal> weeklyChangeFactors,
      Map<String, BigDecimal> weeklyForecasts, List<ForecastYearWeekSettingDO> weekConfigs) {

    Comparator<String> weekComparator = Comparator.comparing((String weekKey) -> {
      String[] parts = weekKey.split("-");
      return new WeekKey(Integer.parseInt(parts[0]), Integer.parseInt(parts[1]));
    });

    // 从完整周范围的历史周趋势记录中，获取最近的一条，作为本次计算的基数周数据
    String maxHistoricalWeek = Collections.max(historyWeeklyTotals.keySet(), weekComparator);
    weeklyForecasts.put(maxHistoricalWeek, historyWeeklyTotals.get(maxHistoricalWeek));

    // 遍历已排序的周键，当周键属于预测范围内时，计算预测周总量
    for (String week : sortedForecastWeeks) {
      if (week.equals(maxHistoricalWeek)) {
        continue;
      }

      // 根据当前周键，获取去年同期周的周键
      String previousYearSameWeek = getPreviousYearSameWeekKey(week, weekConfigs);
      // 根据当前周键，获取最近周的周键（从前往后：基数周、预测的第一周、预测的第二周、预测的第三周。。。。。）
      String previousWeekKey = getPreviousWeekKey(week, weekConfigs);

      // 若无法获取去年同期周的周键 或 无法获取去年同期周的变化系数，均报错提示
      if (previousYearSameWeek == null || !weeklyChangeFactors.containsKey(previousYearSameWeek)) {
        throw exception(FORECAST_DAILY_TOTAL_HISTORY_WEEKLY_RATE_EMPTY, previousYearSameWeek);
      }

      // 获取去年同期周趋势，并根据最近一周的总量进行计算，得到预测周总量，存入map中，下一周预测时也会基于本次预测的周总量计算
      BigDecimal changeFactor = weeklyChangeFactors.getOrDefault(previousYearSameWeek,
          BigDecimal.ONE);
      BigDecimal forecastTotal = weeklyForecasts.get(previousWeekKey).multiply(changeFactor)
          .setScale(2, RoundingMode.HALF_UP);

      weeklyForecasts.put(week, forecastTotal);
      log.info("  预测周 {}: {} (前一周 {} * 系数 {})", week, forecastTotal,
          weeklyForecasts.get(previousWeekKey), changeFactor);
    }
  }

  // 辅助类：用于周键排序
  private record WeekKey(int year, int week) implements Comparable<WeekKey> {

    @Override
    public int compareTo(WeekKey other) {
      if (this.year != other.year) {
        return Integer.compare(this.year, other.year);
      }
      return Integer.compare(this.week, other.week);
    }
  }

  // 根据传入的周键，获取前一年的同期周（2024-12 -> 2025-12）
  private static String getPreviousYearSameWeekKey(String currentWeekKey,
      List<ForecastYearWeekSettingDO> weekConfigs) {
    // 解析当前周键
    String[] parts = currentWeekKey.split("-");
    int year = Integer.parseInt(parts[0]);
    int weekNumber = Integer.parseInt(parts[1]);

    // 直接计算去年同周
    int previousYear = year - 1;

    // 在 weekConfigs 中查找去年同周的配置
    for (ForecastYearWeekSettingDO config : weekConfigs) {
      if (Objects.equals(config.getYear(), String.valueOf(previousYear))) {
        return config.getWeekKey(config.getBeginDate().plusWeeks(weekNumber - 1));
      }
    }

    throw new IllegalArgumentException("无法找到去年同周的配置: " + currentWeekKey);
  }

  // 根据传入的周键，获取最近的前一周（2025-12、2025-13）
  private static String getPreviousWeekKey(String currentWeekKey,
      List<ForecastYearWeekSettingDO> weekConfigs) {
    // 解析当前周键
    String[] parts = currentWeekKey.split("-");
    int year = Integer.parseInt(parts[0]);
    int weekNumber = Integer.parseInt(parts[1]);

    // 判断是否需要跨年
    if (weekNumber == 1) {
      year--;
      weekNumber = 52;
    } else {
      weekNumber--;
    }

    // 根据新的年份和周数找到对应的周键
    for (ForecastYearWeekSettingDO config : weekConfigs) {
      if (Objects.equals(config.getYear(), String.valueOf(year))) {
        return config.getWeekKey(config.getBeginDate().plusWeeks(weekNumber - 1));
      }
    }

    throw new IllegalArgumentException("无法找到前一周的配置: " + currentWeekKey);
  }

  // 拆分到每日总量
  private Map<LocalDate, BigDecimal> splitToDailyTotals(
      List<HistoryDailySalesVO> cleanedSales, Map<String, BigDecimal> weeklyForecasts,
      LocalDate startDate, LocalDate endDate,
      List<ForecastYearWeekSettingDO> weekConfigs) {
    log.info("忽略节日的全天总量拆分到每日总量...");
    // 1. 计算历史数据中，每天的销售在所属整周的占比
    Map<String, Map<Integer, BigDecimal>> historicalWeeklyRatios = calculateHistoricalWeeklyRatios(
        cleanedSales, weekConfigs);

    // 2. 计算全局每日占比作为后备
    Map<Integer, BigDecimal> globalDailyRatios = calculateGlobalDailyRatios(cleanedSales);

    // 3. 为预测范围内的每一天分配总量
    Map<LocalDate, BigDecimal> dailyTotals = new LinkedHashMap<>();
    for (LocalDate date = startDate; !date.isAfter(endDate); date = date.plusDays(1)) {
      // 获取当前周的周键（如"2025-28"）
      String currentWeekKey = calculateWeekNumber(date, weekConfigs);

      // 获取去年同期周的周键
      String previousYearSameWeek = getPreviousYearSameWeekKey(currentWeekKey, weekConfigs);

      // 获取当前周的预测总量
      BigDecimal weeklyTotal = weeklyForecasts.get(currentWeekKey);
      if (weeklyTotal == null) {
        log.error("未找到{}周的预测数据，跳过该周", currentWeekKey);
        continue;
      }

      int dayOfWeek = date.getDayOfWeek().getValue();
      BigDecimal ratio;

      // 优先使用去年同期周的占比
      Map<Integer, BigDecimal> previousWeekRatios = historicalWeeklyRatios.get(
          previousYearSameWeek);
      if (previousWeekRatios != null) {
        ratio = previousWeekRatios.get(dayOfWeek);
        // 如果上周没有该星期几的数据，使用全局后备
        if (ratio == null) {
          ratio = globalDailyRatios.getOrDefault(dayOfWeek, new BigDecimal("0.1429"));
          log.info("历史周{}缺少星期{}数据，使用全局占比", previousYearSameWeek, dayOfWeek);
        }
      } else {
        // 没有历史周数据时使用全局后备
        ratio = globalDailyRatios.getOrDefault(dayOfWeek, new BigDecimal("0.1429"));
        log.info("未找到历史周{}数据，使用全局占比", previousYearSameWeek);
      }

      BigDecimal dailyTotal = weeklyTotal.multiply(ratio).setScale(2, RoundingMode.HALF_UP);
      dailyTotals.put(date, dailyTotal);

      log.info("  {} (当前周:{}, 历史周:{}): {} * {} = {}", date, currentWeekKey,
          previousYearSameWeek, weeklyTotal, ratio, dailyTotal);
    }

    return dailyTotals;
  }

  // 计算每天的销售在所属整周的占比
  private static Map<String, Map<Integer, BigDecimal>> calculateHistoricalWeeklyRatios(
      List<HistoryDailySalesVO> sales, List<ForecastYearWeekSettingDO> weekConfigs) {

    // 周键 - （星期 - 销售量）
    Map<String, Map<Integer, BigDecimal>> weeklyDailySums = new HashMap<>();
    // 周键 - 周总量
    Map<String, BigDecimal> weeklyTotals = new HashMap<>();

    // 第一步：按周分组并计算每日销售额总和
    for (HistoryDailySalesVO sale : sales) {
      LocalDate date = sale.getDate();
      // 根据日期获取周键和星期几，以及全天销售总量
      String weekKey = calculateWeekNumber(date, weekConfigs);
      int dayOfWeek = date.getDayOfWeek().getValue();
      BigDecimal qty = sale.getTotalQuantity();

      // 初始化周数据结构
      weeklyDailySums.computeIfAbsent(weekKey, k -> new HashMap<>());
      weeklyTotals.putIfAbsent(weekKey, BigDecimal.ZERO);

      // 累加每日销售额
      weeklyDailySums.get(weekKey).merge(dayOfWeek, qty, BigDecimal::add);
      weeklyTotals.merge(weekKey, qty, BigDecimal::add);
    }

    // 第二步：计算每周每日占比
    Map<String, Map<Integer, BigDecimal>> ratios = new HashMap<>();
    for (String weekKey : weeklyDailySums.keySet()) {
      Map<Integer, BigDecimal> dailySums = weeklyDailySums.get(weekKey);
      BigDecimal weeklyTotal = weeklyTotals.get(weekKey);
      Map<Integer, BigDecimal> weekRatios = new HashMap<>();

      // 计算每日占比（1-7 代表周一到周日）
      for (int day = 1; day <= 7; day++) {
        BigDecimal daySum = dailySums.getOrDefault(day, BigDecimal.ZERO);
        if (weeklyTotal.compareTo(BigDecimal.ZERO) > 0) {
          weekRatios.put(day, daySum.divide(weeklyTotal, 4, RoundingMode.HALF_UP));
        } else {
          weekRatios.put(day, new BigDecimal("0.1429")); // 默认值
        }
      }
      ratios.put(weekKey, weekRatios);
    }

    log.info("已计算{}个历史周的每日占比", ratios.size());
    return ratios;
  }

  // 重命名原方法：计算全局每日占比（作为后备）
  private static Map<Integer, BigDecimal> calculateGlobalDailyRatios(
      List<HistoryDailySalesVO> sales) {
    Map<Integer, BigDecimal> dailySums = new HashMap<>();
    Map<Integer, Integer> dayCounts = new HashMap<>();

    // 初始化数据结构
    for (int i = 1; i <= 7; i++) {
      dailySums.put(i, BigDecimal.ZERO);
      dayCounts.put(i, 0);
    }

    // 累加所有历史数据
    for (HistoryDailySalesVO sale : sales) {
      int dayOfWeek = sale.getDate().getDayOfWeek().getValue();
      dailySums.put(dayOfWeek, dailySums.get(dayOfWeek).add(sale.getTotalQuantity()));
      dayCounts.put(dayOfWeek, dayCounts.get(dayOfWeek) + 1);
    }

    // 计算总销售额
    BigDecimal total = dailySums.values().stream()
        .reduce(BigDecimal.ZERO, BigDecimal::add);

    // 计算全局占比
    Map<Integer, BigDecimal> ratios = new HashMap<>();
    if (total.compareTo(BigDecimal.ZERO) > 0) {
      for (int i = 1; i <= 7; i++) {
        ratios.put(i, dailySums.get(i).divide(total, 4, RoundingMode.HALF_UP));
      }
    } else {
      BigDecimal defaultRatio = new BigDecimal("0.1429");
      for (int i = 1; i <= 7; i++) {
        ratios.put(i, defaultRatio);
      }
    }

    log.info("全局每日占比:");
    for (int i = 1; i <= 7; i++) {
      DayOfWeek dow = DayOfWeek.of(i);
      log.info(" {}: {}%", dow, ratios.get(i).multiply(new BigDecimal(100)));
    }

    return ratios;
  }

  // 拆分到单品预测
  private List<ForecastDailyResultVO> splitToProductForecasts(
      List<HistoryDailySalesVO> historicalSales, Map<LocalDate, BigDecimal> dailyTotals,
      LocalDate forecastStartDate, List<ForecastYearWeekSettingDO> weekConfigs,
      List<ForecastInfluenceDO> forecastInfluences, Integer temperatureCorrection,
      List<ForecastHolidayDO> festivalPeriods) {
    log.info("忽略节日的全天总量拆分到具体单品的预测...");

    // 1. 按周分组历史数据（周键 - 周内第几天 - 商品 - 占全天总量占比）
    Map<String, Map<DayOfWeek, Map<String, BigDecimal>>> weeklyProductRatios =
        calculateWeeklyProductRatios(historicalSales, weekConfigs);

    // 2. 为预测范围内的每一天生成预测
    List<ForecastDailyResultVO> results = new ArrayList<>();
    for (Map.Entry<LocalDate, BigDecimal> entry : dailyTotals.entrySet()) {
      LocalDate date = entry.getKey();
      BigDecimal dailyTotal = entry.getValue();

      ForecastDailyResultVO result = new ForecastDailyResultVO(date);
      result.setTotalQuantity(dailyTotal);

      // 获取上周相同星期几的单品占比
      Map<String, BigDecimal> productRatios = getPreviousWeekRatios(date, weeklyProductRatios,
          historicalSales, forecastStartDate);

      if (!productRatios.isEmpty()) {
        if (temperatureCorrection != null && temperatureCorrection != 0){
          // 根据天气进一步调整全天各单品占比
          Map<String, BigDecimal> weatherCoefficients = historySalesDataService.calculateWeatherCoefficients(
              historicalSales.stream().filter(x -> x.getDate().isBefore(forecastStartDate)).filter(x -> x.getDate().isAfter(forecastStartDate.minusYears(1))).collect(
                  Collectors.toList()), festivalPeriods);
          adjustDailyProductRatios(date, forecastInfluences, productRatios, weatherCoefficients);
        }

        for (Map.Entry<String, BigDecimal> ratioEntry : productRatios.entrySet()) {
          String productId = ratioEntry.getKey();
          BigDecimal ratio = ratioEntry.getValue();
          BigDecimal productQty = dailyTotal.multiply(ratio).setScale(2, RoundingMode.HALF_UP);
          result.getProductForecast().put(productId, productQty);

          log.info("单天单品量 {} - {}: {} * {} = {}", date, productId, dailyTotal, ratio,
              productQty);
        }
      } else {
        log.error("  警告: 没有可用的单品占比数据 - " + date);
      }

      results.add(result);
    }

    return results;
  }

  // 调整全天各商品占比
  public static void adjustDailyProductRatios(LocalDate date, List<ForecastInfluenceDO> forecastInfluences,
      Map<String, BigDecimal> productRatios, Map<String, BigDecimal> weatherCoefficients) {

    // 获取当前日期和上周相同星期的温度 用于计算当前温度变化量
    BigDecimal currentDateTemp = forecastInfluences.stream()
        .filter(x -> x.getInfluenceDate().equals(date)).map(
            ForecastInfluenceDO::getTemp).findFirst().orElse(null);
    BigDecimal lastWeekDateTemp = forecastInfluences.stream()
        .filter(x -> x.getInfluenceDate().equals(date.minusDays(7))).map(
            ForecastInfluenceDO::getTemp).findFirst().orElse(null);
    // 若当前温度不存在或上周温度不存在，则占比系数不变
    if (currentDateTemp == null || lastWeekDateTemp == null){
      return;
    }

    BigDecimal tempDiff = currentDateTemp.subtract(lastWeekDateTemp);

    // 步骤1：应用天气系数并计算调整后总和
    BigDecimal adjustedTotal = BigDecimal.ZERO;
    for (Map.Entry<String, BigDecimal> entry : productRatios.entrySet()) {
      String productCode = entry.getKey();
      // 调整前占比
      BigDecimal originalRatio = entry.getValue();
      // 单品影响系数
      BigDecimal coefficient = weatherCoefficients.getOrDefault(productCode, BigDecimal.ZERO);
      // exp(单品影响系数 * 温度变化量)
      BigDecimal expRatio = BigDecimal.valueOf(Math.exp(coefficient.multiply(tempDiff).doubleValue()))
          .setScale(4, RoundingMode.HALF_UP);
      // 调整后占比 = 调整前占比 * exp(单品影响系数 * 温度变化量)
      BigDecimal adjustedRatio = originalRatio.multiply(expRatio);
      entry.setValue(adjustedRatio);
      adjustedTotal = adjustedTotal.add(adjustedRatio);
    }

    // 步骤2：归一化处理（确保总和=1）
    // 检查调整后总和是否为0（避免除零异常）
    if (adjustedTotal.compareTo(BigDecimal.ZERO) == 0) {
      throw new IllegalStateException("调整后比例总和为0，无法归一化");
    }

    // 重新遍历并计算归一化比例
    for (Map.Entry<String, BigDecimal> entry : productRatios.entrySet()) {
      BigDecimal normalizedRatio = entry.getValue()
          .divide(adjustedTotal, 4, RoundingMode.HALF_UP); // 保留10位小数
      entry.setValue(normalizedRatio);
    }
  }

  // 按周分组计算每日单品占比
  private static Map<String, Map<DayOfWeek, Map<String, BigDecimal>>> calculateWeeklyProductRatios(
      List<HistoryDailySalesVO> sales, List<ForecastYearWeekSettingDO> weekConfigs) {
    // 按自定义周分组
    Map<String, List<HistoryDailySalesVO>> salesByWeek = sales.stream()
        .collect(Collectors.groupingBy(sale ->
            calculateWeekNumber(sale.getDate(), weekConfigs)
        ));

    // 计算每周内每日单品占比
    Map<String, Map<DayOfWeek, Map<String, BigDecimal>>> weeklyRatios = new HashMap<>();
    for (Map.Entry<String, List<HistoryDailySalesVO>> entry : salesByWeek.entrySet()) {
      String weekKey = entry.getKey();
      List<HistoryDailySalesVO> weekSales = entry.getValue();

      // 计算本周每日单品销售额
      Map<DayOfWeek, Map<String, BigDecimal>> dailyProductTotals = new HashMap<>();
      Map<DayOfWeek, BigDecimal> dailyTotals = new EnumMap<>(DayOfWeek.class);

      for (HistoryDailySalesVO sale : weekSales) {
        DayOfWeek dayOfWeek = sale.getDate().getDayOfWeek();
        BigDecimal dayTotal = sale.getTotalQuantity();

        // 初始化数据结构
        dailyProductTotals.computeIfAbsent(dayOfWeek, k -> new HashMap<>());
        dailyTotals.put(dayOfWeek,
            dailyTotals.getOrDefault(dayOfWeek, BigDecimal.ZERO).add(dayTotal));

        // 累加单品销售额
        for (Map.Entry<String, BigDecimal> productEntry : sale.getProductSales().entrySet()) {
          String productId = productEntry.getKey();
          BigDecimal qty = productEntry.getValue();

          dailyProductTotals.get(dayOfWeek).merge(
              productId, qty, BigDecimal::add
          );
        }
      }

      // 计算每日单品占比
      Map<DayOfWeek, Map<String, BigDecimal>> dailyRatios = new EnumMap<>(DayOfWeek.class);
      for (DayOfWeek day : dailyProductTotals.keySet()) {
        BigDecimal dayTotal = dailyTotals.get(day);
        Map<String, BigDecimal> ratios = new HashMap<>();

        if (dayTotal.compareTo(BigDecimal.ZERO) > 0) {
          for (Map.Entry<String, BigDecimal> productEntry :
              dailyProductTotals.get(day).entrySet()) {

            String productId = productEntry.getKey();
            BigDecimal ratio = productEntry.getValue()
                .divide(dayTotal, 4, RoundingMode.HALF_UP);
            ratios.put(productId, ratio);
          }
        }
        dailyRatios.put(day, ratios);
      }

      weeklyRatios.put(weekKey, dailyRatios);
    }

    return weeklyRatios;
  }

  // 获取上周相同星期几的单品占比
  private Map<String, BigDecimal> getPreviousWeekRatios(LocalDate currentDate,
      Map<String, Map<DayOfWeek, Map<String, BigDecimal>>> weeklyProductRatios,
      List<HistoryDailySalesVO> historicalSales, LocalDate forecastStartDate) {

    DayOfWeek targetDayOfWeek = currentDate.getDayOfWeek();

    // 从weeklyProductRatios筛选最近一组完整7天的销售数据
    // 由于预测数据本身是后一周取前一周，而预测的第一周取的就是最近7天完整数据，所以目前整个预测周期的具体星期几的单品占比均为同一系数
    Map<DayOfWeek, Map<String, BigDecimal>> weekRatios = weeklyProductRatios.entrySet().stream()
        .filter(entry -> entry.getValue().size() == 7).max(Comparator.comparing(entry -> {
          String[] parts = entry.getKey().split("-");
          return new WeekKey(Integer.parseInt(parts[0]), Integer.parseInt(parts[1]));
        }))
        .map(Map.Entry::getValue)
        .orElse(new HashMap<>());
    if (weekRatios.containsKey(targetDayOfWeek)) {
      return weekRatios.get(targetDayOfWeek);
    }

    // 后备方案：计算预测范围前的最近7天内，相同星期几的当天各单品占比总量比例
    log.warn("{} 未找到上周数据，使用最近7天相同星期几的数据: {}", currentDate, targetDayOfWeek);
    return calculateRecentProductRatiosByWeekday(historicalSales, forecastStartDate,
        targetDayOfWeek);
  }

  // 后备方案：计算预测范围前的最近7天内，相同星期几的当天各单品占比总量比例
  private Map<String, BigDecimal> calculateRecentProductRatiosByWeekday(
      List<HistoryDailySalesVO> sales, LocalDate forecastStartDate, DayOfWeek targetDayOfWeek) {

    // 过滤出预测开始日期前的数据
    HistoryDailySalesVO hisSaleData = sales.stream()
        .filter(s -> s.getDate().isBefore(forecastStartDate))
        .filter(s -> s.getDate().getDayOfWeek() == targetDayOfWeek)
        .max(Comparator.comparing(HistoryDailySalesVO::getDate)).orElse(null);

    if (hisSaleData == null) {
      return Collections.emptyMap();
    }

    // 计算单品占比
    Map<String, BigDecimal> ratios = new HashMap<>();
    if (hisSaleData.getTotalQuantity().compareTo(BigDecimal.ZERO) > 0) {
      for (Map.Entry<String, BigDecimal> entry : hisSaleData.getProductSales().entrySet()) {
        BigDecimal ratio = entry.getValue()
            .divide(hisSaleData.getTotalQuantity(), 4, RoundingMode.HALF_UP);
        ratios.put(entry.getKey(), ratio);
      }
    }

    return ratios;
  }

  // 修正节假日的影响量
  private List<ForecastDailyResultVO> adjustForFestivals(
      List<ForecastDailyResultVO> productForecasts, List<HistoryDailySalesVO> historicalSales,
      List<ForecastHolidayDO> festivalPeriods, LocalDate forecastStartDate, LocalDate forecastEndDate) {

    log.info("修正节假日影响量...");
    Map<LocalDate, ForecastDailyResultVO> forecastMap = productForecasts.stream()
        .collect(Collectors.toMap(ForecastDailyResultVO::getDate, Function.identity()));

    // 按节日名称分组处理
    Map<String, List<ForecastHolidayDO>> festivalsByType = festivalPeriods.stream()
        .collect(Collectors.groupingBy(ForecastHolidayDO::getHolidayName));

    // 按节日遍历处理，若预测范围内有多个节日，则按照先后顺序，依次处理
    for (Map.Entry<String, List<ForecastHolidayDO>> entry : festivalsByType.entrySet()) {
      // 获取该节日的历年放假时段
      List<ForecastHolidayDO> festivalList = entry.getValue();

      // 按照本轮预测时段，筛选节日截止日期晚于预测开始日期的节日（存在重叠），按照日期升序排序
      List<ForecastHolidayDO> currentFestivalList = festivalList.stream()
          .filter(f -> f.getHolidayStartDate().isBefore(forecastEndDate))
          .filter(f -> f.getHolidayEndDate().isAfter(forecastStartDate))
          .sorted(Comparator.comparing(ForecastHolidayDO::getHolidayEndDate))
          .toList();

      // 若本次预测范围内，不存在该节日，则无需修正节日影响量，跳过该节日的处理
      if (currentFestivalList.isEmpty()) {
        continue;
      }

      // 提取节日名
      String festivalName = entry.getKey();
      for (ForecastHolidayDO currentFestival : currentFestivalList) {
        // 查找最近一次过节的记录（不含当前处理的currentFestival）
        ForecastHolidayDO matchedHistoricalFestivalSetting = findMatchedHistoricalFestival(
            festivalList, currentFestival);

        // 节日类型分为年关五周和其他，特殊节日如中秋国庆8天假，若最近一年无该规则的假期，则继续取更早的假期历史数据做计算
        if (matchedHistoricalFestivalSetting != null) {
          if ("春节".equals(festivalName)) {
            adjustSpringFestival(forecastMap, historicalSales, currentFestival,
                matchedHistoricalFestivalSetting);
          } else {
            adjustRegularFestival(forecastMap, historicalSales, currentFestival,
                matchedHistoricalFestivalSetting);
          }
        } else {
          log.info("节日修正 处理{}年{}节日时，无法匹配历史节日趋势进行计算！",
              currentFestival.getHolidayYear(), currentFestival.getHolidayName());
        }
      }
    }

    return new ArrayList<>(forecastMap.values());
  }

  // 查找匹配的历史节日（节日名相同，且放假天数相同）
  private ForecastHolidayDO findMatchedHistoricalFestival(List<ForecastHolidayDO> festivalList,
      ForecastHolidayDO currentFestival) {

    long currentDuration = ChronoUnit.DAYS.between(currentFestival.getHolidayStartDate(),
        currentFestival.getHolidayEndDate());

    return festivalList.stream()
        .filter(f -> f.getHolidayYear() < currentFestival.getHolidayYear())
        .filter(f -> ChronoUnit.DAYS.between(f.getHolidayStartDate(), f.getHolidayEndDate())
            == currentDuration)
        .max(Comparator.comparing(ForecastHolidayDO::getHolidayStartDate))
        .orElse(null);
  }

  //region 普通节日逻辑

  // 普通节日修正逻辑
  private void adjustRegularFestival(Map<LocalDate, ForecastDailyResultVO> forecastMap,
      List<HistoryDailySalesVO> historicalSales, ForecastHolidayDO currentFestival,
      ForecastHolidayDO historicalFestival) {

    log.info("修正普通节日: {} (当前节日开始日期:{} 历史节日开始日期:{})", currentFestival.getHolidayName(),
        currentFestival.getHolidayStartDate(), historicalFestival.getHolidayStartDate());

    // 1. 计算历史节日各期基数
    FestivalRatiosVO historicalRatios = calculateHistoricalFestivalRatios(
        historicalSales, historicalFestival);

    // 2. 计算当前节日基数周数据
    FestivalBaseTotalsVO currentBaseTotals = calculateCurrentFestivalBaseTotals(historicalSales,
        forecastMap, currentFestival);

    // 3. 修正节前影响期
    adjustPreEffectPeriod(forecastMap, historicalRatios, currentBaseTotals,
        currentFestival, historicalFestival);

    // 4. 修正正节日期间
    adjustMainFestivalPeriod(forecastMap, historicalRatios, currentBaseTotals,
        currentFestival, historicalFestival);

    // 5. 修正节后影响期
    adjustPostEffectPeriod(forecastMap, historicalRatios, currentBaseTotals,
        currentFestival, historicalFestival);
  }

  // 计算历史节日各期基数
  private FestivalRatiosVO calculateHistoricalFestivalRatios(
      List<HistoryDailySalesVO> historicalSales, ForecastHolidayDO historicalFestival) {

    FestivalRatiosVO ratios = new FestivalRatiosVO();

    // 历史节日前一周（不含节前影响）
    LocalDate historicalPreWeekStart = historicalFestival.getHolidayStartDate()
        .minusDays(historicalFestival.getHolidayPreDay() + 7);
    LocalDate historicalPreWeekEnd = historicalFestival.getHolidayStartDate()
        .minusDays(historicalFestival.getHolidayPreDay() + 1);

    // 历史正节日基数周（包含节前影响）
    LocalDate historicalMainBaseStart = historicalFestival.getHolidayStartDate().minusDays(7);
    LocalDate historicalMainBaseEnd = historicalFestival.getHolidayStartDate().minusDays(1);

    // 合计不含节前影响的一周销售总额，以及含节前影响的一周销售总额，分别用于节前节后量预测和正节预测
    BigDecimal historicalPreWeekTotal = getTotalSalesInRange(historicalSales,
        historicalPreWeekStart, historicalPreWeekEnd);
    BigDecimal historicalMainBaseTotal = getTotalSalesInRange(historicalSales,
        historicalMainBaseStart, historicalMainBaseEnd);

    // 计算历史的节前影响范围的销售总额
    BigDecimal historicalPreEffectTotal = getTotalSalesInRange(historicalSales,
        historicalFestival.getHolidayStartDate().minusDays(historicalFestival.getHolidayPreDay()),
        historicalFestival.getHolidayStartDate().minusDays(1));

    // 计算历史的正节范围的销售总额
    BigDecimal historicalMainFestivalTotal = getTotalSalesInRange(historicalSales,
        historicalFestival.getHolidayStartDate(), historicalFestival.getHolidayEndDate());

    // 计算历史的节后影响范围的销售总额
    BigDecimal historicalPostEffectTotal = getTotalSalesInRange(historicalSales,
        historicalFestival.getHolidayEndDate().plusDays(1),
        historicalFestival.getHolidayEndDate().plusDays(historicalFestival.getHolidayPostDay()));

    // 计算各期系数
    ratios.setPreEffectRatio(calculateRatio(historicalPreEffectTotal, historicalPreWeekTotal));
    ratios.setMainFestivalRatio(
        calculateRatio(historicalMainFestivalTotal, historicalMainBaseTotal));
    ratios.setPostEffectRatio(calculateRatio(historicalPostEffectTotal, historicalPreWeekTotal));

    // 计算各期每日占比
    ratios.setPreEffectDailyRatios(calculateDailyRatiosInRange(historicalSales,
        historicalFestival.getHolidayStartDate().minusDays(historicalFestival.getHolidayPreDay()),
        historicalFestival.getHolidayStartDate().minusDays(1)));

    ratios.setMainFestivalDailyRatios(
        calculateDailyRatiosInRange(historicalSales, historicalFestival.getHolidayStartDate(),
            historicalFestival.getHolidayEndDate()));

    ratios.setPostEffectDailyRatios(calculateDailyRatiosInRange(historicalSales,
        historicalFestival.getHolidayEndDate().plusDays(1),
        historicalFestival.getHolidayEndDate().plusDays(historicalFestival.getHolidayPostDay())));

    return ratios;
  }

  // 计算当前节日基数周数据
  private FestivalBaseTotalsVO calculateCurrentFestivalBaseTotals(
      List<HistoryDailySalesVO> historicalSales,
      Map<LocalDate, ForecastDailyResultVO> forecastMap,
      ForecastHolidayDO currentFestival) {

    FestivalBaseTotalsVO totals = new FestivalBaseTotalsVO();

    // 当前节日前一周（不含节前影响）
    LocalDate currentPreWeekStart = currentFestival.getHolidayStartDate()
        .minusDays(currentFestival.getHolidayPreDay() + 7);
    LocalDate currentPreWeekEnd = currentFestival.getHolidayStartDate()
        .minusDays(currentFestival.getHolidayPreDay() + 1);

    // 当前正节日基数周（包含节前影响）
    LocalDate currentMainBaseStart = currentFestival.getHolidayStartDate().minusDays(6);
    LocalDate currentMainBaseEnd = currentFestival.getHolidayStartDate().minusDays(1);

    Map<LocalDate, HistoryDailySalesVO> hisSaleMap = historicalSales.stream()
        .collect(Collectors.toMap(HistoryDailySalesVO::getDate, Function.identity()));

    totals.setPreWeekTotal(
        getForecastTotalInRange(forecastMap, hisSaleMap, currentPreWeekStart, currentPreWeekEnd));
    totals.setMainBaseTotal(
        getForecastTotalInRange(forecastMap, hisSaleMap, currentMainBaseStart, currentMainBaseEnd));

    return totals;
  }

  // 修正节前影响期
  private void adjustPreEffectPeriod(Map<LocalDate, ForecastDailyResultVO> forecastMap,
      FestivalRatiosVO historicalRatios, FestivalBaseTotalsVO currentBaseTotals,
      ForecastHolidayDO currentFestival, ForecastHolidayDO historicalFestival) {

    // 计算当前时间段
    LocalDate currentStart = currentFestival.getHolidayStartDate()
        .minusDays(currentFestival.getHolidayPreDay());
    LocalDate currentEnd = currentFestival.getHolidayStartDate().minusDays(1);

    // 计算历史时间段
    LocalDate historicalStart = historicalFestival.getHolidayStartDate()
        .minusDays(historicalFestival.getHolidayPreDay());
    LocalDate historicalEnd = historicalFestival.getHolidayStartDate().minusDays(1);

    // 计算当前时间段总预测额
    BigDecimal currentTotal = currentBaseTotals.getPreWeekTotal()
        .multiply(historicalRatios.getPreEffectRatio());

    // 按历史占比拆分到每日
    Map<LocalDate, BigDecimal> dailyQtyMap = splitToDailyQty(currentStart, currentEnd,
        historicalStart, historicalEnd, historicalRatios.getPreEffectDailyRatios(), currentTotal);

    // 更新预测结果
    updateForecastMap(forecastMap, dailyQtyMap);
  }

  // 修正正节日期间
  private void adjustMainFestivalPeriod(Map<LocalDate, ForecastDailyResultVO> forecastMap,
      FestivalRatiosVO historicalRatios, FestivalBaseTotalsVO currentBaseTotals,
      ForecastHolidayDO currentFestival, ForecastHolidayDO historicalFestival) {

    // 计算当前时间段
    LocalDate currentStart = currentFestival.getHolidayStartDate();
    LocalDate currentEnd = currentFestival.getHolidayEndDate();

    // 计算历史时间段
    LocalDate historicalStart = historicalFestival.getHolidayStartDate();
    LocalDate historicalEnd = historicalFestival.getHolidayEndDate();

    // 计算当前时间段总预测额
    BigDecimal currentTotal = currentBaseTotals.getMainBaseTotal()
        .multiply(historicalRatios.getMainFestivalRatio());

    // 按历史占比拆分到每日
    Map<LocalDate, BigDecimal> dailyQty = splitToDailyQty(currentStart, currentEnd,
        historicalStart, historicalEnd, historicalRatios.getMainFestivalDailyRatios(),
        currentTotal);

    // 更新预测结果
    updateForecastMap(forecastMap, dailyQty);
  }

  // 修正节后影响期
  private void adjustPostEffectPeriod(Map<LocalDate, ForecastDailyResultVO> forecastMap,
      FestivalRatiosVO historicalRatios, FestivalBaseTotalsVO currentBaseTotals,
      ForecastHolidayDO currentFestival, ForecastHolidayDO historicalFestival) {

    // 计算当前时间段
    LocalDate currentStart = currentFestival.getHolidayEndDate().plusDays(1);
    LocalDate currentEnd = currentFestival.getHolidayEndDate()
        .plusDays(currentFestival.getHolidayPostDay());

    // 计算历史时间段
    LocalDate historicalStart = historicalFestival.getHolidayEndDate().plusDays(1);
    LocalDate historicalEnd = historicalFestival.getHolidayEndDate()
        .plusDays(historicalFestival.getHolidayPostDay());

    // 计算当前时间段总预测额
    BigDecimal currentTotal = currentBaseTotals.getPreWeekTotal()
        .multiply(historicalRatios.getPostEffectRatio());

    // 按历史占比拆分到每日
    Map<LocalDate, BigDecimal> dailyQty = splitToDailyQty(currentStart, currentEnd,
        historicalStart, historicalEnd, historicalRatios.getPostEffectDailyRatios(), currentTotal);

    // 更新预测结果
    updateForecastMap(forecastMap, dailyQty);
  }

  private void updateForecastMap(Map<LocalDate, ForecastDailyResultVO> forecastMap,
      Map<LocalDate, BigDecimal> dailyQty) {
    dailyQty.forEach((date, qty) -> {
      if (forecastMap.containsKey(date)) {
        ForecastDailyResultVO vo = forecastMap.get(date);
        vo.setTotalQuantity(qty);
        // 节日修正前的商品销售明细，即为最近同星期的非工作日的单品销售情况，此处将单品销量比上全天总量的系数，和节日修正总量相乘，即为按单品占比更新后的商品销售量
        BigDecimal dailyTotal = vo.getProductForecast().values().stream()
            .reduce(BigDecimal.ZERO, BigDecimal::add);
        if (dailyTotal.compareTo(BigDecimal.ZERO) == 0) {
          return;
        }
        vo.getProductForecast().forEach((product, value) -> vo.getProductForecast().put(
            product,
            value.divide(dailyTotal, 4, RoundingMode.HALF_UP).multiply(qty)
        ));
      }
    });
  }

  // 按历史占比拆分每日金额
  private Map<LocalDate, BigDecimal> splitToDailyQty(LocalDate currentStart,
      LocalDate currentEnd, LocalDate historicalStart, LocalDate historicalEnd,
      Map<LocalDate, BigDecimal> historicalRatios, BigDecimal totalQty) {

    Map<LocalDate, BigDecimal> qtyMap = new HashMap<>();
    List<LocalDate> currentDates = getDateRange(currentStart, currentEnd);
    List<LocalDate> historicalDates = getDateRange(historicalStart, historicalEnd);

    if (currentDates.size() != historicalDates.size()) {
      log.warn("节日天数不匹配: 当前 {} 天, 历史 {} 天", currentDates.size(),
          historicalDates.size());
      return qtyMap;
    }

    // 根据预测的日期在所属期间内属于第几天，查找历史节日中这一天的占比，将期间的总量拆分到天
    for (int i = 0; i < currentDates.size(); i++) {
      LocalDate currentDate = currentDates.get(i);
      LocalDate historicalDate = historicalDates.get(i);

      BigDecimal ratio = historicalRatios.getOrDefault(historicalDate, BigDecimal.ZERO);
      qtyMap.put(currentDate, totalQty.multiply(ratio));
    }

    return qtyMap;
  }

  // 计算日期范围内总销售额
  private BigDecimal getTotalSalesInRange(List<HistoryDailySalesVO> sales, LocalDate startDate,
      LocalDate endDate) {
    if (startDate == null || endDate == null || startDate.isAfter(endDate)) {
      return BigDecimal.ZERO;
    }

    return sales.stream()
        .filter(s -> !s.getDate().isBefore(startDate) && !s.getDate().isAfter(endDate))
        .map(HistoryDailySalesVO::getTotalQuantity)
        .reduce(BigDecimal.ZERO, BigDecimal::add);
  }

  // 计算预测范围内总销售额
  private BigDecimal getForecastTotalInRange(Map<LocalDate, ForecastDailyResultVO> forecastMap,
      Map<LocalDate, HistoryDailySalesVO> hisSaleMap,
      LocalDate start, LocalDate end) {
    if (start == null || end == null || start.isAfter(end)) {
      return BigDecimal.ZERO;
    }

    BigDecimal total = BigDecimal.ZERO;
    for (LocalDate date = start; !date.isAfter(end); date = date.plusDays(1)) {
      // 从预测数据或历史数据中获取基数周范围内每日的总量
      if (forecastMap.containsKey(date)) {
        total = total.add(forecastMap.get(date).getTotalQuantity());
      } else if (hisSaleMap.containsKey(date)) {
        total = total.add(hisSaleMap.get(date).getTotalQuantity());
      }
    }
    return total;
  }

  // 计算节日各个范围内的每日占比（节前、正节、节后）
  private Map<LocalDate, BigDecimal> calculateDailyRatiosInRange(List<HistoryDailySalesVO> sales,
      LocalDate start, LocalDate end) {

    Map<LocalDate, BigDecimal> dailyTotals = new HashMap<>();
    BigDecimal periodTotal = BigDecimal.ZERO;

    // 合计范围内的总额，同时将销售数据转为 日期 - 销量 的map
    for (HistoryDailySalesVO sale : sales) {
      LocalDate date = sale.getDate();
      if (date.isBefore(start) || date.isAfter(end)) {
        continue;
      }
      BigDecimal qty = sale.getTotalQuantity();
      dailyTotals.put(date, qty);
      periodTotal = periodTotal.add(qty);
    }

    // 计算每日占比
    Map<LocalDate, BigDecimal> ratios = new HashMap<>();
    BigDecimal finalPeriodTotal = periodTotal;
    dailyTotals.forEach((date, qty) -> {
      if (finalPeriodTotal.compareTo(BigDecimal.ZERO) != 0) {
        ratios.put(date, qty.divide(finalPeriodTotal, 4, RoundingMode.HALF_UP));
      } else {
        ratios.put(date, BigDecimal.ZERO);
      }
    });

    return ratios;
  }

  // endregion

  // region 完整改造的年关五周逻辑

  // 春节特殊处理
  private void adjustSpringFestival(Map<LocalDate, ForecastDailyResultVO> forecastMap,
      List<HistoryDailySalesVO> historicalSales, ForecastHolidayDO currentFestival,
      ForecastHolidayDO historicalFestival) {

    log.info("执行完整版年关五周逻辑...");

    // 1. 确定今年以及去年的春节日期（正月初一定为年关第三周的第一天）
    LocalDate currentSpringStart = getSpringStartDate(currentFestival);
    LocalDate historicalSpringStart = getSpringStartDate(historicalFestival);

    // 2. 确定年关五周核心范围（第三周第一天是正月初一）
    LocalDate currentFestivalStart = currentSpringStart.minusWeeks(2);
    LocalDate currentFestivalEnd = currentSpringStart.plusWeeks(2).plusDays(6);
    LocalDate historicalFestivalStart = historicalSpringStart.minusWeeks(2);
    LocalDate historicalFestivalEnd = historicalSpringStart.plusWeeks(2).plusDays(6);

    // 3. 创建扩展分组（前后各扩展8周，备用）
    int expandWeeks = 8;
    LocalDate currentStart = currentFestivalStart.minusWeeks(expandWeeks);
    LocalDate currentEnd = currentFestivalEnd.plusWeeks(expandWeeks);
    LocalDate historicalStart = historicalFestivalStart.minusWeeks(expandWeeks);
    LocalDate historicalEnd = historicalFestivalEnd.plusWeeks(expandWeeks);

    // 4. 构建分组上下文
    LunarForecastContextVO context = new LunarForecastContextVO();
    context.setHistoricalFestivalStart(historicalFestivalStart);
    context.setHistoricalFestivalEnd(historicalFestivalEnd);
    context.setCurrentFestivalStart(currentFestivalStart);
    context.setCurrentFestivalEnd(currentFestivalEnd);

    // 5. 处理历史数据（扩展范围）
    processHistoricalLunarData(context, historicalSales, historicalStart, historicalEnd);

    // 6. 处理当前预测（扩展范围）
    processCurrentLunarForecast(context, forecastMap, currentStart, currentEnd);

    // 7. 寻找年关五周前的非节范围，无法映射去年非节时的基数组
    int baseGroupIndex = findBaseGroupIndex(context, currentFestivalStart,
        historicalFestivalStart, historicalFestivalEnd);
    if (baseGroupIndex == -1) {
      log.warn("未找到有效的基数组，无法进行年关预测");
    } else {
      // 7.1 计算距离和变化系数（年前部分）
      Map<Integer, BigDecimal> growthRatios = calculateGrowthRatios(
          context.getHistoricalGroups(), baseGroupIndex, historicalFestivalStart);

      // 7.2 应用变化系数预测年关五周前范围的非节数据
      applyGrowthRatios(context, growthRatios, baseGroupIndex, currentFestivalStart);
    }

    // 9. 根据年关五周前的数据，进行年关五周内的预测
    processFestivalWeeks(context);

    // 8. 根据年关五周内的数据，进行年关五周后的预测
    forecastAfterFestival(context, currentFestivalEnd,
        historicalFestivalStart, historicalFestivalEnd);

    // 10. 从非节的基数组开始处理，拆分所有组的总额到每日，并进一步拆分到每个单品（按周分组+组内第几天+历史单品占比）
    splitAllGroupsToDaily(forecastMap, context, baseGroupIndex);
  }

  // 年后预测逻辑（使用年关第五周作为基数）
  private void forecastAfterFestival(LunarForecastContextVO context,
      LocalDate currentFestivalEnd,
      LocalDate historicalFestivalStart,
      LocalDate historicalFestivalEnd) {

    List<LunarGroupVO> currentGroups = context.getCurrentGroups();
    List<LunarGroupVO> historicalGroups = context.getHistoricalGroups();

    // 1. 确定年关第五周（今年和去年）
    LunarGroupVO currentFifthWeek = findFifthWeekGroup(currentGroups, currentFestivalEnd);
    LunarGroupVO historicalFifthWeek = findFifthWeekGroup(historicalGroups, historicalFestivalEnd);

    if (currentFifthWeek == null || historicalFifthWeek == null) {
      log.error("未找到年关第五周数据，无法进行年后预测");
      return;
    }

    // 2. 确定预测终点组（今年年关结束后第一个所有日期在去年都不属于年关的组）
    int afterBaseGroupIndex = findAfterBaseGroupIndex(currentGroups, currentFestivalEnd,
        historicalFestivalStart, historicalFestivalEnd);

    if (afterBaseGroupIndex == -1) {
      log.info("未找到有效的年后终点组，跳过年后预测");
      return;
    }

    // 3. 计算去年从第五周到终点组的变化系数（连续环比）
    Map<Integer, BigDecimal> growthRatios = calculateAfterGrowthRatios(historicalGroups,
        historicalFifthWeek, afterBaseGroupIndex);

    // 4. 应用变化系数预测今年数据
    applyAfterGrowthRatios(currentGroups, currentFifthWeek,
        afterBaseGroupIndex, growthRatios);
  }

  // 查找年关第五周组
  private LunarGroupVO findFifthWeekGroup(List<LunarGroupVO> groups, LocalDate festivalEnd) {
    for (LunarGroupVO group : groups) {
      if (group.getEndDate().equals(festivalEnd)) {
        return group;
      }
    }
    return null;
  }

  // 寻找年后终点组索引
  private int findAfterBaseGroupIndex(List<LunarGroupVO> currentGroups,
      LocalDate currentFestivalEnd,
      LocalDate historicalFestivalStart,
      LocalDate historicalFestivalEnd) {

    // 从年关结束后开始查找
    for (int i = 0; i < currentGroups.size(); i++) {
      LunarGroupVO group = currentGroups.get(i);

      // 跳过年关内的组
      if (group.getStartDate().isBefore(currentFestivalEnd.plusDays(1))) {
        continue;
      }

      // 检查该组所有日期在去年是否都不在年关范围内
      boolean allOutside = true;
      for (LocalDate date = group.getStartDate(); !date.isAfter(group.getEndDate());
          date = date.plusDays(1)) {
        LocalDate lastYearDate = date.minusYears(1);
        if (isDateInRange(lastYearDate, historicalFestivalStart, historicalFestivalEnd)) {
          allOutside = false;
          break;
        }
      }

      if (allOutside) {
        return i;
      }
    }
    return -1;
  }


  // 处理年关五周内预测（核心逻辑）
  private void processFestivalWeeks(LunarForecastContextVO context) {

    // 1. 计算去年年关五周总量
    BigDecimal historicalFestivalTotal = calculateHistoricalFestivalTotal(context);

    // 2. 预测今年年关五周总量
    BigDecimal currentFestivalTotal = predictCurrentFestivalTotal(context, historicalFestivalTotal);

    // 3. 拆分到每周
    Map<Integer, BigDecimal> weeklyTotals = splitToWeekly(context, historicalFestivalTotal,
        currentFestivalTotal);

    // 4. 更新当前预测中的年关五周组总量
    updateFestivalGroupTotals(context, weeklyTotals);
  }

  // 计算去年年关五周总量
  private BigDecimal calculateHistoricalFestivalTotal(LunarForecastContextVO context) {
    BigDecimal total = BigDecimal.ZERO;

    // 确定年关五周在分组中的索引范围
    int startIndex = -1;
    int endIndex = -1;

    for (int i = 0; i < context.getHistoricalGroups().size(); i++) {
      LunarGroupVO group = context.getHistoricalGroups().get(i);
      if (isGroupInRange(group, context.getHistoricalFestivalStart(),
          context.getHistoricalFestivalEnd())) {
        if (startIndex == -1) {
          startIndex = i;
        }
        endIndex = i;
        total = total.add(group.getTotalQty());
      }
    }

    context.setFestivalGroupStartIndex(startIndex);
    context.setFestivalGroupEndIndex(endIndex);

    return total;
  }

  // 预测今年年关五周总量
  private BigDecimal predictCurrentFestivalTotal(LunarForecastContextVO context,
      BigDecimal historicalFestivalTotal) {

    // 1. 找到去年年关五周前最后一组
    LunarGroupVO historicalLastPreGroup = null;
    for (int i = context.getFestivalGroupStartIndex() - 1; i >= 0; i--) {
      if (!isGroupInRange(context.getHistoricalGroups().get(i),
          context.getHistoricalFestivalStart(), context.getHistoricalFestivalEnd())) {
        historicalLastPreGroup = context.getHistoricalGroups().get(i);
        break;
      }
    }

    // 无法获取去年的年关五周前最后一周数据（年关五周基数周），直接使用去年总量作为今年总量
    if (historicalLastPreGroup == null) {
      return historicalFestivalTotal;
    }

    // 2. 找到对应的今年组
    int currentLastPreGroupIndex = context.getFestivalGroupStartIndex() - 1;
    if (currentLastPreGroupIndex < 0 || currentLastPreGroupIndex >= context.getCurrentGroups()
        .size()) {
      // 索引越界，直接使用去年总量作为今年总量
      return historicalFestivalTotal;
    }

    // 今年年关五周前最后一周数据（年关五周基数周）
    LunarGroupVO currentLastPreGroup = context.getCurrentGroups().get(currentLastPreGroupIndex);

    // 3. 计算增长比率，使用去年年关五周总量比上年关前最后一周
    BigDecimal growthRatio = BigDecimal.ONE;
    if (historicalLastPreGroup.getTotalQty().compareTo(BigDecimal.ZERO) != 0) {
      growthRatio = historicalFestivalTotal.divide(
          historicalLastPreGroup.getTotalQty(), 4, RoundingMode.HALF_UP);
    }

    // 4. 应用增长比率，基于今年的年关五周前的基数周，计算年关五周总量
    return currentLastPreGroup.getTotalQty().multiply(growthRatio);
  }

  // 拆分到每周
  private Map<Integer, BigDecimal> splitToWeekly(LunarForecastContextVO context,
      BigDecimal historicalFestivalTotal, BigDecimal currentFestivalTotal) {

    Map<Integer, BigDecimal> weeklyTotals = new HashMap<>();

    // 计算去年每周占比
    Map<Integer, BigDecimal> weeklyRatios = new HashMap<>();
    for (int i = context.getFestivalGroupStartIndex(); i <= context.getFestivalGroupEndIndex();
        i++) {
      BigDecimal ratio = context.getHistoricalGroups().get(i).getTotalQty()
          .divide(historicalFestivalTotal, 6, RoundingMode.HALF_UP);
      weeklyRatios.put(i, ratio);
    }

    // 应用占比到今年
    for (int i = context.getFestivalGroupStartIndex(); i <= context.getFestivalGroupEndIndex();
        i++) {
      BigDecimal ratio = weeklyRatios.get(i);
      weeklyTotals.put(i, currentFestivalTotal.multiply(ratio));
    }

    return weeklyTotals;
  }

  // 更新年关五周组总量
  private void updateFestivalGroupTotals(LunarForecastContextVO context,
      Map<Integer, BigDecimal> weeklyTotals) {

    for (Map.Entry<Integer, BigDecimal> entry : weeklyTotals.entrySet()) {
      int index = entry.getKey();
      if (index >= 0 && index < context.getCurrentGroups().size()) {
        context.getCurrentGroups().get(index).setTotalQty(entry.getValue());
      }
    }
  }

  // 判断分组是否在指定范围内
  private boolean isGroupInRange(LunarGroupVO group, LocalDate startDate, LocalDate endDate) {
    if (group == null || startDate == null || endDate == null) {
      return false;
    }

    // 分组开始日期在范围内或之后
    boolean startInRange = !group.getStartDate().isBefore(startDate);
    // 分组结束日期在范围内或之前
    boolean endInRange = !group.getEndDate().isAfter(endDate);

    return startInRange && endInRange;
  }

  // 获取春节开始日期（农历正月初一对应的阳历日期）
  private LocalDate getSpringStartDate(ForecastHolidayDO festival) {
    return new ChineseDate(
        Math.toIntExact(festival.getHolidayYear()), 1, 1, false).getGregorianDate()
        .toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
  }

  // 寻找基数组索引（精确版）
  private int findBaseGroupIndex(LunarForecastContextVO context, LocalDate currentFestivalStart,
      LocalDate historicalFestivalStart, LocalDate historicalFestivalEnd) {

    // 只关注年关五周前的组
    List<LunarGroupVO> currentGroups = context.getCurrentGroups();

    // 从后往前找（靠近年关五周的方向）
    for (int i = currentGroups.size() - 1; i >= 0; i--) {
      LunarGroupVO currentGroup = currentGroups.get(i);

      // 若今年的某组数据，截止日期属于或晚于年关五周，则继续往前寻找，直到范围锁定年关五周前
      if (!currentGroup.getEndDate().isBefore(currentFestivalStart)) {
        continue;
      }

      // 检查该组所有日期在去年是否都不在年关范围内
      boolean allOutside = true;
      for (LocalDate date = currentGroup.getStartDate(); !date.isAfter(currentGroup.getEndDate());
          date = date.plusDays(1)) {

        LocalDate lastYearDate = date.minusYears(1);
        if (isDateInRange(lastYearDate, historicalFestivalStart, historicalFestivalEnd)) {
          allOutside = false;
          break;
        }
      }

      // 返回满足条件的组索引
      if (allOutside) {
        log.info("年关部分，找到年关五周前普通周范围的基数组: {} - {}", currentGroup.getStartDate(),
            currentGroup.getEndDate());
        return i;
      }
    }

    return -1;
  }

  // 判断日期是否在范围内
  private boolean isDateInRange(LocalDate date, LocalDate start, LocalDate end) {
    return !date.isBefore(start) && !date.isAfter(end);
  }

  // 计算变化系数
  private Map<Integer, BigDecimal> calculateGrowthRatios(List<LunarGroupVO> historicalGroups,
      int baseGroupIndex, LocalDate historicalFestivalStart) {

    Map<Integer, BigDecimal> ratios = new HashMap<>();

    // 确定年关五周前的最后一组
    int lastPreFestivalGroupIndex = -1;
    for (int i = 0; i < historicalGroups.size(); i++) {
      if (historicalGroups.get(i).getEndDate().isBefore(historicalFestivalStart)) {
        lastPreFestivalGroupIndex = i;
      } else {
        break;
      }
    }

    if (lastPreFestivalGroupIndex < baseGroupIndex) {
      log.warn("基数组在年关五周前最后一组之后，无法计算变化系数");
      return ratios;
    }

    // 计算从基数组到年关五周前最后一组的变化系数
    for (int i = baseGroupIndex + 1; i <= lastPreFestivalGroupIndex; i++) {
      LunarGroupVO currentGroup = historicalGroups.get(i);
      LunarGroupVO prevGroup = historicalGroups.get(i - 1);

      BigDecimal ratio = calculateRatio(currentGroup.getTotalQty(), prevGroup.getTotalQty());
      ratios.put(i, ratio);
    }

    return ratios;
  }

  // 应用变化系数预测（精确版）
  private void applyGrowthRatios(LunarForecastContextVO context,
      Map<Integer, BigDecimal> growthRatios, int baseGroupIndex, LocalDate currentFestivalStart) {

    // 只处理年关五周前的组
    LunarGroupVO baseGroup = context.getCurrentGroups().get(baseGroupIndex);
    BigDecimal currentQty = baseGroup.getTotalQty();

    // 确定年关五周前的最后一组
    int lastPreFestivalGroupIndex = -1;
    for (int i = 0; i < context.getCurrentGroups().size(); i++) {
      if (context.getCurrentGroups().get(i).getEndDate().isBefore(currentFestivalStart)) {
        lastPreFestivalGroupIndex = i;
      } else {
        break;
      }
    }

    // 应用变化系数
    for (int i = baseGroupIndex + 1; i <= lastPreFestivalGroupIndex; i++) {
      if (growthRatios.containsKey(i)) {
        currentQty = currentQty.multiply(growthRatios.get(i));
        context.getCurrentGroups().get(i).setTotalQty(currentQty);
      }
    }
  }

  // 计算年后变化系数（从第五周到终点组）
  private Map<Integer, BigDecimal> calculateAfterGrowthRatios(List<LunarGroupVO> historicalGroups,
      LunarGroupVO historicalFifthWeek, int afterBaseGroupIndex) {

    Map<Integer, BigDecimal> ratios = new HashMap<>();

    // 1. 找到去年第五周在组列表中的索引
    int fifthWeekIndex = historicalGroups.indexOf(historicalFifthWeek);
    if (fifthWeekIndex == -1) {
      return ratios;
    }

    // 2. 计算从第五周后到终点组的连续环比
    for (int i = fifthWeekIndex + 1; i <= afterBaseGroupIndex; i++) {
      LunarGroupVO prevGroup = historicalGroups.get(i - 1);
      LunarGroupVO currentGroup = historicalGroups.get(i);

      BigDecimal ratio = currentGroup.getTotalQty()
          .divide(prevGroup.getTotalQty(), 4, RoundingMode.HALF_UP);
      ratios.put(i, ratio);
    }

    return ratios;
  }

  // 应用年后变化系数预测
  private void applyAfterGrowthRatios(List<LunarGroupVO> currentGroups,
      LunarGroupVO currentFifthWeek,
      int afterBaseGroupIndex,
      Map<Integer, BigDecimal> growthRatios) {

    // 1. 找到今年第五周在组列表中的索引
    int fifthWeekIndex = currentGroups.indexOf(currentFifthWeek);
    if (fifthWeekIndex == -1) {
      return;
    }

    // 2. 从第五周后开始应用环比系数
    BigDecimal currentQty = currentFifthWeek.getTotalQty();

    for (int i = fifthWeekIndex + 1; i <= afterBaseGroupIndex; i++) {
      if (growthRatios.containsKey(i)) {
        currentQty = currentQty.multiply(growthRatios.get(i));
        currentGroups.get(i).setTotalQty(currentQty);
      }
    }
  }

  // 处理历史数据（扩展范围）
  private void processHistoricalLunarData(LunarForecastContextVO context,
      List<HistoryDailySalesVO> historicalSales, LocalDate startDate, LocalDate endDate) {

    context.setHistoricalGroups(createLunarGroups(historicalSales, startDate, endDate, true));
  }

  // 处理当前预测（扩展范围）
  private void processCurrentLunarForecast(LunarForecastContextVO context,
      Map<LocalDate, ForecastDailyResultVO> forecastMap, LocalDate startDate, LocalDate endDate) {

    context.setCurrentGroups(createLunarGroups(null, startDate, endDate, false));
    calculateCurrentGroupTotals(context, forecastMap);
  }

  // 创建周分组，从最早扩展周的第一天开始，7天一组（历史数据创建详细的记录，预测数据仅建立结构，后面填数）
  private List<LunarGroupVO> createLunarGroups(List<HistoryDailySalesVO> salesData,
      LocalDate startDate, LocalDate endDate, boolean isHistorical) {

    List<LunarGroupVO> groups = new ArrayList<>();
    LocalDate groupStart = startDate;

    while (!groupStart.isAfter(endDate)) {
      LunarGroupVO group = new LunarGroupVO();
      group.setStartDate(groupStart);
      group.setEndDate(groupStart.plusDays(6));

      if (isHistorical) {
        // 将历史销售数据按7天一组存储
        populateHistoricalGroupData(group, salesData);
      } else {
        // 初始化今年7天的组
        group.setTotalQty(BigDecimal.ZERO);
        group.setDailyQty(new HashMap<>());
        group.setDailyProductRatios(new HashMap<>());
      }

      groups.add(group);
      groupStart = groupStart.plusDays(7);
    }

    return groups;
  }

  // 填充历史组数据（包含商品信息）
  private void populateHistoricalGroupData(LunarGroupVO group,
      List<HistoryDailySalesVO> historicalSales) {

    group.setTotalQty(BigDecimal.ZERO);
    group.setDailyQty(new HashMap<>());
    group.setDailyProductRatios(new HashMap<>());

    for (HistoryDailySalesVO sale : historicalSales) {
      LocalDate date = sale.getDate();
      if (!date.isBefore(group.getStartDate()) && !date.isAfter(group.getEndDate())) {
        BigDecimal qty = sale.getTotalQuantity();
        group.setTotalQty(group.getTotalQty().add(qty));
        group.getDailyQty().put(date, qty);

        // 计算并存储商品占比
        Map<String, BigDecimal> productRatios = new HashMap<>();
        BigDecimal total = sale.getTotalQuantity();
        if (total.compareTo(BigDecimal.ZERO) > 0) {
          for (Map.Entry<String, BigDecimal> entry : sale.getProductSales().entrySet()) {
            BigDecimal ratio = entry.getValue().divide(total, 4, RoundingMode.HALF_UP);
            productRatios.put(entry.getKey(), ratio);
          }
        } else {
          for (Map.Entry<String, BigDecimal> entry : sale.getProductSales().entrySet()) {
            productRatios.put(entry.getKey(), BigDecimal.ZERO);
          }
        }
        group.getDailyProductRatios().put(date, productRatios);
      }
    }
  }

  // 计算当前组总额（基于现有预测）
  private void calculateCurrentGroupTotals(LunarForecastContextVO context,
      Map<LocalDate, ForecastDailyResultVO> forecastMap) {

    for (LunarGroupVO group : context.getCurrentGroups()) {
      group.setTotalQty(BigDecimal.ZERO);
      group.setDailyQty(new HashMap<>());

      for (LocalDate date = group.getStartDate(); !date.isAfter(group.getEndDate());
          date = date.plusDays(1)) {

        if (forecastMap.containsKey(date)) {
          BigDecimal qty = forecastMap.get(date).getTotalQuantity();
          group.setTotalQty(group.getTotalQty().add(qty));
          group.getDailyQty().put(date, qty);
        }
      }
    }
  }

  // 拆分所有组到每日（按周分组+组内第几天，并非按星期几对应）
  private void splitAllGroupsToDaily(Map<LocalDate, ForecastDailyResultVO> forecastMap,
      LunarForecastContextVO context, int baseGroupIndex) {

    for (int i = baseGroupIndex + 1; i < context.getCurrentGroups().size(); i++) {
      LunarGroupVO currentGroup = context.getCurrentGroups().get(i);
      LunarGroupVO historicalGroup = context.getHistoricalGroups().get(i);

      // 仅处理有历史数据的组
      if (historicalGroup.getTotalQty().compareTo(BigDecimal.ZERO) > 0) {
        splitGroupToDaily(forecastMap, currentGroup, historicalGroup);
      }
    }
  }

  // 拆分单个组到每日（使用日期序号匹配）
  private void splitGroupToDaily(Map<LocalDate, ForecastDailyResultVO> forecastMap,
      LunarGroupVO currentGroup,
      LunarGroupVO historicalGroup) {

    // 1. 计算历史组内每日占比（按日期顺序序号）
    Map<Integer, BigDecimal> historicalDateRatios = calculateDailyRatios(historicalGroup);
    int totalDays = historicalDateRatios.size(); // 历史组总天数

    // 2. 拆分当前组总额
    int dayIndex = 0; // 当前组内的日期序号
    for (LocalDate date = currentGroup.getStartDate(); !date.isAfter(currentGroup.getEndDate());
        date = date.plusDays(1), dayIndex++) {

      // 计算历史组中对应序号的占比（循环使用）
      int historicalIndex = dayIndex % totalDays;
      BigDecimal ratio = historicalDateRatios.getOrDefault(
          historicalIndex,
          BigDecimal.ONE.divide(new BigDecimal(totalDays), 4, RoundingMode.HALF_UP)
      );

      // 计算当日预测值
      BigDecimal dailyQty = currentGroup.getTotalQty().multiply(ratio);

      // 更新预测结果
      if (forecastMap.containsKey(date)) {
        ForecastDailyResultVO vo = forecastMap.get(date);
        vo.setTotalQuantity(dailyQty);

        // 3. 拆分商品预测（传递当前日期序号）
        splitProductForecast(vo, historicalGroup, historicalIndex, dailyQty);
      }
    }
  }

  // 拆分商品预测（使用日期序号）
  private void splitProductForecast(ForecastDailyResultVO vo, LunarGroupVO historicalGroup,
      Integer historicalIndex, BigDecimal dailyQty) {

    // 1. 获取历史组按日期排序后的商品占比列表
    List<Map<String, BigDecimal>> sortedProductRatios = historicalGroup.getDailyProductRatios()
        .entrySet()
        .stream().sorted(Map.Entry.comparingByKey()).map(Map.Entry::getValue).toList();

    // 2. 检查索引是否有效
    if (historicalIndex < 0 || historicalIndex >= sortedProductRatios.size()
        || sortedProductRatios.get(historicalIndex) == null || sortedProductRatios.get(
        historicalIndex).isEmpty()) {
      log.warn("{} - {} 范围内，仅获取到{}条数据", historicalGroup.getStartDate(),
          historicalGroup.getEndDate(), sortedProductRatios.size());
      return;
    }

    // 3. 获取对应索引的商品占比
    Map<String, BigDecimal> productRatios = sortedProductRatios.get(historicalIndex);

    // 4. 准备新的商品预测结果
    Map<String, BigDecimal> newProductForecast = new HashMap<>();

    // 5. 应用商品占比计算预测金额
    for (Map.Entry<String, BigDecimal> entry : productRatios.entrySet()) {
      String productId = entry.getKey();
      BigDecimal ratio = entry.getValue();
      BigDecimal productQty = dailyQty.multiply(ratio);
      newProductForecast.put(productId, productQty);
    }

    // 6. 更新商品预测
    vo.setProductForecast(newProductForecast);
  }

  // 计算每日占比（按日期顺序序号）
  private Map<Integer, BigDecimal> calculateDailyRatios(LunarGroupVO group) {
    Map<Integer, BigDecimal> ratios = new HashMap<>();
    BigDecimal groupTotal = group.getDailyQty().values().stream()
        .reduce(BigDecimal.ZERO, BigDecimal::add);

    if (groupTotal.compareTo(BigDecimal.ZERO) > 0) {
      // 按日期排序并获取有序列表
      List<Map.Entry<LocalDate, BigDecimal>> sortedEntries = group.getDailyQty().entrySet()
          .stream()
          .sorted(Map.Entry.comparingByKey())
          .toList();

      // 按顺序计算每日占比（序号从0开始,0-6）
      for (int i = 0; i < sortedEntries.size(); i++) {
        BigDecimal ratio = sortedEntries.get(i).getValue()
            .divide(groupTotal, 4, RoundingMode.HALF_UP);
        ratios.put(i, ratio);
      }
    }
    return ratios;
  }

  // endregion

  // 计算比率（避免除零）
  private BigDecimal calculateRatio(BigDecimal dividend, BigDecimal divisor) {
    return divisor.compareTo(BigDecimal.ZERO) != 0 ?
        dividend.divide(divisor, 4, RoundingMode.HALF_UP) :
        BigDecimal.ZERO;
  }


  // 获取日期范围
  private List<LocalDate> getDateRange(LocalDate start, LocalDate end) {
    List<LocalDate> dates = new ArrayList<>();
    for (LocalDate date = start; !date.isAfter(end); date = date.plusDays(1)) {
      dates.add(date);
    }
    return dates;
  }

  @Override
  public List<ForecastDailyProductSalesDto> getDailyProductSalesList(
      String beginDateStr, String endDateStr,List<String> productCodeList) {
    LocalDate beginDate = LocalDate.parse(beginDateStr, DateTimeFormatter.ofPattern(FORMAT_YEAR_MONTH_DAY));
    LocalDate endDate = LocalDate.parse(endDateStr, DateTimeFormatter.ofPattern(FORMAT_YEAR_MONTH_DAY));

    LambdaQueryWrapper<ForecastDailyProductTotalDO> queryWrapper = new LambdaQueryWrapper<>();
    queryWrapper.between(ForecastDailyProductTotalDO::getForecastDate, beginDate, endDate)
        .orderByAsc(ForecastDailyProductTotalDO::getForecastDate)
        .orderByAsc(ForecastDailyProductTotalDO::getItemCode);

    if (CollUtil.isNotEmpty(productCodeList)) {
      queryWrapper.in(ForecastDailyProductTotalDO::getItemCode, productCodeList);
    }

    List<ForecastDailyProductTotalDO> forecastDailyProductTotalDOList = forecastDailyProductTotalMapper.selectList(
        queryWrapper);
    return BeanUtil.copyToList(forecastDailyProductTotalDOList, ForecastDailyProductSalesDto.class);
  }

}