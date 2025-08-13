package cn.iocoder.yudao.module.pss.service.disributeresult;

import cn.hutool.core.collection.CollUtil;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.pss.controller.admin.distributeresult.vo.*;
import cn.iocoder.yudao.module.pss.dal.dataobject.distributeafternoonresultdetails.DistributeAfternoonResultDetailsDO;
import cn.iocoder.yudao.module.pss.dal.dataobject.distributeline.DistributeLineDO;
import cn.iocoder.yudao.module.pss.dal.dataobject.distributemorningresultdetails.DistributeMorningResultDetailsDO;
import cn.iocoder.yudao.module.pss.dal.dataobject.distributenineresult.DistributeNineResultDO;
import cn.iocoder.yudao.module.pss.dal.dataobject.distributenineresultdetails.DistributeNineResultDetailsDO;
import cn.iocoder.yudao.module.pss.dal.mysql.deliveryplandetail.DeliveryPlanDetailMapper;
import cn.iocoder.yudao.module.pss.dal.mysql.distributeafternoonresultdetails.DistributeAfternoonResultDetailsMapper;
import cn.iocoder.yudao.module.pss.dal.mysql.distributeline.DistributeLineMapper;
import cn.iocoder.yudao.module.pss.dal.mysql.distributemorningresultdetails.DistributeMorningResultDetailsMapper;
import cn.iocoder.yudao.module.pss.dal.mysql.distributenineresult.DistributeNineResultMapper;
import cn.iocoder.yudao.module.pss.dal.mysql.distributenineresultdetails.DistributeNineResultDetailsMapper;
import cn.iocoder.yudao.module.pss.enums.BatchEnableEnum;
import cn.iocoder.yudao.module.pss.enums.DeliveryTypeEnum;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/**
 * 分拣 Service 实现类
 *
 * @author 超级管理员
 */
@Service
@Validated
public class DistributeResultServiceImpl implements DistributeResultService {

    @Resource
    private DeliveryPlanDetailMapper deliveryPlanDetailMapper;

    @Resource
    private DistributeMorningResultDetailsMapper distributeMorningResultDetailsMapper;

    @Resource
    private DistributeAfternoonResultDetailsMapper distributeAfternoonResultDetailsMapper;

    @Resource
    private DistributeNineResultMapper distributeNineResultMapper;

    @Resource
    private DistributeNineResultDetailsMapper distributeNineResultDetailsMapper;

    @Resource
    private DistributeLineMapper distributeLineMapper;

    @Override
    public List<DistributeResultScaleSummaryRespVO> queryDistributeResultSummary(DistributeResultScaleSummaryReqVO reqVO) {
        List<DistributeResultScaleSummaryRespVO> result = new ArrayList<>();
        List<DistributeResultStoreInfoVO> storeInfoVOList = new ArrayList<>();
        if (CollUtil.isEmpty(reqVO.getBranchLineList())){
            return result;
        }
        LambdaQueryWrapperX<DistributeLineDO> queryWrapper = new LambdaQueryWrapperX<>();
        queryWrapper.inIfPresent(DistributeLineDO::getBranchLine, reqVO.getBranchLineList())
                .eqIfPresent(DistributeLineDO::getType, reqVO.getType());
        List<DistributeLineDO> detailDOList = distributeLineMapper.selectList(queryWrapper);
        List<String> storeCodeList = detailDOList.stream().map(DistributeLineDO::getStoreCode).distinct().toList();
        if (CollUtil.isEmpty(storeCodeList)){
            return result;
        }
        reqVO.setStoreCodeList(storeCodeList);
        if (DeliveryTypeEnum.EARLY_MORNING.getState().equals(reqVO.getType())
                || DeliveryTypeEnum.MORNING.getState().equals(reqVO.getType())
                || DeliveryTypeEnum.NINE.getState().equals(reqVO.getType())) {
            DistributeNineResultDO distributeNineResultDO = distributeNineResultMapper.selectOne(DistributeNineResultDO::getResultDate, reqVO.getResultDate());
            if (distributeNineResultDO != null){
                result = distributeNineResultDetailsMapper.selectNineResultDetailsSummary(reqVO);
                storeInfoVOList = distributeNineResultDetailsMapper.selectNineProductStoreInfo(reqVO);
                if (DeliveryTypeEnum.EARLY_MORNING.getState().equals(reqVO.getType())
                        || DeliveryTypeEnum.MORNING.getState().equals(reqVO.getType())){
                    for (DistributeResultStoreInfoVO infoVO : storeInfoVOList) {
                        infoVO.setActualWeight(infoVO.getMorningActualWeight());
                    }
                } else if (DeliveryTypeEnum.NINE.getState().equals(reqVO.getType())) {
                    for (DistributeResultStoreInfoVO infoVO : storeInfoVOList) {
                        infoVO.setActualWeight(infoVO.getNineActualWeight());
                    }
                }
            }else {
                if (DeliveryTypeEnum.NINE.getState().equals(reqVO.getType())){
                    return result;
                }
                result = distributeMorningResultDetailsMapper.selectMorningResultDetailsSummary(reqVO);
                storeInfoVOList = distributeMorningResultDetailsMapper.selectMorningProductStoreInfo(reqVO);
            }
        } else if (DeliveryTypeEnum.AFTERNOON.getState().equals(reqVO.getType())){
            result = distributeAfternoonResultDetailsMapper.selectAfternoonResultDetailsSummary(reqVO);
            storeInfoVOList = distributeAfternoonResultDetailsMapper.selectAfternoonProductStoreInfo(reqVO);
        }
        for (DistributeResultScaleSummaryRespVO respVO : result) {
            respVO.setSortStoreCount((int) storeInfoVOList.stream().filter(storeInfoVO -> storeInfoVO.getProductCode().equals(respVO.getProductCode()) &&
                    storeInfoVO.getLineNo().equals(respVO.getLineNo()) && storeInfoVO.getActualWeight().compareTo(BigDecimal.ZERO) > 0).count());
            respVO.setPlanStoreCount((int) storeInfoVOList.stream().filter(storeInfoVO -> storeInfoVO.getProductCode().equals(respVO.getProductCode()) &&
                    storeInfoVO.getLineNo().equals(respVO.getLineNo())).count());
        }
        return result;
    }

    @Override
    public List<DistributeResultDetailsScaleRespVO> queryDistributeDetails(DistributeResultDetailsScaleReqVO reqVO) {
        List<DistributeResultDetailsScaleRespVO> result = new ArrayList<>();
        if (DeliveryTypeEnum.EARLY_MORNING.getState().equals(reqVO.getType())
                || DeliveryTypeEnum.MORNING.getState().equals(reqVO.getType())
                || DeliveryTypeEnum.NINE.getState().equals(reqVO.getType())) {
            DistributeNineResultDO distributeNineResultDO = distributeNineResultMapper.selectOne(DistributeNineResultDO::getResultDate, reqVO.getResultDate());
            if (distributeNineResultDO != null){
                result = distributeNineResultDetailsMapper.selectNineDistributeDetails(reqVO);
                for (DistributeResultDetailsScaleRespVO respVO : result) {
                    if (DeliveryTypeEnum.EARLY_MORNING.getState().equals(reqVO.getType())
                            || DeliveryTypeEnum.MORNING.getState().equals(reqVO.getType())){
                        respVO.setActualWeight(respVO.getMorningActualWeight());
                    } else if (DeliveryTypeEnum.NINE.getState().equals(reqVO.getType())) {
                        respVO.setActualWeight(respVO.getNineActualWeight());
                    }
                }
            }else {
                if (DeliveryTypeEnum.NINE.getState().equals(reqVO.getType())){
                    return result;
                }
                result = distributeMorningResultDetailsMapper.selectMorningDistributeDetails(reqVO);
            }
        } else if (DeliveryTypeEnum.AFTERNOON.getState().equals(reqVO.getType())){
            result = distributeAfternoonResultDetailsMapper.selectAfternoonDistributeDetails(reqVO);
        }
        return result;
    }

    @Override
    public void commitDistributeResult(DistributeResultScaleReqVO reqVO) {
        if (DeliveryTypeEnum.EARLY_MORNING.getState().equals(reqVO.getType())
                || DeliveryTypeEnum.MORNING.getState().equals(reqVO.getType())
                || DeliveryTypeEnum.NINE.getState().equals(reqVO.getType())) {
            DistributeNineResultDO distributeNineResultDO = distributeNineResultMapper.selectOne(DistributeNineResultDO::getResultDate, reqVO.getResultDate());
            if (distributeNineResultDO != null){
                if (DeliveryTypeEnum.EARLY_MORNING.getState().equals(reqVO.getType())
                        || DeliveryTypeEnum.MORNING.getState().equals(reqVO.getType())){
                    LambdaUpdateWrapper<DistributeNineResultDetailsDO> updateWrapper = new LambdaUpdateWrapper<>();
                    updateWrapper.eq(DistributeNineResultDetailsDO::getProductCode, reqVO.getProductCode())
                            .eq(DistributeNineResultDetailsDO::getStoreCode, reqVO.getStoreCode())
                            .set(DistributeNineResultDetailsDO::getMorningIsSort, true)
                            .set(DistributeNineResultDetailsDO::getMorningActualWeight, reqVO.getActualWeight())
                            .set(DistributeNineResultDetailsDO::getMorningScaleCode, reqVO.getScaleCode())
                            .set(DistributeNineResultDetailsDO::getMorningOperatorId, reqVO.getOperatorId());
                    distributeNineResultDetailsMapper.update(updateWrapper);
                } else if (DeliveryTypeEnum.NINE.getState().equals(reqVO.getType())) {
                    LambdaUpdateWrapper<DistributeNineResultDetailsDO> updateWrapper = new LambdaUpdateWrapper<>();
                    updateWrapper.eq(DistributeNineResultDetailsDO::getProductCode, reqVO.getProductCode())
                            .eq(DistributeNineResultDetailsDO::getStoreCode, reqVO.getStoreCode())
                            .set(DistributeNineResultDetailsDO::getNineIsSort, true)
                            .set(DistributeNineResultDetailsDO::getNineActualWeight, reqVO.getActualWeight())
                            .set(DistributeNineResultDetailsDO::getNineScaleCode, reqVO.getScaleCode())
                            .set(DistributeNineResultDetailsDO::getNineOperatorId, reqVO.getOperatorId());
                    distributeNineResultDetailsMapper.update(updateWrapper);
                }
            }else {
                if (DeliveryTypeEnum.NINE.getState().equals(reqVO.getType())){
                    return;
                }
                LambdaUpdateWrapper<DistributeMorningResultDetailsDO> updateWrapper = new LambdaUpdateWrapper<>();
                updateWrapper.eq(DistributeMorningResultDetailsDO::getProductCode, reqVO.getProductCode())
                        .eq(DistributeMorningResultDetailsDO::getStoreCode, reqVO.getStoreCode())
                        .set(DistributeMorningResultDetailsDO::getIsSort, true)
                        .set(DistributeMorningResultDetailsDO::getActualWeight, reqVO.getActualWeight())
                        .set(DistributeMorningResultDetailsDO::getScaleCode, reqVO.getScaleCode())
                        .set(DistributeMorningResultDetailsDO::getOperatorId, reqVO.getOperatorId());
                distributeMorningResultDetailsMapper.update(updateWrapper);
            }
        } else if (DeliveryTypeEnum.AFTERNOON.getState().equals(reqVO.getType())){
            LambdaUpdateWrapper<DistributeAfternoonResultDetailsDO> updateWrapper = new LambdaUpdateWrapper<>();
            updateWrapper.eq(DistributeAfternoonResultDetailsDO::getProductCode, reqVO.getProductCode())
                    .eq(DistributeAfternoonResultDetailsDO::getStoreCode, reqVO.getStoreCode())
                    .set(DistributeAfternoonResultDetailsDO::getIsSort, true)
                    .set(DistributeAfternoonResultDetailsDO::getActualWeight, reqVO.getActualWeight())
                    .set(DistributeAfternoonResultDetailsDO::getScaleCode, reqVO.getScaleCode())
                    .set(DistributeAfternoonResultDetailsDO::getOperatorId, reqVO.getOperatorId());
            distributeAfternoonResultDetailsMapper.update(updateWrapper);
        }
    }

    @Override
    public void endDistributeResult(DistributeResultScaleReqVO reqVO) {
        List<DistributeResultScaleReqVO> distributeList = reqVO.getDistributeList();
        if (CollUtil.isNotEmpty(distributeList)){
            if (DeliveryTypeEnum.EARLY_MORNING.getState().equals(reqVO.getType())
                    || DeliveryTypeEnum.MORNING.getState().equals(reqVO.getType())
                    || DeliveryTypeEnum.NINE.getState().equals(reqVO.getType())) {
                DistributeNineResultDO distributeNineResultDO = distributeNineResultMapper.selectOne(DistributeNineResultDO::getResultDate, reqVO.getResultDate());
                if (distributeNineResultDO != null){
                    List<DistributeNineResultDetailsDO> nineResultDetailsDOList = new ArrayList<>();
                    if (DeliveryTypeEnum.EARLY_MORNING.getState().equals(reqVO.getType())
                            || DeliveryTypeEnum.MORNING.getState().equals(reqVO.getType())){
                        nineResultDetailsDOList = BeanUtils.toBean(distributeList, DistributeNineResultDetailsDO.class, item -> {
                            item.setMorningIsSort(BatchEnableEnum.YES.getState());
                        });
                    } else if (DeliveryTypeEnum.NINE.getState().equals(reqVO.getType())) {
                        nineResultDetailsDOList = BeanUtils.toBean(distributeList, DistributeNineResultDetailsDO.class, item -> {
                            item.setNineIsSort(BatchEnableEnum.YES.getState());
                        });
                    }
                    distributeNineResultDetailsMapper.updateBatch(nineResultDetailsDOList);
                }else {
                    if (DeliveryTypeEnum.NINE.getState().equals(reqVO.getType())){
                        return;
                    }
                    List<DistributeMorningResultDetailsDO> morningResultDetailsDOList = BeanUtils.toBean(distributeList, DistributeMorningResultDetailsDO.class, item -> {
                        item.setIsSort(BatchEnableEnum.YES.getState());
                    });
                    distributeMorningResultDetailsMapper.updateBatch(morningResultDetailsDOList);
                }
            } else if (DeliveryTypeEnum.AFTERNOON.getState().equals(reqVO.getType())){
                List<DistributeAfternoonResultDetailsDO> afternoonResultDetailsDOList = BeanUtils.toBean(distributeList, DistributeAfternoonResultDetailsDO.class, item -> {
                    item.setIsSort(BatchEnableEnum.YES.getState());
                });
                distributeAfternoonResultDetailsMapper.updateBatch(afternoonResultDetailsDOList);
            }
        }
    }

    @Override
    public List<DistributeBranchLineVO> getDistributeBranchLine() {
        List<DistributeLineDO> list = distributeLineMapper.selectList();
        List<Integer> typeList = list.stream().map(DistributeLineDO::getType).sorted().distinct().toList();
        List<DistributeBranchLineVO> result = new ArrayList<>();
        for (Integer type : typeList) {
            DistributeBranchLineVO vo = new DistributeBranchLineVO();
            vo.setDistributeType(type);
            vo.setDescription(DeliveryTypeEnum.getByState(type));
            vo.setLines(list.stream().filter(item -> item.getType().equals(type)).map(DistributeLineDO::getBranchLine).sorted().distinct().toList());
            result.add(vo);
        }
        return result;
    }

}