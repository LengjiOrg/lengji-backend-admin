package cn.iocoder.yudao.module.pss.service.distributepackageplan;

import cn.hutool.core.collection.CollUtil;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.mybatis.core.query.MPJLambdaWrapperX;
import cn.iocoder.yudao.module.pss.controller.admin.distributepackageplan.vo.DistributePackagePlanReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.distributepackageplan.vo.DistributePackagePlanRespVO;
import cn.iocoder.yudao.module.pss.controller.admin.distributepackageplan.vo.DistributePackagePlanSaveReqVO;
import cn.iocoder.yudao.module.pss.dal.dataobject.distributepackageplan.DistributePackagePlanDO;
import cn.iocoder.yudao.module.pss.dal.dataobject.productinfo.ProductInfoDO;
import cn.iocoder.yudao.module.pss.dal.mysql.distributepackageplan.DistributePackagePlanMapper;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.util.List;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.pss.constants.ErrorCodeConstants.DISTRIBUTE_PACKAGE_PLAN_NOT_EXISTS;

/**
 * 早配结果包装计划 Service 实现类
 *
 * @author 超级管理员
 */
@Service
@Validated
public class DistributePackagePlanServiceImpl implements DistributePackagePlanService {

    @Resource
    private DistributePackagePlanMapper distributePackagePlanMapper;

    @Override
    public Integer createDistributePackagePlan(DistributePackagePlanSaveReqVO createReqVO) {
        // 插入
        DistributePackagePlanDO distributePackagePlan = BeanUtils.toBean(createReqVO, DistributePackagePlanDO.class);
        distributePackagePlanMapper.insert(distributePackagePlan);
        // 返回
        return distributePackagePlan.getId();
    }

    @Override
    public void updateDistributePackagePlan(DistributePackagePlanSaveReqVO updateReqVO) {
        // 校验存在
        validateDistributePackagePlanExists(updateReqVO.getId());
        // 更新
        DistributePackagePlanDO updateObj = BeanUtils.toBean(updateReqVO, DistributePackagePlanDO.class);
        distributePackagePlanMapper.updateById(updateObj);
    }

    @Override
    public void deleteDistributePackagePlan(Integer id) {
        // 校验存在
        validateDistributePackagePlanExists(id);
        // 删除
        distributePackagePlanMapper.deleteById(id);
    }

    private void validateDistributePackagePlanExists(Integer id) {
        if (distributePackagePlanMapper.selectById(id) == null) {
            throw exception(DISTRIBUTE_PACKAGE_PLAN_NOT_EXISTS);
        }
    }

    @Override
    public DistributePackagePlanRespVO getDistributePackagePlan(Integer id) {
        List<DistributePackagePlanRespVO> result = this.getDistributePackagePlanList(new DistributePackagePlanReqVO().setId(id));
        if (CollUtil.isEmpty(result)){
            return null;
        }
        return result.get(0);
    }

    @Override
    public List<DistributePackagePlanRespVO> getDistributePackagePlanList(DistributePackagePlanReqVO reqVO) {
        MPJLambdaWrapperX<DistributePackagePlanDO> wrapper = new MPJLambdaWrapperX<DistributePackagePlanDO>()
                .leftJoin(ProductInfoDO.class, ProductInfoDO::getProductCode, DistributePackagePlanDO::getProductCode)
                .selectAll(DistributePackagePlanDO.class)
                .selectAs(ProductInfoDO::getProductName, DistributePackagePlanRespVO::getProductName)
                .eqIfPresent(DistributePackagePlanDO::getId, reqVO.getId())
                .eqIfPresent(DistributePackagePlanDO::getResultNo, reqVO.getMorningResultNo());
        return distributePackagePlanMapper.selectJoinList(DistributePackagePlanRespVO.class, wrapper);
    }

}