package cn.iocoder.yudao.module.pss.service.distributeafternoonresultdetails;

import cn.hutool.core.collection.CollUtil;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.mybatis.core.query.MPJLambdaWrapperX;
import cn.iocoder.yudao.module.pss.controller.admin.distributeafternoonresultdetails.vo.DistributeAfternoonResultDetailsReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.distributeafternoonresultdetails.vo.DistributeAfternoonResultDetailsRespVO;
import cn.iocoder.yudao.module.pss.controller.admin.distributeafternoonresultdetails.vo.DistributeAfternoonResultDetailsSaveReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.distributeafternoonresultdetails.vo.DistributeAfternoonResultScaleRespVO;
import cn.iocoder.yudao.module.pss.dal.dataobject.distributeafternoonresult.DistributeAfternoonResultDO;
import cn.iocoder.yudao.module.pss.dal.dataobject.distributeafternoonresultdetails.DistributeAfternoonResultDetailsDO;
import cn.iocoder.yudao.module.pss.dal.dataobject.distributemorningresultdetails.DistributeMorningResultDetailsDO;
import cn.iocoder.yudao.module.pss.dal.dataobject.productinfo.ProductInfoDO;
import cn.iocoder.yudao.module.pss.dal.dataobject.storeinfo.StoreInfoDO;
import cn.iocoder.yudao.module.pss.dal.mysql.distributeafternoonresultdetails.DistributeAfternoonResultDetailsMapper;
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
import static cn.iocoder.yudao.module.pss.constants.ErrorCodeConstants.DISTRIBUTE_AFTERNOON_RESULT_DETAILS_NOT_EXISTS;
import static cn.iocoder.yudao.module.pss.utils.UserInfoUtil.fetchUserInfoMap;

/**
 * 午配结果明细 Service 实现类
 *
 * @author 超级管理员
 */
@Service
@Validated
public class DistributeAfternoonResultDetailsServiceImpl implements DistributeAfternoonResultDetailsService {

    @Resource
    private DistributeAfternoonResultDetailsMapper distributeAfternoonResultDetailsMapper;

    @Resource
    private AdminUserApi adminUserApi;

    @Override
    public Integer createDistributeAfternoonResultDetails(DistributeAfternoonResultDetailsSaveReqVO createReqVO) {
        // 插入
        DistributeAfternoonResultDetailsDO distributeAfternoonResultDetails = BeanUtils.toBean(createReqVO, DistributeAfternoonResultDetailsDO.class);
        distributeAfternoonResultDetailsMapper.insert(distributeAfternoonResultDetails);
        // 返回
        return distributeAfternoonResultDetails.getId();
    }

    @Override
    public void updateDistributeAfternoonResultDetails(DistributeAfternoonResultDetailsSaveReqVO updateReqVO) {
        // 校验存在
        validateDistributeAfternoonResultDetailsExists(updateReqVO.getId());
        // 更新
        DistributeAfternoonResultDetailsDO updateObj = BeanUtils.toBean(updateReqVO, DistributeAfternoonResultDetailsDO.class);
        distributeAfternoonResultDetailsMapper.updateById(updateObj);
    }

    @Override
    public void deleteDistributeAfternoonResultDetails(Integer id) {
        // 校验存在
        validateDistributeAfternoonResultDetailsExists(id);
        // 删除
        distributeAfternoonResultDetailsMapper.deleteById(id);
    }

    private void validateDistributeAfternoonResultDetailsExists(Integer id) {
        if (distributeAfternoonResultDetailsMapper.selectById(id) == null) {
            throw exception(DISTRIBUTE_AFTERNOON_RESULT_DETAILS_NOT_EXISTS);
        }
    }

    @Override
    public DistributeAfternoonResultDetailsRespVO getDistributeAfternoonResultDetails(Integer id) {
        List<DistributeAfternoonResultDetailsRespVO> result = this.getDistributeAfternoonResultDetailsList(new DistributeAfternoonResultDetailsReqVO().setId(id));
        if (CollUtil.isEmpty(result)){
            return null;
        }
        return result.get(0);
    }

    @Override
    public List<DistributeAfternoonResultDetailsRespVO> getDistributeAfternoonResultDetailsList(DistributeAfternoonResultDetailsReqVO reqVO) {
        MPJLambdaWrapper<DistributeAfternoonResultDetailsDO> queryWrapper = new MPJLambdaWrapperX<DistributeAfternoonResultDetailsDO>()
                .leftJoin(ProductInfoDO.class, ProductInfoDO::getProductCode, DistributeMorningResultDetailsDO::getProductCode)
                .leftJoin(StoreInfoDO.class, StoreInfoDO::getStoreCode, DistributeMorningResultDetailsDO::getStoreCode)
                .eqIfPresent(DistributeAfternoonResultDetailsDO::getId, reqVO.getId())
                .eqIfPresent(DistributeAfternoonResultDetailsDO::getResultNo, reqVO.getResultNo())
                .eqIfPresent(DistributeAfternoonResultDetailsDO::getArea, reqVO.getArea())
                .likeIfPresent(DistributeAfternoonResultDetailsDO::getProductCode, reqVO.getProductCode())
                .likeIfPresent(ProductInfoDO::getProductName, reqVO.getProductName())
                .likeIfPresent(DistributeAfternoonResultDetailsDO::getStoreCode, reqVO.getStoreCode())
                .likeIfPresent(StoreInfoDO::getStoreName, reqVO.getStoreName())
                .select(DistributeAfternoonResultDetailsDO::getId, DistributeAfternoonResultDetailsDO::getArea,
                        DistributeAfternoonResultDetailsDO::getStoreCode, DistributeAfternoonResultDetailsDO::getProductCode,
                        DistributeAfternoonResultDetailsDO::getPrice, DistributeAfternoonResultDetailsDO::getAllDayPlan,
                        DistributeAfternoonResultDetailsDO::getMorningResultAddStock, DistributeAfternoonResultDetailsDO::getElevenSales,
                        DistributeAfternoonResultDetailsDO::getAfternoonPlan, DistributeAfternoonResultDetailsDO::getPlanModify,
                        DistributeAfternoonResultDetailsDO::getAfternoonOrder, DistributeAfternoonResultDetailsDO::getAfternoonPlanIncludeOrder)
                .selectAs(ProductInfoDO::getProductName, DistributeAfternoonResultScaleRespVO::getProductName)
                .selectAs(StoreInfoDO::getStoreName, DistributeAfternoonResultScaleRespVO::getStoreName)
                .orderByAsc(DistributeMorningResultDetailsDO::getId);
        return distributeAfternoonResultDetailsMapper.selectJoinList(DistributeAfternoonResultDetailsRespVO.class, queryWrapper);
    }

    @Override
    public PageResult<DistributeAfternoonResultScaleRespVO> getDistributeAfternoonResultDetailsPage(DistributeAfternoonResultDetailsReqVO reqVO) {
        MPJLambdaWrapper<DistributeAfternoonResultDetailsDO> queryWrapper = new MPJLambdaWrapperX<DistributeAfternoonResultDetailsDO>()
                .leftJoin(DistributeAfternoonResultDO.class, DistributeAfternoonResultDO::getResultNo, DistributeAfternoonResultDetailsDO::getResultNo)
                .leftJoin(ProductInfoDO.class, ProductInfoDO::getProductCode, DistributeMorningResultDetailsDO::getProductCode)
                .leftJoin(StoreInfoDO.class, StoreInfoDO::getStoreCode, DistributeMorningResultDetailsDO::getStoreCode)
                .eqIfPresent(DistributeAfternoonResultDetailsDO::getId, reqVO.getId())
                .eqIfPresent(DistributeAfternoonResultDetailsDO::getResultNo, reqVO.getResultNo())
                .eqIfPresent(DistributeAfternoonResultDO::getResultDate, reqVO.getResultDate())
                .eqIfPresent(DistributeAfternoonResultDetailsDO::getArea, reqVO.getArea())
                .likeIfPresent(DistributeAfternoonResultDetailsDO::getProductCode, reqVO.getProductCode())
                .likeIfPresent(ProductInfoDO::getProductName, reqVO.getProductName())
                .likeIfPresent(DistributeAfternoonResultDetailsDO::getStoreCode, reqVO.getStoreCode())
                .likeIfPresent(StoreInfoDO::getStoreName, reqVO.getStoreName())
                .eqIfPresent(DistributeAfternoonResultDetailsDO::getIsSort, reqVO.getIsSort())
                .eqIfPresent(DistributeAfternoonResultDetailsDO::getIsDistribute, reqVO.getIsDistribute())
                .select(DistributeAfternoonResultDetailsDO::getStoreCode, DistributeAfternoonResultDetailsDO::getProductCode,
                        DistributeAfternoonResultDetailsDO::getPrice, DistributeAfternoonResultDetailsDO::getAfternoonPlanIncludeOrder,
                        DistributeAfternoonResultDetailsDO::getIsSort, DistributeAfternoonResultDetailsDO::getActualWeight,
                        DistributeAfternoonResultDetailsDO::getOperatorId, DistributeAfternoonResultDetailsDO::getScaleCode,
                        DistributeAfternoonResultDetailsDO::getIsDistribute)
                .selectAs(ProductInfoDO::getProductName, DistributeAfternoonResultScaleRespVO::getProductName)
                .selectAs(ProductInfoDO::getProductCheck, DistributeAfternoonResultScaleRespVO::getProductCheck)
                .selectAs(StoreInfoDO::getStoreName, DistributeAfternoonResultScaleRespVO::getStoreName)
                .orderByAsc(DistributeMorningResultDetailsDO::getId);
        PageResult<DistributeAfternoonResultScaleRespVO> result = distributeAfternoonResultDetailsMapper.selectJoinPage(reqVO, DistributeAfternoonResultScaleRespVO.class, queryWrapper);
        if (CollUtil.isNotEmpty(result.getList())){
            Map<Long, String> userInfoMap = fetchUserInfoMap(result.getList(), DistributeAfternoonResultScaleRespVO::getOperatorId, DistributeAfternoonResultScaleRespVO::getOperatorId, adminUserApi);
            for (DistributeAfternoonResultScaleRespVO respVO : result.getList()) {
                if (StringUtils.isNotEmpty(respVO.getOperatorId())){
                    respVO.setOperatorName(userInfoMap.get(Long.valueOf(respVO.getOperatorId())));
                }
                respVO.setIsSortName(BatchEnableEnum.getByState(respVO.getIsSort()));
                respVO.setIsDistributeName(BatchEnableEnum.getByState(respVO.getIsDistribute()));
                respVO.setType(DeliveryTypeEnum.AFTERNOON.getState());
            }
        }
        return result;
    }

}