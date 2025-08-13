package cn.iocoder.yudao.module.pss.service.distributemorningresultdetails;

import cn.hutool.core.collection.CollUtil;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.mybatis.core.query.MPJLambdaWrapperX;
import cn.iocoder.yudao.module.pss.controller.admin.distributemorningresultdetails.vo.DistributeMorningResultDetailsReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.distributemorningresultdetails.vo.DistributeMorningResultDetailsRespVO;
import cn.iocoder.yudao.module.pss.controller.admin.distributemorningresultdetails.vo.DistributeMorningResultDetailsSaveReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.distributemorningresultdetails.vo.DistributeMorningResultScaleRespVO;
import cn.iocoder.yudao.module.pss.dal.dataobject.distributemorningresult.DistributeMorningResultDO;
import cn.iocoder.yudao.module.pss.dal.dataobject.distributemorningresultdetails.DistributeMorningResultDetailsDO;
import cn.iocoder.yudao.module.pss.dal.dataobject.distributenineresult.DistributeNineResultDO;
import cn.iocoder.yudao.module.pss.dal.dataobject.distributenineresultdetails.DistributeNineResultDetailsDO;
import cn.iocoder.yudao.module.pss.dal.dataobject.productinfo.ProductInfoDO;
import cn.iocoder.yudao.module.pss.dal.dataobject.storeinfo.StoreInfoDO;
import cn.iocoder.yudao.module.pss.dal.mysql.distributemorningresultdetails.DistributeMorningResultDetailsMapper;
import cn.iocoder.yudao.module.pss.dal.mysql.distributenineresult.DistributeNineResultMapper;
import cn.iocoder.yudao.module.pss.dal.mysql.distributenineresultdetails.DistributeNineResultDetailsMapper;
import cn.iocoder.yudao.module.pss.enums.BatchEnableEnum;
import cn.iocoder.yudao.module.pss.enums.DeliveryTypeEnum;
import cn.iocoder.yudao.module.system.api.user.AdminUserApi;
import com.github.yulichang.wrapper.MPJLambdaWrapper;
import jakarta.annotation.Resource;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.util.List;
import java.util.Map;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.pss.constants.ErrorCodeConstants.DISTRIBUTE_MORNING_RESULT_DETAILS_NOT_EXISTS;
import static cn.iocoder.yudao.module.pss.utils.UserInfoUtil.fetchUserInfoMap;

/**
 * 早配结果明细 Service 实现类
 *
 * @author 超级管理员
 */
@Service
@Validated
public class DistributeMorningResultDetailsServiceImpl implements DistributeMorningResultDetailsService {

    @Resource
    private DistributeMorningResultDetailsMapper distributeMorningResultDetailsMapper;

    @Resource
    private DistributeNineResultDetailsMapper distributeNineResultDetailsMapper;

    @Resource
    private DistributeNineResultMapper distributeNineResultMapper;

    @Resource
    private AdminUserApi adminUserApi;

    @Override
    public Integer createDistributeMorningResultDetails(DistributeMorningResultDetailsSaveReqVO createReqVO) {
        // 插入
        DistributeMorningResultDetailsDO distributeMorningResultDetails = BeanUtils.toBean(createReqVO, DistributeMorningResultDetailsDO.class);
        distributeMorningResultDetailsMapper.insert(distributeMorningResultDetails);
        // 返回
        return distributeMorningResultDetails.getId();
    }

    @Override
    public void updateDistributeMorningResultDetails(DistributeMorningResultDetailsSaveReqVO updateReqVO) {
        // 校验存在
        validateDistributeMorningResultDetailsExists(updateReqVO.getId());
        // 更新
        DistributeMorningResultDetailsDO updateObj = BeanUtils.toBean(updateReqVO, DistributeMorningResultDetailsDO.class);
        distributeMorningResultDetailsMapper.updateById(updateObj);
    }

    @Override
    public void deleteDistributeMorningResultDetails(Integer id) {
        // 校验存在
        validateDistributeMorningResultDetailsExists(id);
        // 删除
        distributeMorningResultDetailsMapper.deleteById(id);
    }

    private void validateDistributeMorningResultDetailsExists(Integer id) {
        if (distributeMorningResultDetailsMapper.selectById(id) == null) {
            throw exception(DISTRIBUTE_MORNING_RESULT_DETAILS_NOT_EXISTS);
        }
    }

    @Override
    public DistributeMorningResultDetailsRespVO getDistributeMorningResultDetails(Integer id) {
        List<DistributeMorningResultDetailsRespVO> result = this.getDistributeMorningResultDetailsList(new DistributeMorningResultDetailsReqVO().setId(id));
        if (CollUtil.isEmpty(result)){
            return null;
        }
        return result.get(0);
    }

    @Override
    public List<DistributeMorningResultDetailsRespVO> getDistributeMorningResultDetailsList(DistributeMorningResultDetailsReqVO reqVO) {
        MPJLambdaWrapper<DistributeMorningResultDetailsDO> queryWrapper = new MPJLambdaWrapperX<DistributeMorningResultDetailsDO>()
                .leftJoin(DistributeMorningResultDO.class, DistributeMorningResultDO::getResultNo, DistributeMorningResultDetailsDO::getResultNo)
                .leftJoin(ProductInfoDO.class, ProductInfoDO::getProductCode, DistributeMorningResultDetailsDO::getProductCode)
                .leftJoin(StoreInfoDO.class, StoreInfoDO::getStoreCode, DistributeMorningResultDetailsDO::getStoreCode)
                .eqIfPresent(DistributeMorningResultDetailsDO::getId, reqVO.getId())
                .eqIfPresent(DistributeMorningResultDetailsDO::getResultNo, reqVO.getResultNo())
                .eqIfPresent(DistributeMorningResultDO::getResultDate, reqVO.getResultDate())
                .eqIfPresent(DistributeMorningResultDetailsDO::getArea, reqVO.getArea())
                .likeIfPresent(DistributeMorningResultDetailsDO::getProductCode, reqVO.getProductCode())
                .likeIfPresent(ProductInfoDO::getProductName, reqVO.getProductName())
                .likeIfPresent(DistributeMorningResultDetailsDO::getStoreCode, reqVO.getStoreCode())
                .likeIfPresent(StoreInfoDO::getStoreName, reqVO.getStoreName())
                .select(DistributeMorningResultDetailsDO::getId, DistributeMorningResultDetailsDO::getArea, DistributeMorningResultDetailsDO::getStoreCode,
                        DistributeMorningResultDetailsDO::getProductCode, DistributeMorningResultDetailsDO::getPrice, DistributeMorningResultDetailsDO::getAllDayPlan,
                        DistributeMorningResultDetailsDO::getMorningPlan, DistributeMorningResultDetailsDO::getStoreStock, DistributeMorningResultDetailsDO::getAfternoonStock,
                        DistributeMorningResultDetailsDO::getMorningPlanExcludeStock, DistributeMorningResultDetailsDO::getPlanModify, DistributeMorningResultDetailsDO::getNextDayOrder,
                        DistributeMorningResultDetailsDO::getMorningPlanIncludeOrder)
                .selectAs(ProductInfoDO::getProductName, DistributeMorningResultDetailsRespVO::getProductName)
                .selectAs(ProductInfoDO::getSaleAmount, DistributeMorningResultDetailsRespVO::getPrice)
                .selectAs(ProductInfoDO::getDeliveryLeastWeight, DistributeMorningResultDetailsRespVO::getDeliveryLeastWeight)
                .selectAs(StoreInfoDO::getStoreName, DistributeMorningResultDetailsRespVO::getStoreName)
                .orderByAsc(DistributeMorningResultDetailsDO::getId);
        return distributeMorningResultDetailsMapper.selectJoinList(DistributeMorningResultDetailsRespVO.class, queryWrapper);
    }

    @Override
    public PageResult<DistributeMorningResultScaleRespVO> getDistributeMorningResultDetailsPage(DistributeMorningResultDetailsReqVO reqVO) {
        PageResult<DistributeMorningResultScaleRespVO> result = new PageResult<>();
        DistributeNineResultDO distributeNineResultDO = distributeNineResultMapper.selectOne(DistributeNineResultDO::getResultDate, reqVO.getResultDate());
        if (distributeNineResultDO != null){
            MPJLambdaWrapper<DistributeNineResultDetailsDO> queryWrapper = new MPJLambdaWrapperX<DistributeNineResultDetailsDO>()
                    .leftJoin(DistributeNineResultDO.class, DistributeNineResultDO::getResultNo, DistributeNineResultDetailsDO::getResultNo)
                    .leftJoin(ProductInfoDO.class, ProductInfoDO::getProductCode, DistributeNineResultDetailsDO::getProductCode)
                    .leftJoin(StoreInfoDO.class, StoreInfoDO::getStoreCode, DistributeNineResultDetailsDO::getStoreCode)
                    .eqIfPresent(DistributeNineResultDetailsDO::getId, reqVO.getId())
                    .eqIfPresent(DistributeNineResultDetailsDO::getResultNo, reqVO.getResultNo())
                    .eqIfPresent(DistributeNineResultDO::getResultDate, reqVO.getResultDate())
                    .likeIfPresent(DistributeNineResultDetailsDO::getProductCode, reqVO.getProductCode())
                    .likeIfPresent(ProductInfoDO::getProductName, reqVO.getProductName())
                    .likeIfPresent(DistributeNineResultDetailsDO::getStoreCode, reqVO.getStoreCode())
                    .likeIfPresent(StoreInfoDO::getStoreName, reqVO.getStoreName())
                    .eqIfPresent(DistributeNineResultDetailsDO::getMorningIsSort, reqVO.getIsSort())
                    .eqIfPresent(DistributeNineResultDetailsDO::getMorningIsDistribute, reqVO.getIsDistribute())
                    .select(DistributeNineResultDetailsDO::getStoreCode, DistributeNineResultDetailsDO::getProductCode,
                            DistributeNineResultDetailsDO::getPrice, DistributeNineResultDetailsDO::getMorningPlanIncludeOrder)
                    .selectAs(DistributeNineResultDetailsDO::getMorningIsSort, DistributeMorningResultScaleRespVO::getIsSort)
                    .selectAs(DistributeNineResultDetailsDO::getMorningActualWeight, DistributeMorningResultScaleRespVO::getActualWeight)
                    .selectAs(DistributeNineResultDetailsDO::getMorningOperatorId, DistributeMorningResultScaleRespVO::getOperatorId)
                    .selectAs(DistributeNineResultDetailsDO::getMorningScaleCode, DistributeMorningResultScaleRespVO::getScaleCode)
                    .selectAs(DistributeNineResultDetailsDO::getMorningIsDistribute, DistributeMorningResultScaleRespVO::getIsDistribute)
                    .selectAs(ProductInfoDO::getProductName, DistributeMorningResultScaleRespVO::getProductName)
                    .selectAs(ProductInfoDO::getSaleAmount, DistributeMorningResultScaleRespVO::getPrice)
                    .selectAs(ProductInfoDO::getProductCheck, DistributeMorningResultScaleRespVO::getProductCheck)
                    .selectAs(StoreInfoDO::getStoreName, DistributeMorningResultScaleRespVO::getStoreName)
                    .orderByAsc(DistributeNineResultDetailsDO::getId);
            result = distributeNineResultDetailsMapper.selectJoinPage(reqVO, DistributeMorningResultScaleRespVO.class, queryWrapper);
        }else{
            MPJLambdaWrapper<DistributeMorningResultDetailsDO> queryWrapper = new MPJLambdaWrapperX<DistributeMorningResultDetailsDO>()
                    .leftJoin(DistributeMorningResultDO.class, DistributeMorningResultDO::getResultNo, DistributeMorningResultDetailsDO::getResultNo)
                    .leftJoin(ProductInfoDO.class, ProductInfoDO::getProductCode, DistributeMorningResultDetailsDO::getProductCode)
                    .leftJoin(StoreInfoDO.class, StoreInfoDO::getStoreCode, DistributeMorningResultDetailsDO::getStoreCode)
                    .eqIfPresent(DistributeMorningResultDetailsDO::getId, reqVO.getId())
                    .eqIfPresent(DistributeMorningResultDetailsDO::getResultNo, reqVO.getResultNo())
                    .eqIfPresent(DistributeMorningResultDO::getResultDate, reqVO.getResultDate())
                    .eqIfPresent(DistributeMorningResultDetailsDO::getArea, reqVO.getArea())
                    .likeIfPresent(DistributeMorningResultDetailsDO::getProductCode, reqVO.getProductCode())
                    .likeIfPresent(ProductInfoDO::getProductName, reqVO.getProductName())
                    .likeIfPresent(DistributeMorningResultDetailsDO::getStoreCode, reqVO.getStoreCode())
                    .likeIfPresent(StoreInfoDO::getStoreName, reqVO.getStoreName())
                    .eqIfPresent(DistributeMorningResultDetailsDO::getIsSort, reqVO.getIsSort())
                    .eqIfPresent(DistributeMorningResultDetailsDO::getIsDistribute, reqVO.getIsDistribute())
                    .select(DistributeMorningResultDetailsDO::getStoreCode, DistributeMorningResultDetailsDO::getProductCode,
                            DistributeMorningResultDetailsDO::getPrice, DistributeMorningResultDetailsDO::getMorningPlanIncludeOrder,
                            DistributeMorningResultDetailsDO::getIsSort, DistributeMorningResultDetailsDO::getActualWeight,
                            DistributeMorningResultDetailsDO::getOperatorId, DistributeMorningResultDetailsDO::getScaleCode,
                            DistributeMorningResultDetailsDO::getIsDistribute)
                    .selectAs(ProductInfoDO::getProductName, DistributeMorningResultScaleRespVO::getProductName)
                    .selectAs(ProductInfoDO::getSaleAmount, DistributeMorningResultScaleRespVO::getPrice)
                    .selectAs(ProductInfoDO::getProductCheck, DistributeMorningResultScaleRespVO::getProductCheck)
                    .selectAs(StoreInfoDO::getStoreName, DistributeMorningResultScaleRespVO::getStoreName)
                    .orderByAsc(DistributeMorningResultDetailsDO::getId);
            result = distributeMorningResultDetailsMapper.selectJoinPage(reqVO, DistributeMorningResultScaleRespVO.class, queryWrapper);
        }
        if (CollUtil.isNotEmpty(result.getList())){
            Map<Long, String> userInfoMap = fetchUserInfoMap(result.getList(), DistributeMorningResultScaleRespVO::getOperatorId, DistributeMorningResultScaleRespVO::getOperatorId, adminUserApi);
            for (DistributeMorningResultScaleRespVO respVO : result.getList()) {
                if (StringUtils.isNotEmpty(respVO.getOperatorId())){
                    respVO.setOperatorName(userInfoMap.get(Long.valueOf(respVO.getOperatorId())));
                }
                respVO.setIsSortName(BatchEnableEnum.getByState(respVO.getIsSort()));
                respVO.setIsDistributeName(BatchEnableEnum.getByState(respVO.getIsDistribute()));
                respVO.setType(DeliveryTypeEnum.MORNING.getState());
            }
        }
        return result;
    }

}