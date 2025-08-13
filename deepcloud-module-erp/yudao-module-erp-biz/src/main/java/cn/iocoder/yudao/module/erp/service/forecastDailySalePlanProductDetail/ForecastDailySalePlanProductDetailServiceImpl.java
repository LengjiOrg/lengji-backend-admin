package cn.iocoder.yudao.module.erp.service.forecastDailySalePlanProductDetail;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.erp.enums.ErrorCodeConstants.FORECAST_DAILY_SALE_PLAN_PRODUCT_DETAIL_NOT_EXISTS;
import static cn.iocoder.yudao.module.erp.enums.ErrorCodeConstants.FORECAST_DAILY_SALE_PLAN_PRODUCT_DETAIL_PRODUCT_REPEAT;
import static cn.iocoder.yudao.module.erp.enums.LogRecordConstants.ERP_FORECAST_EDIT_DAILY_PRODUCT_SUCCESS;
import static cn.iocoder.yudao.module.erp.enums.LogRecordConstants.ERP_FORECAST_EDIT_DAILY_SALE_TYPE;
import static cn.iocoder.yudao.module.erp.enums.LogRecordConstants.ERP_FORECAST_TYPE;

import cn.hutool.core.collection.CollUtil;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.module.erp.controller.admin.forecastDailySalePlanProductDetail.vo.ForecastDailySalePlanProductDetailPageReqVO;
import cn.iocoder.yudao.module.erp.controller.admin.forecastDailySalePlanProductDetail.vo.ForecastDailySalePlanProductDetailRespVO;
import cn.iocoder.yudao.module.erp.controller.admin.forecastDailySalePlanProductDetail.vo.ForecastDailySalePlanProductDetailSaveReqVO;
import cn.iocoder.yudao.module.erp.controller.admin.forecastDailySalePlanProductDetail.vo.ForecastDailySalePlanProductImportExcelVO;
import cn.iocoder.yudao.module.erp.dal.dataobject.forecastDailySalePlan1.ForecastDailySalePlanDO;
import cn.iocoder.yudao.module.erp.dal.dataobject.forecastDailySalePlanProductDetail.ForecastDailySalePlanProductDetailDO;
import cn.iocoder.yudao.module.erp.dal.mysql.forecastDailySalePlan.ForecastDailySalePlanMapper;
import cn.iocoder.yudao.module.erp.dal.mysql.forecastDailySalePlanProductDetail.ForecastDailySalePlanProductDetailMapper;
import cn.iocoder.yudao.module.erp.service.forecastDailySalePlanProductShopDetail.ForecastDailySalePlanProductShopDetailService;
import com.baomidou.lock.annotation.Lock4j;
import com.mzt.logapi.context.LogRecordContext;
import com.mzt.logapi.starter.annotation.LogRecord;
import jakarta.annotation.Resource;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

/**
 * ERP 预测模型-每日各商品销售总量计划记录 Service 实现类
 *
 * @author zong peng
 */
@Service
@Validated
public class ForecastDailySalePlanProductDetailServiceImpl implements
    ForecastDailySalePlanProductDetailService {

  @Resource
  private ForecastDailySalePlanProductDetailMapper forecastDailySalePlanProductDetailMapper;

  @Resource
  private ForecastDailySalePlanMapper forecastDailySalePlanMapper;

  @Resource
  private ForecastDailySalePlanProductShopDetailService dailySalePlanProductShopDetailService;

  @Override
  public Long createForecastDailySalePlanProductDetail(
      ForecastDailySalePlanProductDetailSaveReqVO createReqVO) {
    // 插入
    ForecastDailySalePlanProductDetailDO forecastDailySalePlanProductDetail = BeanUtils.toBean(
        createReqVO, ForecastDailySalePlanProductDetailDO.class);
    forecastDailySalePlanProductDetailMapper.insert(forecastDailySalePlanProductDetail);
    // 返回
    return forecastDailySalePlanProductDetail.getId();
  }

  @Override
  @Transactional(rollbackFor = Exception.class)
  @LogRecord(type = ERP_FORECAST_TYPE, subType = ERP_FORECAST_EDIT_DAILY_SALE_TYPE, bizNo = "{{#planId}}",
      success = ERP_FORECAST_EDIT_DAILY_PRODUCT_SUCCESS)
  @Lock4j(name = "erp:daily_plan_product_lock", keys = {"#planId"}, expire = 60000)
  public List<ForecastDailySalePlanProductDetailRespVO> createOrUpdateForecastDailySalePlanProductDetail(
      Long planId, List<ForecastDailySalePlanProductDetailSaveReqVO> createOrUpdateReqList) {

    ForecastDailySalePlanDO forecastDailySalePlanDO = forecastDailySalePlanMapper.selectOne(
        ForecastDailySalePlanDO::getId, planId);

    if (CollUtil.isEmpty(createOrUpdateReqList) || forecastDailySalePlanDO == null) {
      return Collections.emptyList();
    }

    // 校验本次提交的商品明细是否存在重复
    Map<String, Long> productCodeCounts = createOrUpdateReqList.stream()
        .collect(Collectors.groupingBy(ForecastDailySalePlanProductDetailSaveReqVO::getProductCode,
            Collectors.counting()));
    if (productCodeCounts.values().stream().anyMatch(count -> count > 1)) {
      throw exception(FORECAST_DAILY_SALE_PLAN_PRODUCT_DETAIL_PRODUCT_REPEAT);
    }

    // 根据主表id，获取当前已存在的明细记录
    List<ForecastDailySalePlanProductDetailDO> dailyProductDetailList = forecastDailySalePlanProductDetailMapper.selectList(
        ForecastDailySalePlanProductDetailDO::getPlanId, planId);

    // 提取已存在记录的所有明细id
    Set<Long> productDetailIdList = dailyProductDetailList.stream()
        .map(ForecastDailySalePlanProductDetailDO::getId).collect(Collectors.toSet());

    // 提取已存在记录的所有商品编码
    Set<String> existingCodes = dailyProductDetailList.stream()
        .map(ForecastDailySalePlanProductDetailDO::getProductCode)
        .collect(Collectors.toSet());

    List<ForecastDailySalePlanProductDetailDO> detailDOList = createOrUpdateReqList.stream()
        .map(req -> {
          ForecastDailySalePlanProductDetailDO detailDO = BeanUtils.toBean(req,
              ForecastDailySalePlanProductDetailDO.class);
          detailDO.setPlanId(planId);
          return detailDO;
        }).toList();

    // 按 id 是否存在判断执行新增或更新，分开处理
    // 若id为空或id为0，表示该记录为前端初始化的待新增记录；筛选与当前已有商品不重复的数据执行新增
    List<ForecastDailySalePlanProductDetailDO> createList = detailDOList.stream()
        .filter(x -> x.getId() == null || x.getId() == 0)
        .filter(x -> !existingCodes.contains(x.getProductCode()))
        .toList();

    // 若id不为空且id不为0，表示更新已有记录；筛选当前记录中存在的id进行更新
    List<ForecastDailySalePlanProductDetailDO> updateList = detailDOList.stream()
        .filter(x -> x.getId() != null && x.getId() != 0)
        .filter(x -> productDetailIdList.contains(x.getId()))
        .toList();

    // 批量执行新增或更新操作
    if (!createList.isEmpty()) {
      forecastDailySalePlanProductDetailMapper.insertBatch(createList);
    }

    if (!updateList.isEmpty()) {
      forecastDailySalePlanProductDetailMapper.updateBatch(updateList);
    }

    // 记录操作日志上下文
    LogRecordContext.putVariable("planDate", forecastDailySalePlanDO.getDate());

    // 将更新列表转换为Map便于快速查找
    Map<String, ForecastDailySalePlanProductDetailDO> updateMap = detailDOList.stream()
        .collect(Collectors.toMap(
            ForecastDailySalePlanProductDetailDO::getProductCode, Function.identity()
        ));

    // 更新dailyProductDetailList，用于后续门店商品全天量分配计算
    dailyProductDetailList.forEach(existingDetail -> {
      ForecastDailySalePlanProductDetailDO updateDetail = updateMap.get(existingDetail.getProductCode());
      if (updateDetail != null) {
        existingDetail.setFixRatio(updateDetail.getFixRatio());
        existingDetail.setFixValue(updateDetail.getFixValue());
        existingDetail.setProductConfirmPlan(updateDetail.getProductConfirmPlan());
      }
    });

    // 基于第一步的全天商品明细，更新第二步的商品拆分门店数据
    dailySalePlanProductShopDetailService.updateForecastDailySalePlanProductShopDetail(planId,
        new LocalDate[]{forecastDailySalePlanDO.getShopItemHisDate1(),
            forecastDailySalePlanDO.getShopItemHisDate2(),
            forecastDailySalePlanDO.getShopItemHisDate3()},dailyProductDetailList, Collections.emptyList());

    // 按照商品编码排序，将本轮操作的记录转为resp返回
    return BeanUtils.toBean(Stream.concat(createList.stream(), updateList.stream())
        .toList().stream()
        .sorted(Comparator.comparing(ForecastDailySalePlanProductDetailDO::getProductCode)).collect(
            Collectors.toList()), ForecastDailySalePlanProductDetailRespVO.class);
  }

  @Override
  public void deleteForecastDailySalePlanProductDetail(Long id) {
    // 校验存在
    validateForecastDailySalePlanProductDetailExists(id);
    // 删除
    forecastDailySalePlanProductDetailMapper.deleteById(id);
  }

  private void validateForecastDailySalePlanProductDetailExists(Long id) {
    if (forecastDailySalePlanProductDetailMapper.selectById(id) == null) {
      throw exception(FORECAST_DAILY_SALE_PLAN_PRODUCT_DETAIL_NOT_EXISTS);
    }
  }

  @Override
  public ForecastDailySalePlanProductDetailDO getForecastDailySalePlanProductDetail(Long id) {
    return forecastDailySalePlanProductDetailMapper.selectById(id);
  }

  @Override
  public PageResult<ForecastDailySalePlanProductDetailDO> getForecastDailySalePlanProductDetailPage(
      ForecastDailySalePlanProductDetailPageReqVO pageReqVO) {
    return forecastDailySalePlanProductDetailMapper.selectPage(pageReqVO);
  }

  @Override
  public List<ForecastDailySalePlanProductDetailRespVO> syncForecastDailyProductDetail(
      ForecastDailySalePlanProductDetailSaveReqVO reqVO) {
    return null;
  }

  @Override
  public void importDailyProduct(Long id,
      List<ForecastDailySalePlanProductImportExcelVO> importList) {
    // 1. 根据日计划id查询商品总量计划明细，将结果转换为key=productCode，value=DO的Map，提升查找效率
    Map<String, ForecastDailySalePlanProductDetailDO> existMap = forecastDailySalePlanProductDetailMapper.selectList(
        ForecastDailySalePlanProductDetailDO::getPlanId, id).stream().collect(
        Collectors.toMap(ForecastDailySalePlanProductDetailDO::getProductCode,
            Function.identity()));

    // 2. 预初始化新增列表和更新列表
    List<ForecastDailySalePlanProductDetailDO> insertList = new ArrayList<>();
    List<ForecastDailySalePlanProductDetailDO> updateList = new ArrayList<>();

    // 3. 遍历导入数据
    for (ForecastDailySalePlanProductImportExcelVO importVO : importList) {
      // 3.1 直接从Map中查找
      ForecastDailySalePlanProductDetailDO existDO = existMap.get(importVO.getProductCode());

      if (existDO == null) {
        // 新增：创建新对象并加入新增列表，新增的调整系数默认为1，调整量默认为0,导入数据即确认数据
        insertList.add(new ForecastDailySalePlanProductDetailDO()
            .setPlanId(id)
            .setProductCode(importVO.getProductCode())
            .setProductName(importVO.getProductName())
            .setProductForecastPlan(importVO.getProductQty())
            .setFixRatio(BigDecimal.ONE)
            .setFixValue(BigDecimal.ZERO)
            .setProductConfirmPlan(importVO.getProductQty()));
      } else {
        // 更新：仅当数量变化时才更新，避免无效更新。采用导入数据的调整系数和调整量重置为初始值1和0
        if (!Objects.equals(existDO.getProductForecastPlan(), importVO.getProductQty())) {
          updateList.add(existDO
              .setProductForecastPlan(importVO.getProductQty())
              .setFixRatio(BigDecimal.ONE)
              .setFixValue(BigDecimal.ZERO)
              .setProductConfirmPlan(importVO.getProductQty()));
        }
      }
    }

    // 4. 批量操作
    if (!insertList.isEmpty()) {
      forecastDailySalePlanProductDetailMapper.insertBatch(insertList);
    }
    if (!updateList.isEmpty()) {
      forecastDailySalePlanProductDetailMapper.updateBatch(updateList);
    }
  }
}