package cn.iocoder.yudao.module.pss.service.distributemorningresult;

import cn.hutool.core.collection.CollUtil;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.mybatis.core.query.MPJLambdaWrapperX;
import cn.iocoder.yudao.module.pss.controller.admin.distributemorningresult.vo.DistributeMorningResultPageReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.distributemorningresult.vo.DistributeMorningResultRespVO;
import cn.iocoder.yudao.module.pss.controller.admin.distributemorningresult.vo.DistributeMorningResultSaveReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.distributemorningresultdetails.vo.DistributeMorningResultDetailsReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.distributemorningresultdetails.vo.DistributeMorningResultDetailsRespVO;
import cn.iocoder.yudao.module.pss.controller.admin.distributemorningresultdetails.vo.DistributeMorningResultDetailsSaveReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.distributepackageplan.vo.DistributePackagePlanReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.distributepackageplan.vo.DistributePackagePlanRespVO;
import cn.iocoder.yudao.module.pss.controller.admin.distributepackageplan.vo.DistributePackagePlanSaveReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.packageplaninfo.vo.PackagePlanInfoRespVO;
import cn.iocoder.yudao.module.pss.dal.dataobject.distributemorningresult.DistributeMorningResultDO;
import cn.iocoder.yudao.module.pss.dal.dataobject.distributemorningresultdetails.DistributeMorningResultDetailsDO;
import cn.iocoder.yudao.module.pss.dal.dataobject.distributepackageplan.DistributePackagePlanDO;
import cn.iocoder.yudao.module.pss.dal.dataobject.packageplaninfo.PackagePlanInfoDO;
import cn.iocoder.yudao.module.pss.dal.dataobject.productinfo.ProductInfoDO;
import cn.iocoder.yudao.module.pss.dal.mysql.distributemorningresult.DistributeMorningResultMapper;
import cn.iocoder.yudao.module.pss.dal.mysql.distributemorningresultdetails.DistributeMorningResultDetailsMapper;
import cn.iocoder.yudao.module.pss.dal.mysql.distributepackageplan.DistributePackagePlanMapper;
import cn.iocoder.yudao.module.pss.dal.mysql.packageplaninfo.PackagePlanInfoMapper;
import cn.iocoder.yudao.module.pss.dal.redis.PssNoRedisDao;
import cn.iocoder.yudao.module.pss.service.distributemorningresultdetails.DistributeMorningResultDetailsService;
import cn.iocoder.yudao.module.pss.service.distributepackageplan.DistributePackagePlanService;
import cn.iocoder.yudao.module.system.api.user.AdminUserApi;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.pss.constants.ErrorCodeConstants.DISTRIBUTE_MORNING_RESULT_NOT_EXISTS;
import static cn.iocoder.yudao.module.pss.utils.UserInfoUtil.fetchUserInfoMap;

/**
 * 早配结果 Service 实现类
 *
 * @author 超级管理员
 */
@Service
@Validated
public class DistributeMorningResultServiceImpl implements DistributeMorningResultService {

    @Resource
    private DistributeMorningResultMapper distributeMorningResultMapper;

    @Resource
    private DistributeMorningResultDetailsService distributeMorningResultDetailsService;

    @Resource
    private DistributeMorningResultDetailsMapper distributeMorningResultDetailsMapper;

    @Resource
    private DistributePackagePlanService distributePackagePlanService;

    @Resource
    private DistributePackagePlanMapper distributePackagePlanMapper;

    @Resource
    private PackagePlanInfoMapper packagePlanInfoMapper;

    @Resource
    private PssNoRedisDao pssNoRedisDao;

    @Resource
    private AdminUserApi adminUserApi;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Integer createDistributeMorningResult(DistributeMorningResultSaveReqVO createReqVO) {
        // 插入早配结果主表
        DistributeMorningResultDO distributeMorningResult = BeanUtils.toBean(createReqVO, DistributeMorningResultDO.class);
        String resultNo = pssNoRedisDao.generate(PssNoRedisDao.MORNING_RESULT_NO_PREFIX, "");
        distributeMorningResult.setResultNo(resultNo);

        List<DistributeMorningResultDetailsSaveReqVO> detailsList = createReqVO.getDetailsList();
        BigDecimal allDayPlanTotalAmount = detailsList.stream().map(item -> item.getPrice().multiply(item.getAllDayPlan())).reduce(BigDecimal.ZERO, BigDecimal::add);
        BigDecimal morningPlanTotalAmount = detailsList.stream().map(item -> item.getPrice().multiply(item.getMorningPlan())).reduce(BigDecimal.ZERO, BigDecimal::add);
        BigDecimal storeStockTotalAmount = detailsList.stream().map(item -> item.getPrice().multiply(item.getStoreStock())).reduce(BigDecimal.ZERO, BigDecimal::add);
        BigDecimal morningPlanExcludeStockTotalAmount = detailsList.stream().map(item -> item.getPrice().multiply(item.getMorningPlanExcludeStock())).reduce(BigDecimal.ZERO, BigDecimal::add);
        BigDecimal planModifyTotalAmount = detailsList.stream().map(item -> item.getPrice().multiply(item.getPlanModify())).reduce(BigDecimal.ZERO, BigDecimal::add);
        BigDecimal nextDayOrderTotalAmount = detailsList.stream().map(item -> item.getPrice().multiply(item.getNextDayOrder())).reduce(BigDecimal.ZERO, BigDecimal::add);
        BigDecimal morningPlanIncludeOrderTotalAmount = detailsList.stream().map(item -> item.getPrice().multiply(item.getMorningPlanIncludeOrder())).reduce(BigDecimal.ZERO, BigDecimal::add);

        distributeMorningResult.setAllDayPlanTotalAmount(allDayPlanTotalAmount);
        distributeMorningResult.setMorningPlanTotalAmount(morningPlanTotalAmount);
        distributeMorningResult.setStoreStockTotalAmount(storeStockTotalAmount);
        distributeMorningResult.setMorningPlanExcludeStockTotalAmount(morningPlanExcludeStockTotalAmount);
        distributeMorningResult.setPlanModifyTotalAmount(planModifyTotalAmount);
        distributeMorningResult.setNextDayOrderTotalAmount(nextDayOrderTotalAmount);
        distributeMorningResult.setMorningPlanIncludeOrderTotalAmount(morningPlanIncludeOrderTotalAmount);
        distributeMorningResultMapper.insert(distributeMorningResult);

        // 插入早配结果明细表
        saveDistributeMorningResultDetails(createReqVO, resultNo);

        // 插入包装计划表
        saveDistributePackagePlan(createReqVO, resultNo);

        // 返回
        return distributeMorningResult.getId();
    }

    private void saveDistributePackagePlan(DistributeMorningResultSaveReqVO createReqVO, String resultNo) {
        List<DistributePackagePlanSaveReqVO> packagePlanList = createReqVO.getPackagePlanList();
        if (CollUtil.isNotEmpty(packagePlanList)){
            List<DistributePackagePlanDO> bean = BeanUtils.toBean(packagePlanList, DistributePackagePlanDO.class);
            distributePackagePlanMapper.updateBatch(bean);
            return;
        }
        MPJLambdaWrapperX<PackagePlanInfoDO> queryWrapper = new MPJLambdaWrapperX<PackagePlanInfoDO>()
                .leftJoin(ProductInfoDO.class, ProductInfoDO::getProductCode, PackagePlanInfoDO::getProductCode)
                .selectAll(PackagePlanInfoDO.class)
                .selectAs(ProductInfoDO::getProductName, PackagePlanInfoRespVO::getProductName);
        List<PackagePlanInfoRespVO> respVOList = packagePlanInfoMapper.selectJoinList(PackagePlanInfoRespVO.class, queryWrapper);

        if (CollUtil.isNotEmpty(respVOList)) {
            List<DistributePackagePlanDO> packagePlanDOList = BeanUtils.toBean(respVOList, DistributePackagePlanDO.class);
            for (DistributePackagePlanDO plan : packagePlanDOList) {
                plan.setResultNo(resultNo);
                plan.setResultDate(createReqVO.getResultDate());
                plan.setId(null);
            }

            List<DistributeMorningResultDetailsSaveReqVO> detailsList = createReqVO.getDetailsList();
            // 构建 productCode -> packagePlans 的映射，并排序 weight 从大到小
            Map<String, List<DistributePackagePlanDO>> packageGroupedByProduct = packagePlanDOList.stream()
                    .collect(Collectors.groupingBy(DistributePackagePlanDO::getProductCode,
                            Collectors.mapping(pkg -> pkg, Collectors.toList())));

            for (Map.Entry<String, List<DistributePackagePlanDO>> entry : packageGroupedByProduct.entrySet()) {
                String productCode = entry.getKey();
                List<DistributePackagePlanDO> packagePlans = entry.getValue();

                // 排序：weight 从大到小
                packagePlans.sort((a, b) -> b.getWeight().compareTo(a.getWeight()));

                // 筛选当前 productCode 对应的所有明细
                List<DistributeMorningResultDetailsSaveReqVO> matchingDetails = detailsList.stream()
                        .filter(d -> d.getProductCode().equals(productCode))
                        .toList();

                if (CollUtil.isNotEmpty(matchingDetails)) {
                    // 初始化每个规格的数量为 0
                    Map<BigDecimal, BigDecimal> totalQtyByWeight = packagePlans.stream()
                            .collect(Collectors.toMap(DistributePackagePlanDO::getWeight, plan -> BigDecimal.ZERO));

                    // 遍历每条明细，按规则计算并累加
                    for (DistributeMorningResultDetailsSaveReqVO detail : matchingDetails) {
                        BigDecimal remaining = detail.getMorningPlanIncludeOrder();

                        for (int i = 0; i < packagePlans.size(); i++) {
                            DistributePackagePlanDO plan = packagePlans.get(i);
                            BigDecimal weight = plan.getWeight();
                            int count = remaining.divide(weight, 0, RoundingMode.FLOOR).intValueExact();
                            remaining = remaining.subtract(weight.multiply(BigDecimal.valueOf(count)));

                            totalQtyByWeight.put(weight, totalQtyByWeight.get(weight).add(BigDecimal.valueOf(count)));
                        }

                        // 如果还有余数，则向上取整加到最小规格上
                        if (remaining.compareTo(BigDecimal.ZERO) > 0) {
                            DistributePackagePlanDO lastPlan = packagePlans.get(packagePlans.size() - 1);
                            totalQtyByWeight.put(lastPlan.getWeight(), totalQtyByWeight.get(lastPlan.getWeight()).add(BigDecimal.ONE));
                        }
                    }

                    // 将累计结果写入 packagePlans
                    for (DistributePackagePlanDO plan : packagePlans) {
                        plan.setPiecesQty(totalQtyByWeight.get(plan.getWeight()));
                    }
                }
            }

            distributePackagePlanMapper.insertBatch(packagePlanDOList);
        }
    }

    private void saveDistributeMorningResultDetails(DistributeMorningResultSaveReqVO createReqVO, String resultNo) {
        List<DistributeMorningResultDetailsSaveReqVO> detailsList = createReqVO.getDetailsList();
        if (CollUtil.isNotEmpty(detailsList)){
            List<DistributeMorningResultDetailsDO> detailsDOList = BeanUtils.toBean(detailsList, DistributeMorningResultDetailsDO.class, item -> {
                item.setResultNo(resultNo);
                item.setId(null);
            });
            distributeMorningResultDetailsMapper.insertBatch(detailsDOList);
        }
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateDistributeMorningResult(DistributeMorningResultSaveReqVO updateReqVO) {
        // 校验存在
        DistributeMorningResultDO distributeMorningResultDO = validateDistributeMorningResultExists(updateReqVO.getId());
        // 更新早配结果主表
        List<DistributeMorningResultDetailsSaveReqVO> detailsList = updateReqVO.getDetailsList();
        LambdaUpdateWrapper<DistributeMorningResultDO> updateWrapper = new LambdaUpdateWrapper<DistributeMorningResultDO>()
                .eq(DistributeMorningResultDO::getId, updateReqVO.getId())
                .set(DistributeMorningResultDO::getPlanModifyTotalAmount, updateReqVO.getPlanModifyTotalAmount())
                .set(DistributeMorningResultDO::getMorningPlanIncludeOrderTotalAmount, updateReqVO.getMorningPlanIncludeOrderTotalAmount());
        distributeMorningResultMapper.update(null, updateWrapper);

        // 更新早配结果明细表
        List<DistributeMorningResultDetailsDO> bean = BeanUtils.toBean(detailsList, DistributeMorningResultDetailsDO.class);
        distributeMorningResultDetailsMapper.updateBatch(bean);
        // 更新包装计划表
        saveDistributePackagePlan(updateReqVO, updateReqVO.getResultNo());

    }

    @Override
    public void deleteDistributeMorningResult(Integer id) {
        // 校验存在
        validateDistributeMorningResultExists(id);
        // 删除
        distributeMorningResultMapper.deleteById(id);
    }

    private DistributeMorningResultDO validateDistributeMorningResultExists(Integer id) {
        DistributeMorningResultDO distributeMorningResultDO = distributeMorningResultMapper.selectById(id);
        if (distributeMorningResultDO == null) {
            throw exception(DISTRIBUTE_MORNING_RESULT_NOT_EXISTS);
        }
        return distributeMorningResultDO;
    }

    @Override
    public DistributeMorningResultRespVO getDistributeMorningResult(Integer id) {
        PageResult<DistributeMorningResultRespVO> result = this.getDistributeMorningResultPage(new DistributeMorningResultPageReqVO().setId(id));
        if (CollUtil.isEmpty(result.getList())) {
            return null;
        }
        DistributeMorningResultRespVO respVO = result.getList().get(0);
        List<DistributeMorningResultDetailsRespVO> detailsRespVOList = distributeMorningResultDetailsService.getDistributeMorningResultDetailsList(new DistributeMorningResultDetailsReqVO().setResultNo(respVO.getResultNo()));
        List<DistributePackagePlanRespVO> planRespVOList = distributePackagePlanService.getDistributePackagePlanList(new DistributePackagePlanReqVO().setMorningResultNo(respVO.getResultNo()));
        respVO.setDetailsRespVOList(detailsRespVOList);
        respVO.setPlanRespVOList(planRespVOList);
        return respVO;
    }

    @Override
    public PageResult<DistributeMorningResultRespVO> getDistributeMorningResultPage(DistributeMorningResultPageReqVO pageReqVO) {
        PageResult<DistributeMorningResultDO> pageResult = distributeMorningResultMapper.selectPage(pageReqVO);
        List<DistributeMorningResultRespVO> result = new ArrayList<>();
        if (CollUtil.isNotEmpty(pageResult.getList())){
            result = BeanUtils.toBean(pageResult.getList(), DistributeMorningResultRespVO.class);
            Map<Long, String> userInfoMap = fetchUserInfoMap(result, DistributeMorningResultRespVO::getCreator, DistributeMorningResultRespVO::getUpdater, adminUserApi);
            for (DistributeMorningResultRespVO distributeMorningResultRespVO : result) {
                distributeMorningResultRespVO.setCreator(userInfoMap.get(Long.valueOf(distributeMorningResultRespVO.getCreator())));
                distributeMorningResultRespVO.setUpdater(userInfoMap.get(Long.valueOf(distributeMorningResultRespVO.getUpdater())));
            }
        }
        return new PageResult<>(result, pageResult.getTotal());
    }

}