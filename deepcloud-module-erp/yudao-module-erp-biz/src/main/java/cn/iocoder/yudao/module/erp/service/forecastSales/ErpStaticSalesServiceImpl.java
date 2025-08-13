package cn.iocoder.yudao.module.erp.service.forecastSales;

import cn.hutool.core.util.StrUtil;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.erp.controller.admin.forecastSales.vo.staticSales.*;
import cn.iocoder.yudao.module.erp.dal.mysql.forecastSales.ErpForecastSalesMapper;
import com.alibaba.nacos.common.utils.StringUtils;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.jetbrains.annotations.NotNull;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

/**
 * ERP 销售模型预测 Service 实现类
 *
 * @author zone peng
 */

@Service
@Validated
@Slf4j
public class ErpStaticSalesServiceImpl implements ErpStaticSalesService {
    @Resource
    private ErpForecastSalesMapper erpForecastSalesMapper;

    @Override
    public List<ErpShopOrItemRespVO> getShopList() {
        return erpForecastSalesMapper.selectShopList();
    }

    @Override
    public List<ErpShopOrItemRespVO> getItemList() {
        return erpForecastSalesMapper.selectItemList();
    }

    @Override
    public PageResult<ErpForecastHisShopItemRespVO> getHisSalesDataListPage(ErpForecastHisShopItemReqVO reqVO) {
        // 维度类型不存在时,或未选择按门店和商品展示的类型时,返回空数据列表
        if (reqVO.getSamePeriodType() == null || reqVO.getSamePeriodType().isEmpty() ||
                (!reqVO.getQueryByShopFlag() && !reqVO.getQueryByItemFlag())) {
            List<ErpForecastHisShopItemRespVO> forecastHisShopItemList = new ArrayList<>();
            return new PageResult<>(forecastHisShopItemList, 0L);
        }

        IPage<ErpForecastHisShopItemRespVO> iPage = getHisSalesData(reqVO);
        List<ErpForecastHisShopItemRespVO> records = iPage.getRecords();

        // 若需要展示按日期统计的占比数据，则将返回数据进一步处理
        records = processSalesData(reqVO, records);
        return new PageResult<>(records, (long) records.size());
    }

    private IPage<ErpForecastHisShopItemRespVO> getHisSalesData(ErpForecastHisShopItemReqVO reqVO) {
        // 实际销售
        if ("小票销售".equals(reqVO.getSamePeriodType())) {
            // 判断是否存在自定义间隔（周、月等），汇总一段时间的进行展示
            if (StringUtils.isNotBlank(reqVO.getIntervalType()) && !"日".equals(reqVO.getIntervalType())) {
                if ("周".equals(reqVO.getIntervalType())) {
                    // 按查询标识符，判断门店商品的汇总维度
                    if (reqVO.getQueryByShopFlag() || reqVO.getQueryByItemFlag()) {
                        return erpForecastSalesMapper.selectWeekActualGroupByShopOrItemListPageByReqVO(new Page<>(reqVO.getPageNo(), reqVO.getPageSize()), reqVO);
                    }
                    throw new IllegalArgumentException("请选择按商品或按门店汇总");
                }

                throw new IllegalArgumentException(StrUtil.format("分组维度({}) 不正确", reqVO.getIntervalType()));
            }

            // 按查询标识符，判断门店商品的汇总维度
            if (reqVO.getQueryByShopFlag() || reqVO.getQueryByItemFlag()) {
                return erpForecastSalesMapper.selectActualGroupByShopOrItemListPageByReqVO(new Page<>(reqVO.getPageNo(), reqVO.getPageSize()), reqVO);
            }

            // 按门店商品查询
            return erpForecastSalesMapper.selectActualListPageByReqVO(new Page<>(reqVO.getPageNo(), reqVO.getPageSize()), reqVO);
        }

        // 昨日库存和早配、早配、午配、晚上库存、应计销售
        // 判断是否存在自定义间隔（周、月等），汇总一段时间的进行展示
        if (StringUtils.isNotBlank(reqVO.getIntervalType()) && !"日".equals(reqVO.getIntervalType())) {
            if ("周".equals(reqVO.getIntervalType())) {
                // 按查询标识符，判断门店商品的汇总维度
                if (reqVO.getQueryByShopFlag() || reqVO.getQueryByItemFlag()) {
                    return erpForecastSalesMapper.selectWeekAccruedGroupByShopOrItemListPageByReqVO(new Page<>(reqVO.getPageNo(), reqVO.getPageSize()), reqVO);
                }
                throw new IllegalArgumentException("请选择按商品或按门店汇总");
            }

            throw new IllegalArgumentException(StrUtil.format("分组维度({}) 不正确", reqVO.getIntervalType()));
        }

        // 按查询标识符，判断门店商品的汇总维度
        if (reqVO.getQueryByShopFlag() || reqVO.getQueryByItemFlag()) {
            return erpForecastSalesMapper.selectAccruedGroupByShopOrItemListPageByReqVO(new Page<>(reqVO.getPageNo(), reqVO.getPageSize()), reqVO);
        }

        // 按门店商品查询
        return erpForecastSalesMapper.selectAccruedListPageByReqVO(new Page<>(reqVO.getPageNo(), reqVO.getPageSize()), reqVO);
    }

    // 构建基础vo
    private ErpForecastHisShopItemRespVO buildBaseVO(ErpForecastHisShopItemRespVO source, String type) {
        ErpForecastHisShopItemRespVO vo = new ErpForecastHisShopItemRespVO();
        vo.setSaleDate(source.getSaleDate());
        vo.setItemCode(source.getItemCode());
        vo.setItemName(source.getItemName());
        vo.setSaleWeekDay(source.getSaleWeekDay());
        vo.setSamePeriodType(type);
        return vo;
    }

    @Override
    public List<ErpForecastHisShopItemRespVO> getSamePeriodSalesList(ErpForecastHisShopItemReqVO reqVO) {
        // 根据传入的日期范围、以及选定展示的星期几、是否存在配送或酱料等筛选条件，按指定类型汇总后展示
        // 实际销售 -- 仅包含实际打票的销售数据
        List<ErpForecastHisShopItemRespVO> actualSalesDataList = erpForecastSalesMapper.selectActualSamePeriodSalesItemListPageByReqVO(reqVO);

        // 应计销售 -- 早配（含昨日库存）、早配（不含昨日库存）、午配、今日库存
        List<ErpForecastHisShopItemRespVO> accruedSalesDataList = erpForecastSalesMapper.selectAccruedSamePeriodSalesItemListPageByReqVO(reqVO);

        // 处理实际销售数据
        List<ErpForecastHisShopItemRespVO> actualProcessed = actualSalesDataList.stream()
                .map(actual -> {
                    ErpForecastHisShopItemRespVO vo = buildBaseVO(actual, "小票销售");
                    vo.setSaleQty(actual.getSaleQty());
                    return vo;
                }).toList();

        // 处理应计销售以及相关数据
        List<ErpForecastHisShopItemRespVO> accruedProcessed = new ArrayList<>();

        Map<String, Function<ErpForecastHisShopItemRespVO, BigDecimal>> fieldExtractors = new LinkedHashMap<>();
        fieldExtractors.put("昨日库存和早配", ErpForecastHisShopItemRespVO::getDeliveryMorningAndYesInv);
        fieldExtractors.put("早配", ErpForecastHisShopItemRespVO::getDeliveryMorning);
        fieldExtractors.put("午配", ErpForecastHisShopItemRespVO::getDeliveryNoon);
        fieldExtractors.put("晚上库存", ErpForecastHisShopItemRespVO::getInventoryToday);
        fieldExtractors.put("应计销售", ErpForecastHisShopItemRespVO::getSaleQty);

        for (ErpForecastHisShopItemRespVO accrued : accruedSalesDataList) {
            for (Map.Entry<String, Function<ErpForecastHisShopItemRespVO, BigDecimal>> entry : fieldExtractors.entrySet()) {
                BigDecimal quantity = entry.getValue().apply(accrued);
                if (quantity != null && quantity.compareTo(BigDecimal.ZERO) > 0) {
                    ErpForecastHisShopItemRespVO vo = buildBaseVO(accrued, entry.getKey());
                    vo.setSaleQty(quantity);
                    accruedProcessed.add(vo);
                }
            }
        }

        List<ErpForecastHisShopItemRespVO> mergedList = new ArrayList<>(actualProcessed.size() + accruedProcessed.size());
        mergedList.addAll(actualProcessed);
        mergedList.addAll(accruedProcessed);

        // 若传入了指定维度的类型，则返回数据筛选展示
        if (reqVO.getSamePeriodTypeList() != null && !reqVO.getSamePeriodTypeList().isEmpty()) {

            List<String> allowedTypeList = reqVO.getSamePeriodTypeList();

            // 预备提升查询效率，转为set结构进行后续匹配
            Set<String> allowedTypes = new HashSet<>(allowedTypeList);

            // 筛选符合条件的记录
            mergedList = mergedList.stream().filter(vo -> allowedTypes.contains(vo.getSamePeriodType()))
                    .collect(Collectors.toList());
        }

        // 若需要展示按日期和类型统计的占比数据，则将返回数据进一步处理
        mergedList = processSalesData(reqVO, mergedList);

        // 定义同期维度类型的固定顺序：昨日库存和早配、早配、午配、晚上库存等
        List<String> samePeriodTypeList = Arrays.asList("昨日库存和早配", "早配", "午配", "晚上库存", "应计销售", "小票销售");

        // 转换为 Map 加快查找
        Map<String, Integer> samePeriodTypeMap = IntStream.range(0, samePeriodTypeList.size()).boxed()
                .collect(Collectors.toMap(samePeriodTypeList::get, i -> i));

        mergedList.sort(Comparator.comparing(ErpForecastHisShopItemRespVO::getSaleDate)
                .thenComparing(ErpForecastHisShopItemRespVO::getItemCode)
                .thenComparing(vo -> samePeriodTypeMap.getOrDefault(vo.getSamePeriodType(), Integer.MAX_VALUE)));

        return mergedList;
    }

    @Override
    public List<ErpDistributeAndSalesRespVO> getDistributeAndSalesList(ErpForecastHisShopItemReqVO reqVO) {

        List<ErpDistributeAndSalesRespVO> distributeAndSalesList = erpForecastSalesMapper.selectDistributeAndSalesListByReqVO(reqVO);

        // 若展示维度是量为单位，则四舍五入精度按2位小数来计算，否则取整
        int scale = "量".equals(reqVO.getUnitType()) ? 2 : 0;

        distributeAndSalesList.forEach(distributeAndSalesRespVO -> {
            distributeAndSalesRespVO.setInventoryYesterday(roundIfNotNull(distributeAndSalesRespVO.getInventoryYesterday(), scale));
            distributeAndSalesRespVO.setDistributeExcludeOrderToday(roundIfNotNull(distributeAndSalesRespVO.getDistributeExcludeOrderToday(), scale));
            distributeAndSalesRespVO.setInventoryToday(roundIfNotNull(distributeAndSalesRespVO.getInventoryToday(), scale));
            distributeAndSalesRespVO.setAbsSale(roundIfNotNull(distributeAndSalesRespVO.getAbsSale(), scale));
            distributeAndSalesRespVO.setActualSale(roundIfNotNull(distributeAndSalesRespVO.getActualSale(), scale));
            distributeAndSalesRespVO.setOfflineSale(roundIfNotNull(distributeAndSalesRespVO.getOfflineSale(), scale));
            distributeAndSalesRespVO.setAbsActualDiff(roundIfNotNull(distributeAndSalesRespVO.getAbsActualDiff(), scale));
            distributeAndSalesRespVO.setOnlineSale(roundIfNotNull(distributeAndSalesRespVO.getOnlineSale(), scale));
        });
        return distributeAndSalesList;
    }

    private BigDecimal roundIfNotNull(BigDecimal value, int scale) {
        return value != null ? value.setScale(scale, RoundingMode.HALF_UP) : null;
    }

    @Override
    public List<ErpForecastHisShopItemRespVO> queryTimeSales(ErpForecastHisShopItemReqVO reqVO) {

        List<ErpForecastHisShopItemRespVO> timeSales = erpForecastSalesMapper.getTimeSales(reqVO);

        // 按占比展示时，根据分组计算各时段占比全天比例，并直接返回
        if ("列占比".equals(reqVO.getPercentType())){
            // 根据条件创建分组键
            Function<ErpForecastHisShopItemRespVO, String> groupingKey = getTimeSalesGroup(timeSales);

            // 按分组键分组并计算每组的 销售量 总和
            Map<String, BigDecimal> groupSums = timeSales.stream()
                    .collect(Collectors.groupingBy(groupingKey, Collectors.reducing(
                            BigDecimal.ZERO, ErpForecastHisShopItemRespVO::getSaleAllDay, BigDecimal::add)));

            // 更新每条数据的 销售量 字段为 销售量 / 组内 销售量 总和
            timeSales.forEach(obj -> {
                String key = groupingKey.apply(obj);
                BigDecimal groupSum = groupSums.get(key);
                if (groupSum.compareTo(BigDecimal.ZERO) != 0) {
                    obj.setSaleQty(obj.getSaleQty().divide(groupSum, 2, RoundingMode.HALF_UP));
                }
            });
            return timeSales;
        }

        // 按金额展示时，遍历各时点数据，将原始数据按指定位数进行四舍五入取整
        if ("金额".equals(reqVO.getUnitType())){
            timeSales.forEach(distributeAndSalesRespVO -> distributeAndSalesRespVO.setSaleQty(distributeAndSalesRespVO.getSaleQty().setScale(0, RoundingMode.HALF_UP)));
            return timeSales;
        }

        // 默认按量展示，保留两位小数
        timeSales.forEach(distributeAndSalesRespVO -> distributeAndSalesRespVO.setSaleQty(distributeAndSalesRespVO.getSaleQty().setScale(2, RoundingMode.HALF_UP)));
        return timeSales;
    }

    @NotNull
    private static Function<ErpForecastHisShopItemRespVO, String> getTimeSalesGroup(List<ErpForecastHisShopItemRespVO> timeSales) {
        // 检查是否存在日期、门店和商品信息
        boolean hasDate = timeSales.stream().anyMatch(obj -> obj.getSaleDate() != null);
        boolean hasShop = timeSales.stream().anyMatch(obj -> obj.getShopCode() != null);
        boolean hasItem = timeSales.stream().anyMatch(obj -> obj.getItemCode() != null);

        Function<ErpForecastHisShopItemRespVO, String> groupingKey;
        if (hasDate && hasShop && hasItem) {
            groupingKey = obj -> obj.getSaleDate() + "-" + obj.getShopCode() + "-" + obj.getItemCode();
        } else if (hasDate && hasItem) {
            groupingKey = obj -> obj.getSaleDate() + "-" + obj.getItemCode();
        } else {
            throw new IllegalArgumentException("Invalid data: Missing date, shop, or item information.");
        }
        return groupingKey;
    }

    // 处理入口 -- 无需统计占比时，展示原始数据四舍五入的结果；统计占比按占比小数展示
    private List<ErpForecastHisShopItemRespVO> processSalesData(@NotNull ErpForecastHisShopItemReqVO reqVO, List<ErpForecastHisShopItemRespVO> originalData) {
        // 无需统计占比时，四舍五入结果后直接返回
        if (StringUtils.isEmpty(reqVO.getPercentType())) {
            for (ErpForecastHisShopItemRespVO vo : originalData) {
                if (vo.getSaleQty() != null) {
                    // 四舍五入到指定小数位
                    BigDecimal rounded = vo.getSaleQty().setScale(0, RoundingMode.HALF_UP);
                    vo.setSaleQty(rounded);
                }
            }
            return originalData;
        }

        // 按行展示横向变化趋势系数时，无需任何处理直接返回
        if ("行占比".equals(reqVO.getPercentType())){
            originalData.sort(Comparator.comparing(ErpForecastHisShopItemRespVO::getSaleDate).reversed());

            boolean useShop = originalData.get(0).getShopCode() != null && !originalData.get(0).getShopCode().isEmpty();

            Map<LocalDate, List<ErpForecastHisShopItemRespVO>> groupedByDate = originalData.stream()
                    .collect(Collectors.groupingBy(ErpForecastHisShopItemRespVO::getSaleDate, TreeMap::new, Collectors.toList()));

            NavigableSet<LocalDate> datesAsc = new TreeSet<>(groupedByDate.keySet());

            for (ErpForecastHisShopItemRespVO current : originalData) {
                LocalDate currentDate = current.getSaleDate();
                LocalDate prevDate = datesAsc.lower(currentDate);
                if (prevDate == null) {
                    current.setSaleQty(BigDecimal.ONE);
                    continue;
                }
                List<ErpForecastHisShopItemRespVO> prevDateRecords = groupedByDate.get(prevDate);

                Optional<ErpForecastHisShopItemRespVO> matched = prevDateRecords.stream()
                        .filter(r -> useShop ? r.getShopCode().equals(current.getShopCode()) : r.getItemCode().equals(current.getItemCode()))
                        .findFirst();

                if (matched.isPresent()) {
                    BigDecimal prevQuantity = matched.get().getSaleQty();
                    if (prevQuantity != null && prevQuantity.compareTo(BigDecimal.ZERO) != 0) {
                        // 计算增长比，使用除法时设置精度和舍入模式
                        BigDecimal ratio = current.getSaleQty()
                                .divide(prevQuantity, 3, RoundingMode.HALF_UP);
                        current.setSaleQty(ratio);
                    } else {
                        current.setSaleQty(BigDecimal.ONE);
                    }
                } else {
                    current.setSaleQty(BigDecimal.ONE);
                }
            }
            return originalData.stream().sorted(Comparator.comparing(ErpForecastHisShopItemRespVO::getSaleDate)
                            .thenComparing(
                                    ErpForecastHisShopItemRespVO::getShopCode,
                                    Comparator.nullsLast(Comparator.naturalOrder())
                            )
                            .thenComparing(
                                    ErpForecastHisShopItemRespVO::getItemCode,
                                    Comparator.nullsLast(Comparator.naturalOrder())
                            ))
                    .collect(Collectors.toList());
        }

        // 按行展示横向变化趋势系数时，无需任何处理直接返回
        if ("列占比".equals(reqVO.getPercentType())){
            return originalData.stream()
                    // 按日期和type动态分组（type为空时仅按日期）
                    .collect(Collectors.groupingBy(
                            vo -> new AbstractMap.SimpleEntry<>(vo.getSaleDate(), vo.getSamePeriodType()),
                            Collectors.toList()
                    ))
                    .entrySet().stream()
                    // 处理每个分组
                    .flatMap(entry -> {
                        List<ErpForecastHisShopItemRespVO> groupData = entry.getValue();
                        // 计算当前分组总销量
                        BigDecimal groupTotal = groupData.stream()
                                .map(ErpForecastHisShopItemRespVO::getSaleQty)
                                .filter(Objects::nonNull)
                                .reduce(BigDecimal.ZERO, BigDecimal::add);

                        return processGroupData(groupData, groupTotal);
                    })
                    // 排序规则保持不变
                    .sorted(Comparator.comparing(ErpForecastHisShopItemRespVO::getSaleDate)
                            .thenComparing(
                                    ErpForecastHisShopItemRespVO::getShopCode,
                                    Comparator.nullsLast(Comparator.naturalOrder())
                            )
                            .thenComparing(
                                    ErpForecastHisShopItemRespVO::getItemCode,
                                    Comparator.nullsLast(Comparator.naturalOrder())
                            ))
                    .collect(Collectors.toList());
        }

        // 默认 直接返回
        return originalData;
    }

    /**
     * 处理单个分组数据（日期-type组合组或纯日期组）
     */
    private Stream<ErpForecastHisShopItemRespVO> processGroupData(@NotNull List<ErpForecastHisShopItemRespVO> groupData, BigDecimal groupTotal) {
        return groupData.stream().map(record -> {
            ErpForecastHisShopItemRespVO result = new ErpForecastHisShopItemRespVO();
            // 保留所有原始字段
            result.setSaleDate(record.getSaleDate());
            result.setSaleWeekDay(record.getSaleWeekDay());
            result.setShopCode(record.getShopCode());
            result.setShopName(record.getShopName());
            result.setItemCode(record.getItemCode());
            result.setItemName(record.getItemName());
            result.setItemPrice(record.getItemPrice());
            result.setIntervalTitle(record.getIntervalTitle());
            result.setSamePeriodType(record.getSamePeriodType());

            // 计算百分比（占比×100）
            if (groupTotal.compareTo(BigDecimal.ZERO) != 0) {
                BigDecimal percentage = record.getSaleQty()
                        .divide(groupTotal, 3, RoundingMode.HALF_UP);
                result.setSaleQty(percentage);
            } else {
                result.setSaleQty(BigDecimal.ZERO);
            }

            return result;
        });
    }
}
