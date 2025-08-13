package cn.iocoder.yudao.module.pss.service.distributecheck;

import cn.hutool.core.collection.CollUtil;
import cn.iocoder.yudao.framework.common.biz.system.dict.dto.DictDataRespDTO;
import cn.iocoder.yudao.framework.common.enums.CommonStatusEnum;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.mybatis.core.query.MPJLambdaWrapperX;
import cn.iocoder.yudao.module.pss.controller.admin.distributeafternoonresultdetails.vo.DistributeAfternoonResultDetailsReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.distributeafternoonresultdetails.vo.DistributeAfternoonResultScaleRespVO;
import cn.iocoder.yudao.module.pss.controller.admin.distributecheck.vo.*;
import cn.iocoder.yudao.module.pss.controller.admin.distributemorningresultdetails.vo.DistributeMorningResultDetailsReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.distributemorningresultdetails.vo.DistributeMorningResultScaleRespVO;
import cn.iocoder.yudao.module.pss.controller.admin.distributenineresultdetails.vo.DistributeNineResultDetailsReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.distributenineresultdetails.vo.DistributeNineResultScaleRespVO;
import cn.iocoder.yudao.module.pss.dal.dataobject.distributeafternoonresult.DistributeAfternoonResultDO;
import cn.iocoder.yudao.module.pss.dal.dataobject.distributecheck.DistributeCheckDO;
import cn.iocoder.yudao.module.pss.dal.dataobject.distributemorningresult.DistributeMorningResultDO;
import cn.iocoder.yudao.module.pss.dal.dataobject.distributenineresult.DistributeNineResultDO;
import cn.iocoder.yudao.module.pss.dal.dataobject.storeinfo.StoreInfoDO;
import cn.iocoder.yudao.module.pss.dal.mysql.distributeafternoonresult.DistributeAfternoonResultMapper;
import cn.iocoder.yudao.module.pss.dal.mysql.distributeafternoonresultdetails.DistributeAfternoonResultDetailsMapper;
import cn.iocoder.yudao.module.pss.dal.mysql.distributecheck.DistributeCheckMapper;
import cn.iocoder.yudao.module.pss.dal.mysql.distributemorningresult.DistributeMorningResultMapper;
import cn.iocoder.yudao.module.pss.dal.mysql.distributemorningresultdetails.DistributeMorningResultDetailsMapper;
import cn.iocoder.yudao.module.pss.dal.mysql.distributenineresult.DistributeNineResultMapper;
import cn.iocoder.yudao.module.pss.dal.mysql.distributenineresultdetails.DistributeNineResultDetailsMapper;
import cn.iocoder.yudao.module.pss.enums.DeliveryTypeEnum;
import cn.iocoder.yudao.module.pss.service.distributeafternoonresultdetails.DistributeAfternoonResultDetailsService;
import cn.iocoder.yudao.module.pss.service.distributemorningresultdetails.DistributeMorningResultDetailsService;
import cn.iocoder.yudao.module.pss.service.distributenineresultdetails.DistributeNineResultDetailsService;
import cn.iocoder.yudao.module.system.api.dict.DictDataApi;
import cn.iocoder.yudao.module.system.api.dict.dto.DictTypeAndDataRespDTO;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.*;
import java.util.stream.Collectors;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.framework.common.pojo.PageParam.PAGE_SIZE_NONE;
import static cn.iocoder.yudao.module.pss.constants.ErrorCodeConstants.DISTRIBUTE_CHECK_OVER_PERCENT;
import static cn.iocoder.yudao.module.pss.constants.ErrorCodeConstants.DISTRIBUTE_CHECK_OVER_WEIGHT;
import static cn.iocoder.yudao.module.pss.constants.PssConstants.DISTRIBUTE_CHECK_CONFIG;

/**
 * 分拣与复核差异 Service 实现类
 *
 * @author 超级管理员
 */
@Service
@Validated
@Slf4j
public class DistributeCheckServiceImpl implements DistributeCheckService {

    @Resource
    private DistributeCheckMapper distributeCheckMapper;

    @Resource
    private DistributeMorningResultDetailsService distributeMorningResultDetailsService;

    @Resource
    private DistributeMorningResultDetailsMapper distributeMorningResultDetailsMapper;

    @Resource
    private DistributeAfternoonResultDetailsService distributeAfternoonResultDetailsService;

    @Resource
    private DistributeAfternoonResultDetailsMapper distributeAfternoonResultDetailsMapper;

    @Resource
    private DistributeNineResultDetailsService distributeNineResultDetailsService;

    @Resource
    private DistributeNineResultDetailsMapper distributeNineResultDetailsMapper;

    @Resource
    private DistributeMorningResultMapper distributeMorningResultMapper;

    @Resource
    private DistributeAfternoonResultMapper distributeAfternoonResultMapper;

    @Resource
    private DistributeNineResultMapper distributeNineResultMapper;

    @Resource
    private DictDataApi dictDataApi;

    @Override
    public List<DistributeCheckRespVO> getDistributeCheckList(DistributeCheckReqVO reqVO) {
        List<DistributeCheckRespVO> respVOList = distributeCheckMapper.getDistributeCheckList(reqVO);
        if (CollUtil.isNotEmpty(respVOList)){
            DistributeMorningResultDetailsReqVO morningReqVO = new DistributeMorningResultDetailsReqVO();
            morningReqVO.setResultDate(reqVO.getResultDate());
            morningReqVO.setPageSize(PAGE_SIZE_NONE);
            PageResult<DistributeMorningResultScaleRespVO> morningList = distributeMorningResultDetailsService.getDistributeMorningResultDetailsPage(morningReqVO);
            Map<String, BigDecimal> morningMap = morningList.getList().stream()
                    .filter(DistributeMorningResultScaleRespVO::getProductCheck)
                    .collect(Collectors.groupingBy(
                            item -> item.getType() + "-" + item.getStoreCode(),
                            Collectors.reducing(
                                    BigDecimal.ZERO,
                                    item -> item.getActualWeight() != null ? item.getActualWeight() : BigDecimal.ZERO,
                                    BigDecimal::add
                            )
                    ));

            DistributeAfternoonResultDetailsReqVO afternoonReqVO = new DistributeAfternoonResultDetailsReqVO();
            afternoonReqVO.setResultDate(reqVO.getResultDate());
            afternoonReqVO.setPageSize(PAGE_SIZE_NONE);
            PageResult<DistributeAfternoonResultScaleRespVO> afternoonList = distributeAfternoonResultDetailsService.getDistributeAfternoonResultDetailsPage(afternoonReqVO);
            Map<String, BigDecimal> afternoonMap = afternoonList.getList().stream()
                    .filter(DistributeAfternoonResultScaleRespVO::getProductCheck)
                    .collect(Collectors.groupingBy(
                            item -> item.getType() + "-" + item.getStoreCode(),
                            Collectors.reducing(
                                    BigDecimal.ZERO,
                                    item -> item.getActualWeight() != null ? item.getActualWeight() : BigDecimal.ZERO,
                                    BigDecimal::add
                            )
                    ));

            DistributeNineResultDetailsReqVO nineReqVO = new DistributeNineResultDetailsReqVO();
            nineReqVO.setResultDate(reqVO.getResultDate());
            nineReqVO.setPageSize(PAGE_SIZE_NONE);
            PageResult<DistributeNineResultScaleRespVO> nineList = distributeNineResultDetailsService.getDistributeNineResultDetailsPage(nineReqVO);
            Map<String, BigDecimal> nineMap = nineList.getList().stream()
                    .filter(DistributeNineResultScaleRespVO::getProductCheck)
                    .collect(Collectors.groupingBy(
                            item -> item.getType() + "-" + item.getStoreCode(),
                            Collectors.reducing(
                                    BigDecimal.ZERO,
                                    item -> item.getActualWeight() != null ? item.getActualWeight() : BigDecimal.ZERO,
                                    BigDecimal::add
                            )
                    ));
            for (DistributeCheckRespVO respVO : respVOList) {
                BigDecimal singleProductWeight = BigDecimal.ZERO;
                if (DeliveryTypeEnum.EARLY_MORNING.getState().equals(respVO.getType())
                        || DeliveryTypeEnum.MORNING.getState().equals(respVO.getType())) {
                    singleProductWeight = morningMap.getOrDefault(respVO.getType() + "-" + respVO.getStoreCode(), BigDecimal.ZERO);
                } else if (DeliveryTypeEnum.AFTERNOON.getState().equals(respVO.getType())) {
                    singleProductWeight = afternoonMap.getOrDefault(respVO.getType() + "-" + respVO.getStoreCode(), BigDecimal.ZERO);
                } else if (DeliveryTypeEnum.NINE.getState().equals(respVO.getType())) {
                    singleProductWeight = nineMap.getOrDefault(respVO.getType() + "-" + respVO.getStoreCode(), BigDecimal.ZERO);
                }
                respVO.setSingleProductWeight(singleProductWeight);
                respVO.setWeightDiff(respVO.getNetWeight().subtract(singleProductWeight));
                respVO.setTypeName(DeliveryTypeEnum.getByState(respVO.getType()));
            }
        }
        return respVOList;
    }

    @Override
    public List<DistributeCheckRespVO> getDistributeCheckDetails(DistributeCheckReqVO reqVO) {
        MPJLambdaWrapperX<DistributeCheckDO> queryWrapper = new MPJLambdaWrapperX<DistributeCheckDO>()
                .leftJoin(StoreInfoDO.class, StoreInfoDO::getStoreCode, DistributeCheckDO::getStoreCode)
                .eqIfPresent(DistributeCheckDO::getResultDate, reqVO.getResultDate())
                .eqIfPresent(DistributeCheckDO::getType, reqVO.getType())
                .eqIfPresent(DistributeCheckDO::getStoreCode, reqVO.getStoreCode())
                .selectAll(DistributeCheckDO.class)
                .selectAs(StoreInfoDO::getStoreName, DistributeCheckRespVO::getStoreName);
        List<DistributeCheckRespVO> respVOList = distributeCheckMapper.selectJoinList(DistributeCheckRespVO.class, queryWrapper);
        if (CollUtil.isNotEmpty(respVOList)){
            for (DistributeCheckRespVO respVO : respVOList) {
                respVO.setTypeName(DeliveryTypeEnum.getByState(respVO.getType()));
            }
        }
        return respVOList;
    }

    @Override
    public List<DistributeResultDiffRespVO> queryDistributeResultDiff(DistributeResultDiffReqVO reqVO) {
        List<DistributeResultDiffRespVO> result = new ArrayList<>();
        if (DeliveryTypeEnum.EARLY_MORNING.getState().equals(reqVO.getType())
                || DeliveryTypeEnum.MORNING.getState().equals(reqVO.getType())
                || DeliveryTypeEnum.NINE.getState().equals(reqVO.getType())) {
            DistributeNineResultDO distributeNineResultDO = distributeNineResultMapper.selectOne(DistributeNineResultDO::getResultDate, reqVO.getResultDate());
            if (distributeNineResultDO != null){
                result = distributeNineResultDetailsMapper.selectNineDistributeResultDiff(reqVO);
                for (DistributeResultDiffRespVO respVO : result) {
                    if (DeliveryTypeEnum.EARLY_MORNING.getState().equals(reqVO.getType())
                            || DeliveryTypeEnum.MORNING.getState().equals(reqVO.getType())){
                        respVO.setQuantityDiff(respVO.getMorningQuantityDiff());
                    } else if (DeliveryTypeEnum.NINE.getState().equals(reqVO.getType())) {
                        respVO.setQuantityDiff(respVO.getNineQuantityDiff());
                    }
                }
            }else {
                if (DeliveryTypeEnum.NINE.getState().equals(reqVO.getType())){
                    return result;
                }
                result = distributeMorningResultDetailsMapper.selectMorningDistributeResultDiff(reqVO);
            }
        } else if (DeliveryTypeEnum.AFTERNOON.getState().equals(reqVO.getType())){
            result = distributeAfternoonResultDetailsMapper.selectAfternoonDistributeResultDiff(reqVO);
        }
        return result;
    }

    /**
     * 根据结果日期获取配送复核信息，包括不同配送类型下的门店配送详情。
     *
     * <p>该方法会依次查询早配、午配和九点配的配送结果数据，并根据配送类型进行分类汇总，
     * 同时关联具体的称重明细数据，最终组装成按配送类型分组的配送信息列表。</p>
     *
     * @param resultDate 结果日期，用于查询对应日期的配送结果数据
     * @return 配送复核信息列表，每个元素代表一种配送类型及其对应的门店检查详情
     */
    @Override
    public List<DistributeCheckScaleInfoVO> getDistributeCheckInfo(String resultDate) {
        List<DistributeCheckScaleInfoVO> result = new ArrayList<>();
        List<DistributeCheckScaleStoreInfoVO> storeInfoVOList = new ArrayList<>();

        try {
            // 并行查询九点配和早配数据
            DistributeNineResultDO distributeNineResultDO = distributeNineResultMapper.selectOne(DistributeNineResultDO::getResultDate, resultDate);
            if (distributeNineResultDO != null) {
                List<DistributeCheckScaleStoreInfoVO> list = distributeNineResultDetailsMapper.selectDistributeCheckStoreInfo(distributeNineResultDO.getResultNo());
                if (CollUtil.isNotEmpty(list)) {
                    storeInfoVOList.addAll(list);
                }
            }else {
                DistributeMorningResultDO distributeMorningResultDO = distributeMorningResultMapper.selectOne(DistributeMorningResultDO::getResultDate, resultDate);
                if (distributeMorningResultDO != null) {
                    List<DistributeCheckScaleStoreInfoVO> list = distributeMorningResultDetailsMapper.selectDistributeCheckStoreInfo(distributeMorningResultDO.getResultNo());
                    if (CollUtil.isNotEmpty(list)) {
                        storeInfoVOList.addAll(list);
                    }
                }
            }

            // 查询午配配送结果数据并合并到门店信息列表中
            DistributeAfternoonResultDO distributeAfternoonResultDO = distributeAfternoonResultMapper.selectOne(DistributeAfternoonResultDO::getResultDate, resultDate);
            if (distributeAfternoonResultDO != null) {
                List<DistributeCheckScaleStoreInfoVO> list = distributeAfternoonResultDetailsMapper.selectDistributeCheckStoreInfo(distributeAfternoonResultDO.getResultNo());
                if (CollUtil.isNotEmpty(list)) {
                    storeInfoVOList.addAll(list);
                }
            }

            // 如果存在门店检查信息，则按配送类型进行分组处理
            if (CollUtil.isNotEmpty(storeInfoVOList)) {
                // 获取所有配送类型并去重排序
                List<Integer> typeList = storeInfoVOList.stream().map(DistributeCheckScaleStoreInfoVO::getType).distinct().sorted().toList();

                // 查询该日期下所有的配送检查数据
                List<DistributeCheckDO> checkDOList = distributeCheckMapper.selectList(DistributeCheckDO::getResultDate, resultDate);

                // 构建称重数据索引：key 为 storeCode + type，value 为 DistributeCheckDO 列表
                Map<String, List<DistributeCheckDO>> checkMap = new HashMap<>();
                if (CollUtil.isNotEmpty(checkDOList)) {
                    checkMap = checkDOList.stream()
                            .collect(Collectors.groupingBy(
                                    item -> item.getStoreCode() + "_" + item.getType()
                            ));
                }

                // 按配送类型遍历，组装每种类型下的门店配送信息及称重数据
                for (Integer type : typeList) {
                    DistributeCheckScaleInfoVO scaleInfoVO = new DistributeCheckScaleInfoVO();
                    scaleInfoVO.setType(type);
                    scaleInfoVO.setTypeName(DeliveryTypeEnum.getByState(type));

                    // 筛选出当前配送类型的所有门店信息
                    List<DistributeCheckScaleStoreInfoVO> list = storeInfoVOList.stream()
                            .filter(item -> item.getType().equals(type))
                            .toList();

                    // 如果存在配送数据，则为每个门店设置其对应的称重信息
                    if (!checkMap.isEmpty()) {
                        for (DistributeCheckScaleStoreInfoVO scaleStoreInfoVO : list) {
                            String key = scaleStoreInfoVO.getStoreCode() + "_" + scaleStoreInfoVO.getType();
                            List<DistributeCheckDO> checkList = checkMap.getOrDefault(key, Collections.emptyList());
                            scaleStoreInfoVO.setWeightVOList(BeanUtils.toBean(checkList, DistributeCheckScaleWeightVO.class));
                        }
                    }

                    scaleInfoVO.setStoreInfoVOList(list);
                    result.add(scaleInfoVO);
                }
            }
        } catch (Exception e) {
            // 记录日志或抛出自定义异常
            log.error("查询配送复核信息失败，resultDate: {}", resultDate, e);
            return Collections.emptyList();
        }

        return result;
    }

    /**
     * 提交配送检核数据，包括删除已有数据并插入新的检核数据。
     * 同时根据配置校验总重量是否超出允许的范围或比例。
     *
     * @param reqVO 配送检核数据请求对象，包含结果日期、类型、门店编码、总重量及明细列表
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public void commitDistributeCheck(DistributeCheckScaleReqVO reqVO) {
        // 构造删除条件：根据结果日期、类型和门店编码删除已存在的检核数据
        LambdaUpdateWrapper<DistributeCheckDO> updateWrapper = new LambdaUpdateWrapper<DistributeCheckDO>()
                .eq(DistributeCheckDO::getResultDate, reqVO.getResultDate())
                .eq(DistributeCheckDO::getType, reqVO.getType())
                .eq(DistributeCheckDO::getStoreCode, reqVO.getStoreCode());
        distributeCheckMapper.delete(updateWrapper);

        // 获取待处理的检核明细列表
        List<DistributeCheckScaleWeightVO> weightVOList = reqVO.getWeightVOList();
        if (CollUtil.isNotEmpty(weightVOList)) {
            // 校验明细中 netWeight 是否合法
            for (DistributeCheckScaleWeightVO vo : weightVOList) {
                if (vo.getNetWeight() == null) {
                    throw new IllegalArgumentException("明细中存在空的净重字段");
                }
            }

            // 计算明细净重总和
            BigDecimal totalWeight = reqVO.getTotalWeight();
            BigDecimal checkWeight = weightVOList.stream()
                    .map(DistributeCheckScaleWeightVO::getNetWeight)
                    .reduce(BigDecimal.ZERO, BigDecimal::add);

            // 获取配送检核配置字典数据
            DictTypeAndDataRespDTO dictTypeAndData = dictDataApi.getDictTypeAndData(DISTRIBUTE_CHECK_CONFIG).getCheckedData();

            if (dictTypeAndData != null){
                // 校验重量偏差是否符合配置要求
                if (CommonStatusEnum.ENABLE.getStatus().equals(dictTypeAndData.getStatus())) {
                    Map<String, DictDataRespDTO> configMap = dictTypeAndData.getDataList().stream()
                            .filter(dto -> CommonStatusEnum.ENABLE.getStatus().equals(dto.getStatus()))
                            .collect(Collectors.toMap(DictDataRespDTO::getLabel, dto -> dto));

                    BigDecimal diff = checkWeight.subtract(totalWeight).abs();

                    // 固定重量校验
                    DictDataRespDTO weightConfig = configMap.get("weight");
                    if (weightConfig != null) {
                        BigDecimal weight = new BigDecimal(weightConfig.getValue());
                        if (diff.compareTo(weight) > 0) {
                            throw exception(DISTRIBUTE_CHECK_OVER_WEIGHT, weight);
                        }
                    }

                    // 百分比校验
                    DictDataRespDTO percentConfig = configMap.get("percent");
                    if (percentConfig != null && totalWeight.compareTo(BigDecimal.ZERO) != 0) {
                        BigDecimal percent = new BigDecimal(percentConfig.getValue());
                        if (diff.compareTo(BigDecimal.ZERO) > 0) {
                            BigDecimal ratio = diff.multiply(new BigDecimal("100")).divide(totalWeight, 2, RoundingMode.HALF_UP);
                            if (ratio.compareTo(percent) > 0) {
                                throw exception(DISTRIBUTE_CHECK_OVER_PERCENT, percent);
                            }
                        }
                    }
                }
            }

            // 将检核明细转换为持久化对象并设置公共字段
            List<DistributeCheckDO> checkDOList = new ArrayList<>();
            for (DistributeCheckScaleWeightVO weightVO : weightVOList) {
                DistributeCheckDO checkDO = BeanUtils.toBean(weightVO, DistributeCheckDO.class);
                checkDO.setResultDate(reqVO.getResultDate());
                checkDO.setType(reqVO.getType());
                checkDO.setStoreCode(reqVO.getStoreCode());
                checkDOList.add(checkDO);
            }

            // 批量插入新的检核数据
            distributeCheckMapper.insertBatch(checkDOList);
        }
    }

    @Override
    public PageResult<DistributeProductSummaryRespVO> getDistributeProductSummary(DistributeSummaryReqVO reqVO) {
        // 创建 IPage 对象，传入 pageNo 和 pageSize
        IPage<DistributeProductSummaryRespVO> page = new Page<>(reqVO.getPageNo(), reqVO.getPageSize());
        // 执行分页查询
        DistributeNineResultDO distributeNineResultDO = distributeNineResultMapper.selectOne(DistributeNineResultDO::getResultDate, reqVO.getResultDate());
        IPage<DistributeProductSummaryRespVO> result;
        if (distributeNineResultDO != null){
           result = distributeCheckMapper.getDistributeProductSummaryWithNine(page, reqVO);
        }else {
            result = distributeCheckMapper.getDistributeProductSummary(page, reqVO);
        }
        // 转换为框架通用的 PageResult 返回
        return new PageResult<>(result.getRecords(), result.getTotal());
    }

    @Override
    public PageResult<DistributeStoreSummaryRespVO> getDistributeStoreSummary(DistributeSummaryReqVO reqVO) {
        // 创建 IPage 对象，传入 pageNo 和 pageSize
        IPage<DistributeStoreSummaryRespVO> page = new Page<>(reqVO.getPageNo(), reqVO.getPageSize());
        // 执行分页查询
        DistributeNineResultDO distributeNineResultDO = distributeNineResultMapper.selectOne(DistributeNineResultDO::getResultDate, reqVO.getResultDate());
        IPage<DistributeStoreSummaryRespVO> result;
        if (distributeNineResultDO != null){
            result = distributeCheckMapper.getDistributeStoreSummaryWithNine(page, reqVO);
        }else {
            result = distributeCheckMapper.getDistributeStoreSummary(page, reqVO);
        }
        // 转换为框架通用的 PageResult 返回
        return new PageResult<>(result.getRecords(), result.getTotal());
    }

    @Override
    public List<DistributeBoxSummaryRespVO> getDistributeBoxSummary(DistributeSummaryReqVO reqVO) {
        List<DistributeBoxSummaryRespVO> result = new ArrayList<>();
        DistributeNineResultDO distributeNineResultDO = distributeNineResultMapper.selectOne(DistributeNineResultDO::getResultDate, reqVO.getResultDate());
        if (distributeNineResultDO != null){
            result = distributeCheckMapper.getDistributeBoxSummaryWithNine(reqVO);
        }else {
            if (DeliveryTypeEnum.NINE.getState().equals(reqVO.getType())){
               return result;
            }
            result = distributeCheckMapper.getDistributeBoxSummary(reqVO);
        }
        return result;
    }

}