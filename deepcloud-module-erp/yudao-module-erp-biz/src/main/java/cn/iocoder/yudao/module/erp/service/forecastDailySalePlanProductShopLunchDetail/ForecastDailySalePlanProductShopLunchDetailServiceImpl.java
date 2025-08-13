package cn.iocoder.yudao.module.erp.service.forecastDailySalePlanProductShopLunchDetail;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.erp.enums.ErrorCodeConstants.FORECAST_DAILY_SALE_PLAN_PRODUCT_SHOP_LUNCH_DETAIL_NOT_EXISTS;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.module.erp.controller.admin.forecastDailySalePlanProductShopDetail.vo.ForecastDailySalePlanProductShopDetailRespVO;
import cn.iocoder.yudao.module.erp.controller.admin.forecastDailySalePlanProductShopLunchDetail.vo.ForecastDailySalePlanProductShopLunchDetailPageReqVO;
import cn.iocoder.yudao.module.erp.controller.admin.forecastDailySalePlanProductShopLunchDetail.vo.ForecastDailySalePlanProductShopLunchDetailSaveReqVO;
import cn.iocoder.yudao.module.erp.controller.admin.forecastSales.vo.staticSales.ErpForecastHisShopItemRespVO;
import cn.iocoder.yudao.module.erp.dal.dataobject.forecastDailySalePlanProductShopLunchDetail.ForecastDailySalePlanProductShopLunchDetailDO;
import cn.iocoder.yudao.module.erp.dal.mysql.forecastDailySalePlanProductShopLunchDetail.ForecastDailySalePlanProductShopLunchDetailMapper;
import cn.iocoder.yudao.module.erp.service.forecastDailySalePlanProductShopDetail.ForecastDailySalePlanProductShopDetailService;
import cn.iocoder.yudao.module.erp.service.historySalesData.HistorySalesDataService;
import cn.iocoder.yudao.module.pss.api.productinfo.ProductInfoApi;
import cn.iocoder.yudao.module.pss.api.productinfo.dto.ProductInfoDto;
import jakarta.annotation.Resource;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

/**
 * ERP 预测模型-每日各商品各门店午配计划记录 Service 实现类
 *
 * @author zong peng
 */
@Service
@Validated
@Slf4j
public class ForecastDailySalePlanProductShopLunchDetailServiceImpl implements ForecastDailySalePlanProductShopLunchDetailService {

    @Resource
    private ForecastDailySalePlanProductShopLunchDetailMapper forecastDailySalePlanProductShopLunchDetailMapper;
    @Resource
    private ProductInfoApi productInfoApi;
    @Resource
    private ForecastDailySalePlanProductShopDetailService forecastDailySalePlanProductShopDetailService;
    @Resource
    private HistorySalesDataService historySalesDataService;

    public void lunchDistributeNew(LocalDate businessDate) {
        // 1. 查询主表数据 - 待明确主表形式
        ShopItemLunchDistribute main = new ShopItemLunchDistribute("", 1, LocalDate.now(),
            LocalDate.now(), LocalDate.now(), BigDecimal.ZERO, LocalDateTime.now());

        // 2. 查询明细数据
        List<ForecastDailySalePlanProductShopLunchDetailDO> details = new ArrayList<>();

        // 3. 查询排除门店 - 待更新
        List<ExceptShopDistribute> exceptShops = new ArrayList<>();

        // 4. 初始化商品汇总集合 - 记录各商品的可分配量和实际配送量
        List<LunchDistributeSummary> summaries = new ArrayList<>();

        // 5. 查询门店商品分配数据
        List<ForecastDailySalePlanProductShopDetailRespVO> shopItemDis =
            forecastDailySalePlanProductShopDetailService.getDailySalePlanProductShopDetailBySaleDate(
                businessDate);

        // 6. 获取历史销售数据
        List<LocalDate> hisDates = Arrays.asList(main.hisDate1(), main.hisDate2(), main.hisDate3());
        List<ErpForecastHisShopItemRespVO> sales = historySalesDataService.getChSaleForPercent(
            hisDates, businessDate
        );

        // 7. 获取当日销售数据
        List<ErpForecastHisShopItemRespVO> currentSale = historySalesDataService.getChSaleForPercent(
            Collections.singletonList(businessDate), businessDate
        );

        // 8. 获取午配库存 - 待更新
        List<LunchInventoryDetail> stockList = new ArrayList<>();

        // 9. 获取下午订货数据 - 待更新
        List<LunchBookDetail> bookData = new ArrayList<>();

        // 10. 获取所有门店商品的全天总销售计划的信息
        List<ForecastDailySalePlanProductShopDetailRespVO> items = shopItemDis.stream()
            .collect(Collectors.groupingBy(ForecastDailySalePlanProductShopDetailRespVO::getProductCode))
            .entrySet().stream()
            .map(e -> e.getValue().get(0))
            .toList();

        // 11. 获取商品配置
        List<ProductInfoDto> disConfig = productInfoApi.getProductInfoList().getCheckedData();

        // 12. 计算商品参与午配计划的总量（扣除订货和预留）
        for (ForecastDailySalePlanProductShopDetailRespVO item : items) {
            Optional<LunchInventoryDetail> stockOpt = stockList.stream()
                .filter(s -> s.itemCode().equals(item.getProductCode()))
                .findFirst();

            // 计算去除订货和门店预留量之后的商品可分配总库存
            BigDecimal sumQty = stockOpt.map(stock -> {
                BigDecimal bookQty = bookData.stream()
                    .filter(b -> b.itemCode().equals(item.getProductCode()))
                    .map(LunchBookDetail::quantity)
                    .reduce(BigDecimal.ZERO, BigDecimal::add);
                return stock.inventoryQty()
                    .subtract(stock.reservedQty())
                    .subtract(bookQty);
            }).orElse(BigDecimal.ZERO);

            summaries.add(new LunchDistributeSummary(item.getProductCode(), item.getProductName()
                , sumQty.max(BigDecimal.ZERO), BigDecimal.ZERO));
        }

        // 13. 生成details数据
        for (ForecastDailySalePlanProductShopDetailRespVO dis : shopItemDis) {
            Optional<ForecastDailySalePlanProductShopLunchDetailDO> existingDetail = details.stream()
                .filter(d -> d.getShopCode().equals(dis.getShopCode()) &&
                    d.getProductCode().equals(dis.getProductCode()))
                .findFirst();

            ForecastDailySalePlanProductShopLunchDetailDO row = existingDetail.orElseGet(() ->
                new ForecastDailySalePlanProductShopLunchDetailDO().setShopCode(dis.getShopCode())
                    .setShopName(dis.getShopName()).setProductCode(dis.getProductCode())
                    .setProductName(dis.getProductName()));

            if (existingDetail.isEmpty()) {
                details.add(row);
            }

            // 获取销售数据
            Optional<ErpForecastHisShopItemRespVO> saleOpt = currentSale.stream()
                .filter(s -> s.getShopCode().equals(dis.getShopCode()) &&
                    s.getItemCode().equals(dis.getProductCode()))
                .findFirst();

            // 计算实际早配数据
            BigDecimal actualMorningDis = saleOpt.map(sale ->
                sale.getDeliveryMorning()
                    .subtract(sale.getOrderAtMorning())
                    .add(sale.getInventoryYesterday())
                    .multiply(sale.getItemPrice())
            ).orElse(BigDecimal.ZERO).max(BigDecimal.ZERO);

            // 计算历史销售占比
            List<ErpForecastHisShopItemRespVO> tempSales = sales.stream()
                .filter(s -> s.getShopCode().equals(dis.getShopCode()) &&
                    s.getItemCode().equals(dis.getProductCode()) &&
                    s.getSaleAllDay().compareTo(BigDecimal.ZERO) > 0)
                .toList();

            BigDecimal avgPercentAt11 = tempSales.isEmpty() ? BigDecimal.ZERO :
                tempSales.stream()
                    .map(s -> s.getSaleQty11().divide(s.getSaleAllDay(), 4, RoundingMode.HALF_UP))
                    .reduce(BigDecimal.ZERO, BigDecimal::add)
                    .divide(BigDecimal.valueOf(tempSales.size()), 4, RoundingMode.HALF_UP);

            BigDecimal avgPercentAfter14 = tempSales.isEmpty() ? BigDecimal.ZERO :
                tempSales.stream()
                    .map(s -> s.getSaleAllDay().subtract(s.getSaleQty14())
                        .divide(s.getSaleAllDay(), 10, RoundingMode.HALF_UP))
                    .reduce(BigDecimal.ZERO, BigDecimal::add)
                    .divide(BigDecimal.valueOf(tempSales.size()), 10, RoundingMode.HALF_UP);

            // 更新row对象
            row.setFullDayAmount(dis.getProductShopConfirmPlan());
            row.setItemMinimumDistribute(
                disConfig.stream()
                    .filter(dc -> dc.getProductCode().equals(dis.getProductCode()))
                    .findFirst()
                    .map(ProductInfoDto::getDeliveryLeastWeight)
                    .orElse(BigDecimal.ZERO)
            );
            row.setActualAmountAt11(
                saleOpt.map(sale -> sale.getSaleQty11().multiply(sale.getItemPrice())).orElse(BigDecimal.ZERO)
            );
            row.setActualMorningDistribute(actualMorningDis);
            row.setAvgPercentAt11(avgPercentAt11);
            row.setAvgPercentAfter14(avgPercentAfter14);
            row.setPlanAmountAt11(dis.getProductShopConfirmPlan().multiply(avgPercentAt11));

            // 11点后计划销量
            if (row.logicOther(main.modulus())) {
                BigDecimal planAfter11 = dis.getProductShopConfirmPlan().multiply(avgPercentAfter14);
                if (planAfter11.compareTo(row.getItemMinimumDistribute()) < 0) {
                    planAfter11 = row.getItemMinimumDistribute();
                }
                row.setPlanAmountAfter11(planAfter11);
            } else {
                BigDecimal planAfter11 = dis.getProductShopConfirmPlan()
                    .add(row.getActualAmountAt11())
                    .subtract(row.getPlanAmountAt11().multiply(BigDecimal.valueOf(2)))
                    .max(BigDecimal.ZERO);
                row.setPlanAmountAfter11(planAfter11);
            }
        }

        // 14. 计算午配计划量 (按商品分组，逐个处理)
        Map<String, List<ForecastDailySalePlanProductShopLunchDetailDO>> detailGroups = details.stream()
            .collect(Collectors.groupingBy(ForecastDailySalePlanProductShopLunchDetailDO::getProductCode));

        for (List<ForecastDailySalePlanProductShopLunchDetailDO> group : detailGroups.values()) {
            if (group.isEmpty()) continue;

            String itemCode = group.get(0).getProductCode();

            BigDecimal sumAfter11 = group.stream()
                .map(ForecastDailySalePlanProductShopLunchDetailDO::getPlanAmountAfter11)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

            BigDecimal inventory = summaries.stream()
                .filter(i -> i.itemCode().equals(itemCode))
                .findFirst()
                .map(LunchDistributeSummary::inventoryQty)
                .orElse(BigDecimal.ZERO);

            BigDecimal zoomRate = sumAfter11.compareTo(BigDecimal.ZERO) == 0 ?
                BigDecimal.ONE :
                inventory.divide(sumAfter11, 10, RoundingMode.HALF_UP).add(BigDecimal.ONE);

            for (ForecastDailySalePlanProductShopLunchDetailDO row : group) {
                BigDecimal zoomAmountAfter11 = row.getPlanAmountAfter11().multiply(zoomRate);
                BigDecimal zoomFullDayAmount = zoomAmountAfter11.add(row.getActualAmountAt11());
                BigDecimal lunchDistributeAmount = row.logicOther(main.modulus()) ?
                    zoomAmountAfter11 :
                    zoomFullDayAmount.subtract(row.getActualMorningDistribute()).max(BigDecimal.ZERO);

                BigDecimal lunchDistributeUpper = row.getFullDayAmount()
                    .multiply(row.getAvgPercentAfter14())
                    .max(row.getItemMinimumDistribute());

                // 更新row
                row.setZoomAmountAfter11(zoomAmountAfter11);
                row.setZoomFullDayAmount(zoomFullDayAmount);
                row.setLunchDistributeAmount(lunchDistributeAmount);
                row.setLunchDistributeUpper(lunchDistributeUpper);
            }
        }

        // 15. 排除门店清零
        Set<String> exceptShopCodes = exceptShops.stream()
            .map(ExceptShopDistribute::shopCode)
            .collect(Collectors.toSet());

        details.stream()
            .filter(d -> exceptShopCodes.contains(d.getShopCode()))
            .forEach(row -> row.setLunchDistributeAmount(BigDecimal.ZERO));

        log.info("计算午配计划完毕，开始计算需求份数舍入最佳值");

        // 16. 计算实际需求量 (按商品分组处理)
        for (List<ForecastDailySalePlanProductShopLunchDetailDO> group : detailGroups.values()) {
            if (group.isEmpty()) continue;

            String itemCode = group.get(0).getProductCode();

            BigDecimal sum = group.stream()
                .map(ForecastDailySalePlanProductShopLunchDetailDO::getLunchDistributeAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

            BigDecimal inventory = summaries.stream()
                .filter(i -> i.itemCode().equals(itemCode))
                .findFirst()
                .map(LunchDistributeSummary::inventoryQty)
                .orElse(BigDecimal.ZERO);

            if (sum.compareTo(inventory.multiply(BigDecimal.valueOf(0.9))) >= 0) {
                // 缩放处理
                BigDecimal zoomRate = sum.compareTo(BigDecimal.ZERO) == 0 ?
                    BigDecimal.ONE :
                    inventory.divide(sum, 10, RoundingMode.HALF_UP);

                for (ForecastDailySalePlanProductShopLunchDetailDO row : group) {
                    BigDecimal zoomed = row.getLunchDistributeAmount().multiply(zoomRate)
                        .min(row.getLunchDistributeUpper());
                    row.setLunchDistributeZoom(zoomed);
                }

                // 二次缩放和份数计算
                BigDecimal newSum = group.stream()
                    .map(ForecastDailySalePlanProductShopLunchDetailDO::getLunchDistributeZoom)
                    .reduce(BigDecimal.ZERO, BigDecimal::add);

                if (inventory.compareTo(BigDecimal.ZERO) > 0) {
                    BigDecimal secondZoomRate = newSum.compareTo(BigDecimal.ZERO) == 0 ?
                        BigDecimal.ONE :
                        inventory.divide(newSum, 10, RoundingMode.HALF_UP);

                    // 更新缩放值
                    for (ForecastDailySalePlanProductShopLunchDetailDO row : group) {
                        BigDecimal scaled = row.getLunchDistributeZoom().multiply(secondZoomRate);
                        row.setLunchDistributeZoom(scaled);

                        // 计算份数
                        BigDecimal portionValue = scaled.divide(
                            row.getItemMinimumDistribute(), 10, RoundingMode.HALF_UP);
                        row.setItemPcsValue(portionValue);
                        row.setItemPcsCount(portionValue.setScale(0, RoundingMode.DOWN).intValue());
                    }

                    // 份数舍入处理
                    BigDecimal totalFraction = group.stream()
                        .map(row -> row.getItemPcsValue().remainder(BigDecimal.ONE))
                        .reduce(BigDecimal.ZERO, BigDecimal::add);

                    int portionsToAdd = totalFraction.setScale(0, RoundingMode.DOWN).intValue();

                    // 按小数部分降序排序
                    group.sort((a, b) ->
                        b.getItemPcsValue().remainder(BigDecimal.ONE)
                            .compareTo(a.getItemPcsValue().remainder(BigDecimal.ONE)));

                    for (ForecastDailySalePlanProductShopLunchDetailDO row : group) {
                        if (portionsToAdd <= 0) break;
                        row.setItemPcsCount(row.getItemPcsCount() + 1);
                        portionsToAdd--;
                    }
                } else {
                    // 库存为0的情况
                    for (ForecastDailySalePlanProductShopLunchDetailDO row : group) {
                        row.setLunchDistributeZoom(BigDecimal.ZERO);
                        row.setItemPcsValue(BigDecimal.ZERO);
                        row.setItemPcsCount(0);
                    }
                }
            } else {
                // 剩余量分配逻辑
                // 初始分配
                for (ForecastDailySalePlanProductShopLunchDetailDO row : group) {
                    BigDecimal scaled = row.getLunchDistributeAmount()
                        .min(row.getLunchDistributeUpper());
                    row.setLunchDistributeZoom(scaled);
                }

                BigDecimal distributed = group.stream()
                    .map(ForecastDailySalePlanProductShopLunchDetailDO::getLunchDistributeZoom)
                    .reduce(BigDecimal.ZERO, BigDecimal::add);
                BigDecimal remaining = inventory.subtract(distributed).max(BigDecimal.ZERO);

                // 按门店分配量从大到小排序
                List<ForecastDailySalePlanProductShopLunchDetailDO> sortedGroup = group.stream()
                    .sorted(Comparator.comparing(
                            ForecastDailySalePlanProductShopLunchDetailDO::getLunchDistributeZoom)
                        .reversed())
                    .toList();

                // 分配剩余量
                while (remaining.compareTo(BigDecimal.ZERO) > 0) {
                    boolean distributedAny = false;

                    for (ForecastDailySalePlanProductShopLunchDetailDO row : sortedGroup) {
                        BigDecimal minAmount = row.getItemMinimumDistribute();
                        if (remaining.compareTo(minAmount) >= 0) {
                            BigDecimal newAmount = row.getLunchDistributeZoom().add(minAmount);
                            // 检查是否超过上限
                            if (newAmount.compareTo(row.getLunchDistributeUpper()) <= 0) {
                                row.setLunchDistributeZoom(newAmount);
                                remaining = remaining.subtract(minAmount);
                                distributedAny = true;
                            }
                        }
                    }

                    // 如果没有任何分配发生，退出循环
                    if (!distributedAny) break;
                }

                // 计算份数
                for (ForecastDailySalePlanProductShopLunchDetailDO row : group) {
                    BigDecimal portionValue = row.getLunchDistributeZoom()
                        .divide(row.getItemMinimumDistribute(), 10, RoundingMode.HALF_UP);
                    row.setItemPcsValue(portionValue);
                    row.setItemPcsCount(portionValue.setScale(0, RoundingMode.DOWN).intValue());
                }

                // 份数舍入处理
                BigDecimal totalFraction = group.stream()
                    .map(row -> row.getItemPcsValue().remainder(BigDecimal.ONE))
                    .reduce(BigDecimal.ZERO, BigDecimal::add);

                int portionsToAdd = totalFraction.setScale(0, RoundingMode.DOWN).intValue();

                // 按小数部分降序排序
                group.sort((a, b) ->
                    b.getItemPcsValue().remainder(BigDecimal.ONE)
                        .compareTo(a.getItemPcsValue().remainder(BigDecimal.ONE)));

                for (ForecastDailySalePlanProductShopLunchDetailDO row : group) {
                    if (portionsToAdd <= 0) break;
                    row.setItemPcsCount(row.getItemPcsCount() + 1);
                    portionsToAdd--;
                }
            }

            // 计算最终配送量和数量
            for (ForecastDailySalePlanProductShopLunchDetailDO row : group) {
                BigDecimal finalAmount = BigDecimal.valueOf(row.getItemPcsCount())
                    .multiply(row.getItemMinimumDistribute());

                // 获取商品价格 - 需要从配置中获取
                BigDecimal itemPrice = disConfig.stream()
                    .filter(c -> c.getProductCode().equals(itemCode))
                    .findFirst()
                    .map(ProductInfoDto::getSaleAmount)
                    .orElse(BigDecimal.ONE);

                row.setLunchPlan(finalAmount.divide(itemPrice, 2, RoundingMode.HALF_UP));
                row.setLunchConfirmPlan(finalAmount.divide(itemPrice, 2, RoundingMode.HALF_UP));
            }
        }

        // 17. 更新汇总数据
        for (LunchDistributeSummary summary : summaries) {
            BigDecimal qty = details.stream()
                .filter(d -> d.getProductCode().equals(summary.itemCode()))
                .map(ForecastDailySalePlanProductShopLunchDetailDO::getLunchConfirmPlan)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
//            summary.setDistributeQty(qty);
        }

        // 18. 保存数据
        saveDetails(details);
        updateMain(main.formId());
    }

    // 辅助方法 - 保存明细
    private void saveDetails(List<ForecastDailySalePlanProductShopLunchDetailDO> details) {
        // 实现保存逻辑
    }

    // 辅助方法 - 更新主表
    private void updateMain(String formId) {
        // 实现更新逻辑
    }

    // 模拟午配记录主表数据结构
    record ShopItemLunchDistribute(String formId, int isLock, LocalDate hisDate1,
                                   LocalDate hisDate2, LocalDate hisDate3,
                                   BigDecimal modulus, LocalDateTime updateTime) {}
    record ExceptShopDistribute(String formId, String shopCode) {}
    record LunchDistributeSummary(String itemCode,String itemName, BigDecimal inventoryQty, BigDecimal distributeQty) {}
    record LunchInventoryDetail(String businessDate, String itemCode, BigDecimal inventoryQty,
                                BigDecimal reservedQty) {}
    record LunchBookDetail(String formId, String shopCode, String shopName,
                           String itemCode, String itemName, BigDecimal quantity) {}

    @Override
    public Long createForecastDailySalePlanProductShopLunchDetail(ForecastDailySalePlanProductShopLunchDetailSaveReqVO createReqVO) {
        // 插入
        cn.iocoder.yudao.module.erp.dal.dataobject.forecastDailySalePlanProductShopLunchDetail.ForecastDailySalePlanProductShopLunchDetailDO forecastDailySalePlanProductShopLunchDetail = BeanUtils.toBean(createReqVO, cn.iocoder.yudao.module.erp.dal.dataobject.forecastDailySalePlanProductShopLunchDetail.ForecastDailySalePlanProductShopLunchDetailDO.class);
        forecastDailySalePlanProductShopLunchDetailMapper.insert(forecastDailySalePlanProductShopLunchDetail);
        // 返回
        return forecastDailySalePlanProductShopLunchDetail.getId();
    }

    @Override
    public void updateForecastDailySalePlanProductShopLunchDetail(
        List<ForecastDailySalePlanProductShopLunchDetailSaveReqVO> updateReqVO) {
    }

    @Override
    public void deleteForecastDailySalePlanProductShopLunchDetail(Long id) {
        // 校验存在
        validateForecastDailySalePlanProductShopLunchDetailExists(id);
        // 删除
        forecastDailySalePlanProductShopLunchDetailMapper.deleteById(id);
    }

    private void validateForecastDailySalePlanProductShopLunchDetailExists(Long id) {
        if (forecastDailySalePlanProductShopLunchDetailMapper.selectById(id) == null) {
            throw exception(FORECAST_DAILY_SALE_PLAN_PRODUCT_SHOP_LUNCH_DETAIL_NOT_EXISTS);
        }
    }

    @Override
    public cn.iocoder.yudao.module.erp.dal.dataobject.forecastDailySalePlanProductShopLunchDetail.ForecastDailySalePlanProductShopLunchDetailDO getForecastDailySalePlanProductShopLunchDetail(Long id) {
        return forecastDailySalePlanProductShopLunchDetailMapper.selectById(id);
    }

    @Override
    public PageResult<cn.iocoder.yudao.module.erp.dal.dataobject.forecastDailySalePlanProductShopLunchDetail.ForecastDailySalePlanProductShopLunchDetailDO> getForecastDailySalePlanProductShopLunchDetailPage(ForecastDailySalePlanProductShopLunchDetailPageReqVO pageReqVO) {
        return forecastDailySalePlanProductShopLunchDetailMapper.selectPage(pageReqVO);
    }

}