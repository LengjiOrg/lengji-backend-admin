package cn.iocoder.yudao.module.pss.service.distributenineresultdetails;

import cn.hutool.core.collection.CollUtil;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.mybatis.core.query.MPJLambdaWrapperX;
import cn.iocoder.yudao.module.pss.controller.admin.distributenineresultdetails.vo.DistributeNineResultDetailsReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.distributenineresultdetails.vo.DistributeNineResultDetailsRespVO;
import cn.iocoder.yudao.module.pss.controller.admin.distributenineresultdetails.vo.DistributeNineResultDetailsSaveReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.distributenineresultdetails.vo.DistributeNineResultScaleRespVO;
import cn.iocoder.yudao.module.pss.dal.dataobject.distributenineresult.DistributeNineResultDO;
import cn.iocoder.yudao.module.pss.dal.dataobject.distributenineresultdetails.DistributeNineResultDetailsDO;
import cn.iocoder.yudao.module.pss.dal.dataobject.productinfo.ProductInfoDO;
import cn.iocoder.yudao.module.pss.dal.dataobject.storeinfo.StoreInfoDO;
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
import static cn.iocoder.yudao.module.pss.constants.ErrorCodeConstants.DISTRIBUTE_NINE_RESULT_DETAILS_NOT_EXISTS;
import static cn.iocoder.yudao.module.pss.utils.UserInfoUtil.fetchUserInfoMap;

/**
 * 九点配结果明细 Service 实现类
 *
 * @author 超级管理员
 */
@Service
@Validated
public class DistributeNineResultDetailsServiceImpl implements DistributeNineResultDetailsService {

    @Resource
    private DistributeNineResultDetailsMapper distributeNineResultDetailsMapper;

    @Resource
    private AdminUserApi adminUserApi;

    @Override
    public Integer createDistributeNineResultDetails(DistributeNineResultDetailsSaveReqVO createReqVO) {
        // 插入
        DistributeNineResultDetailsDO distributeNineResultDetails = BeanUtils.toBean(createReqVO, DistributeNineResultDetailsDO.class);
        distributeNineResultDetailsMapper.insert(distributeNineResultDetails);
        // 返回
        return distributeNineResultDetails.getId();
    }

    @Override
    public void updateDistributeNineResultDetails(DistributeNineResultDetailsSaveReqVO updateReqVO) {
        // 校验存在
        validateDistributeNineResultDetailsExists(updateReqVO.getId());
        // 更新
        DistributeNineResultDetailsDO updateObj = BeanUtils.toBean(updateReqVO, DistributeNineResultDetailsDO.class);
        distributeNineResultDetailsMapper.updateById(updateObj);
    }

    @Override
    public void deleteDistributeNineResultDetails(Integer id) {
        // 校验存在
        validateDistributeNineResultDetailsExists(id);
        // 删除
        distributeNineResultDetailsMapper.deleteById(id);
    }

    private void validateDistributeNineResultDetailsExists(Integer id) {
        if (distributeNineResultDetailsMapper.selectById(id) == null) {
            throw exception(DISTRIBUTE_NINE_RESULT_DETAILS_NOT_EXISTS);
        }
    }

    @Override
    public DistributeNineResultDetailsRespVO getDistributeNineResultDetails(Integer id) {
        List<DistributeNineResultDetailsRespVO> result = this.getDistributeNineResultDetailsList(new DistributeNineResultDetailsReqVO().setId(id));
        if (CollUtil.isEmpty(result)){
            return null;
        }
        return result.get(0);
    }

    @Override
    public List<DistributeNineResultDetailsRespVO> getDistributeNineResultDetailsList(DistributeNineResultDetailsReqVO reqVO) {
        MPJLambdaWrapper<DistributeNineResultDetailsDO> wrapper = new MPJLambdaWrapperX<DistributeNineResultDetailsDO>()
                .leftJoin(ProductInfoDO.class, ProductInfoDO::getProductCode, DistributeNineResultDetailsDO::getProductCode)
                .leftJoin(StoreInfoDO.class, StoreInfoDO::getStoreCode, DistributeNineResultDetailsDO::getStoreCode)
                .eqIfPresent(DistributeNineResultDetailsDO::getId, reqVO.getId())
                .eqIfPresent(DistributeNineResultDetailsDO::getResultNo, reqVO.getResultNo())
                .likeIfPresent(DistributeNineResultDetailsDO::getProductCode, reqVO.getProductCode())
                .likeIfPresent(ProductInfoDO::getProductName, reqVO.getProductName())
                .likeIfPresent(DistributeNineResultDetailsDO::getStoreCode, reqVO.getStoreCode())
                .likeIfPresent(StoreInfoDO::getStoreName, reqVO.getStoreName())
                .select(DistributeNineResultDetailsDO::getStoreCode, DistributeNineResultDetailsDO::getProductCode,
                        DistributeNineResultDetailsDO::getPrice, DistributeNineResultDetailsDO::getId,
                        DistributeNineResultDetailsDO::getMorningPlanAfterModify, DistributeNineResultDetailsDO::getNewStorePlan,
                        DistributeNineResultDetailsDO::getDistributeRatio, DistributeNineResultDetailsDO::getTotalOrder,
                        DistributeNineResultDetailsDO::getMorningPlanIncludeOrder, DistributeNineResultDetailsDO::getNinePlan,
                        DistributeNineResultDetailsDO::getMinimumWeight)
                .selectAs(ProductInfoDO::getProductName, DistributeNineResultScaleRespVO::getProductName)
                .selectAs(StoreInfoDO::getStoreName, DistributeNineResultScaleRespVO::getStoreName);
        return distributeNineResultDetailsMapper.selectJoinList(DistributeNineResultDetailsRespVO.class, wrapper);
    }

    @Override
    public PageResult<DistributeNineResultScaleRespVO> getDistributeNineResultDetailsPage(DistributeNineResultDetailsReqVO reqVO) {
        MPJLambdaWrapper<DistributeNineResultDetailsDO> wrapper = new MPJLambdaWrapperX<DistributeNineResultDetailsDO>()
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
                .eqIfPresent(DistributeNineResultDetailsDO::getNineIsSort, reqVO.getIsSort())
                .eqIfPresent(DistributeNineResultDetailsDO::getNineIsDistribute, reqVO.getIsDistribute())
                .select(DistributeNineResultDetailsDO::getStoreCode, DistributeNineResultDetailsDO::getProductCode,
                        DistributeNineResultDetailsDO::getPrice, DistributeNineResultDetailsDO::getNinePlan)
                .selectAs(DistributeNineResultDetailsDO::getNineIsSort, DistributeNineResultScaleRespVO::getIsSort)
                .selectAs(DistributeNineResultDetailsDO::getNineActualWeight, DistributeNineResultScaleRespVO::getActualWeight)
                .selectAs(DistributeNineResultDetailsDO::getNineOperatorId, DistributeNineResultScaleRespVO::getOperatorId)
                .selectAs(DistributeNineResultDetailsDO::getNineScaleCode, DistributeNineResultScaleRespVO::getScaleCode)
                .selectAs(DistributeNineResultDetailsDO::getNineIsDistribute, DistributeNineResultScaleRespVO::getIsDistribute)
                .selectAs(ProductInfoDO::getProductName, DistributeNineResultScaleRespVO::getProductName)
                .selectAs(ProductInfoDO::getProductCheck, DistributeNineResultScaleRespVO::getProductCheck)
                .selectAs(StoreInfoDO::getStoreName, DistributeNineResultScaleRespVO::getStoreName);
        PageResult<DistributeNineResultScaleRespVO> result = distributeNineResultDetailsMapper.selectJoinPage(reqVO, DistributeNineResultScaleRespVO.class, wrapper);
        if (CollUtil.isNotEmpty(result.getList())){
            Map<Long, String> userInfoMap = fetchUserInfoMap(result.getList(), DistributeNineResultScaleRespVO::getOperatorId, DistributeNineResultScaleRespVO::getOperatorId, adminUserApi);
            for (DistributeNineResultScaleRespVO respVO : result.getList()) {
                if (StringUtils.isNotEmpty(respVO.getOperatorId())){
                    respVO.setOperatorName(userInfoMap.get(Long.valueOf(respVO.getOperatorId())));
                }
                respVO.setIsSortName(BatchEnableEnum.getByState(respVO.getIsSort()));
                respVO.setIsDistributeName(BatchEnableEnum.getByState(respVO.getIsDistribute()));
                respVO.setType(DeliveryTypeEnum.NINE.getState());
            }
        }
        return result;
    }

}