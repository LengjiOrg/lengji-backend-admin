package cn.iocoder.yudao.module.pss.service.distributeline;

import cn.hutool.core.collection.CollUtil;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.dict.core.DictFrameworkUtils;
import cn.iocoder.yudao.framework.mybatis.core.query.MPJLambdaWrapperX;
import cn.iocoder.yudao.module.pss.controller.admin.distributeline.vo.DistributeBoxRespVO;
import cn.iocoder.yudao.module.pss.controller.admin.distributeline.vo.DistributeLinePageReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.distributeline.vo.DistributeLineRespVO;
import cn.iocoder.yudao.module.pss.controller.admin.distributeline.vo.DistributeLineSaveReqVO;
import cn.iocoder.yudao.module.pss.dal.dataobject.distributeline.DistributeLineDO;
import cn.iocoder.yudao.module.pss.dal.dataobject.distributenineresult.DistributeNineResultDO;
import cn.iocoder.yudao.module.pss.dal.dataobject.storeinfo.StoreInfoDO;
import cn.iocoder.yudao.module.pss.dal.mysql.distributeline.DistributeLineMapper;
import cn.iocoder.yudao.module.pss.dal.mysql.distributemorningresultdetails.DistributeMorningResultDetailsMapper;
import cn.iocoder.yudao.module.pss.dal.mysql.distributenineresult.DistributeNineResultMapper;
import cn.iocoder.yudao.module.pss.dal.mysql.distributenineresultdetails.DistributeNineResultDetailsMapper;
import cn.iocoder.yudao.module.pss.enums.DeliveryTypeEnum;
import cn.iocoder.yudao.module.system.api.user.AdminUserApi;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.pss.constants.ErrorCodeConstants.*;
import static cn.iocoder.yudao.module.pss.constants.PssConstants.DELIVERY_TYPE;
import static cn.iocoder.yudao.module.pss.constants.PssConstants.SOURCE_FLAG_DISTRIBUTE_LINE;
import static cn.iocoder.yudao.module.pss.utils.UserInfoUtil.fetchUserInfoMap;

/**
 * 配送线路 Service 实现类
 *
 * @author 超级管理员
 */
@Service
@Validated
public class DistributeLineServiceImpl implements DistributeLineService {

    @Resource
    private DistributeLineMapper distributeLineMapper;

    @Resource
    private AdminUserApi adminUserApi;

    @Resource
    private DistributeNineResultMapper distributeNineResultMapper;

    @Resource
    private DistributeNineResultDetailsMapper distributeNineResultDetailsMapper;

    @Resource
    private DistributeMorningResultDetailsMapper distributeMorningResultDetailsMapper;

    @Override
    public Integer createDistributeLine(DistributeLineSaveReqVO createReqVO) {
        // 校验同一配送类别下，不可有重复的门店编码
        validateDistributeLineDuplicate(createReqVO);
        // 插入
        DistributeLineDO distributeLine = BeanUtils.toBean(createReqVO, DistributeLineDO.class);
        distributeLine.setSourceFlag(SOURCE_FLAG_DISTRIBUTE_LINE);
        distributeLineMapper.insert(distributeLine);
        // 返回
        return distributeLine.getId();
    }

    private void validateDistributeLineDuplicate(DistributeLineSaveReqVO createReqVO) {
        List<DistributeLineDO> list = distributeLineMapper.selectList(DistributeLineDO::getStoreCode, createReqVO.getStoreCode());
        List<DistributeLineDO> lineDOList = list.stream().filter(item -> item.getType().equals(createReqVO.getType())).toList();
        if (CollUtil.isNotEmpty(lineDOList)){
            throw exception(DISTRIBUTE_LINE_EXISTS);
        }
        if (DeliveryTypeEnum.EARLY_MORNING.getState().equals(createReqVO.getType())
                || DeliveryTypeEnum.MORNING.getState().equals(createReqVO.getType())){
            List<DistributeLineDO> morningLineDOList = list.stream().filter(item -> item.getType().equals(DeliveryTypeEnum.EARLY_MORNING.getState())
                    || item.getType().equals(DeliveryTypeEnum.MORNING.getState())).toList();
            if (CollUtil.isNotEmpty(morningLineDOList)){
                throw exception(EARLY_MORNING_LINE_EXISTS);
            }
        }
    }

    @Override
    public void updateDistributeLine(DistributeLineSaveReqVO updateReqVO) {
        // 校验存在
        DistributeLineDO distributeLineDO = validateDistributeLineExists(updateReqVO.getId());
        // 校验同一配送类别下，不可有重复的门店编码
        if (!distributeLineDO.getType().equals(updateReqVO.getType()) ||
            !distributeLineDO.getStoreCode().equals(updateReqVO.getStoreCode())) {
            validateDistributeLineDuplicate(updateReqVO);
        }
        // 更新
        LambdaUpdateWrapper<DistributeLineDO> updateWrapper = new LambdaUpdateWrapper<DistributeLineDO>()
                .set(DistributeLineDO::getType, updateReqVO.getType())
                .set(DistributeLineDO::getBranchLine, updateReqVO.getBranchLine())
                .set(DistributeLineDO::getStoreCode, updateReqVO.getStoreCode())
                .set(DistributeLineDO::getDeliveryNo, updateReqVO.getDeliveryNo())
                .set(DistributeLineDO::getDepartSort, updateReqVO.getDepartSort())
                .set(DistributeLineDO::getLogisticsVehicleInfo, updateReqVO.getLogisticsVehicleInfo())
                .eq(DistributeLineDO::getId, updateReqVO.getId());
        distributeLineMapper.update(null, updateWrapper);
    }

    @Override
    public void deleteDistributeLine(Integer id) {
        // 校验存在
        validateDistributeLineExists(id);
        // 删除
        distributeLineMapper.deleteById(id);
    }

    private DistributeLineDO validateDistributeLineExists(Integer id) {
        DistributeLineDO distributeLineDO = distributeLineMapper.selectById(id);
        if (distributeLineDO == null) {
            throw exception(DISTRIBUTE_LINE_NOT_EXISTS);
        }
        return distributeLineDO;
    }

    @Override
    public DistributeLineRespVO getDistributeLine(Integer id) {
        PageResult<DistributeLineRespVO> result = this.getDistributeLinePage(new DistributeLinePageReqVO().setId(id));
        if (CollUtil.isEmpty(result.getList())){
            return null;
        }
        return result.getList().get(0);
    }

    @Override
    public PageResult<DistributeLineRespVO> getDistributeLinePage(DistributeLinePageReqVO pageReqVO) {
        MPJLambdaWrapperX<DistributeLineDO> wrapper = (MPJLambdaWrapperX<DistributeLineDO>) new MPJLambdaWrapperX<DistributeLineDO>()
                .leftJoin(StoreInfoDO.class, StoreInfoDO::getStoreCode, DistributeLineDO::getStoreCode)
                .eqIfPresent(DistributeLineDO::getId, pageReqVO.getId())
                .eqIfPresent(DistributeLineDO::getType, pageReqVO.getType())
                .eqIfPresent(DistributeLineDO::getBranchLine, pageReqVO.getBranchLine())
                .eqIfPresent(DistributeLineDO::getDeliveryNo, pageReqVO.getDeliveryNo())
                .eqIfPresent(DistributeLineDO::getDepartSort, pageReqVO.getDepartSort())
                .eqIfPresent(DistributeLineDO::getSourceFlag, pageReqVO.getSourceFlag())
                .likeIfExists(DistributeLineDO::getStoreCode, pageReqVO.getStoreCode())
                .likeIfExists(StoreInfoDO::getStoreName, pageReqVO.getStoreName())
                .likeIfExists(DistributeLineDO::getLogisticsVehicleInfo, pageReqVO.getLogisticsVehicleInfo())
                .selectAll(DistributeLineDO.class)
                .selectAs(StoreInfoDO::getStoreName, DistributeLineRespVO::getStoreName)
                .orderByAsc(DistributeLineDO::getType, DistributeLineDO::getBranchLine, DistributeLineDO::getDeliveryNo, DistributeLineDO::getDepartSort);
        PageResult<DistributeLineRespVO> result = distributeLineMapper.selectJoinPage(pageReqVO, DistributeLineRespVO.class, wrapper);
        if (CollUtil.isNotEmpty(result.getList())){
            Map<Long, String> userInfoMap = fetchUserInfoMap(result.getList(), DistributeLineRespVO::getCreator, DistributeLineRespVO::getUpdater, adminUserApi);
            for (DistributeLineRespVO respVO : result.getList()) {
                respVO.setTypeName(DictFrameworkUtils.parseDictDataLabel(DELIVERY_TYPE, respVO.getType()));
                respVO.setCreator(userInfoMap.get(Long.valueOf(respVO.getCreator())));
                respVO.setUpdater(userInfoMap.get(Long.valueOf(respVO.getUpdater())));
            }
        }
        return result;
    }

    @Override
    public List<DistributeBoxRespVO> calculateDistributeBox(String resultDate, Integer type) {
        List<DistributeBoxRespVO> result;
        try {
            DistributeNineResultDO distributeNineResultDO = distributeNineResultMapper.selectOne(DistributeNineResultDO::getResultDate, resultDate);
            if (distributeNineResultDO != null) {
                result = distributeNineResultDetailsMapper.calculateDistributeBox(resultDate, type);
            } else {
                result = distributeMorningResultDetailsMapper.calculateDistributeBox(resultDate, type);
            }
        } catch (Exception e) {
            throw new RuntimeException("查询早配盒子数量预估数据失败", e);
        }

        if (CollUtil.isEmpty(result)) {
            return result;
        }

        BigDecimal weight15 = new BigDecimal("15");
        BigDecimal weight20 = new BigDecimal("20");

        for (DistributeBoxRespVO respVO : result) {
            // DistributeWeight 判断
            if (BigDecimal.ZERO.compareTo(respVO.getDistributeWeight()) == 0) {
                respVO.setSauceBoxNum(0);
            } else {
                respVO.setSauceBoxNum(1);
            }

            // GreenBeansWeight 判断
            BigDecimal greenBeansWeight = respVO.getGreenBeansWeight();
            if (greenBeansWeight == null) {
                respVO.setGreenBeansBoxNum(0);
            } else if (greenBeansWeight.compareTo(weight20) > 0) {
                respVO.setGreenBeansBoxNum(2);
            } else if (greenBeansWeight.compareTo(weight15) >= 0) {
                respVO.setGreenBeansBoxNum(1);
            } else {
                respVO.setGreenBeansBoxNum(0);
            }
        }

        return result;
    }

}