package cn.iocoder.yudao.module.pss.service.productionrequisitionplandetails;

import cn.hutool.core.collection.CollUtil;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.mybatis.core.query.MPJLambdaWrapperX;
import cn.iocoder.yudao.module.pss.controller.admin.productionrequisitionplandetails.vo.ProductionRequisitionPlanDetailsReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.productionrequisitionplandetails.vo.ProductionRequisitionPlanDetailsRespVO;
import cn.iocoder.yudao.module.pss.controller.admin.productionrequisitionplandetails.vo.ProductionRequisitionPlanDetailsSaveReqVO;
import cn.iocoder.yudao.module.pss.dal.dataobject.material.MaterialDO;
import cn.iocoder.yudao.module.pss.dal.dataobject.productionrequisitionplandetails.ProductionRequisitionPlanDetailsDO;
import cn.iocoder.yudao.module.pss.dal.mysql.productionrequisitionplandetails.ProductionRequisitionPlanDetailsMapper;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.util.List;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.pss.constants.ErrorCodeConstants.PRODUCTION_REQUISITION_PLAN_DETAILS_NOT_EXISTS;

/**
 * 原材料领用计划详情 Service 实现类
 *
 * @author 超级管理员
 */
@Service
@Validated
public class ProductionRequisitionPlanDetailsServiceImpl implements ProductionRequisitionPlanDetailsService {

    @Resource
    private ProductionRequisitionPlanDetailsMapper productionRequisitionPlanDetailsMapper;

    @Override
    public Integer createProductionRequisitionPlanDetails(ProductionRequisitionPlanDetailsSaveReqVO createReqVO) {
        // 插入
        ProductionRequisitionPlanDetailsDO productionRequisitionPlanDetails = BeanUtils.toBean(createReqVO, ProductionRequisitionPlanDetailsDO.class);
        productionRequisitionPlanDetailsMapper.insert(productionRequisitionPlanDetails);
        // 返回
        return productionRequisitionPlanDetails.getId();
    }

    @Override
    public void updateProductionRequisitionPlanDetails(ProductionRequisitionPlanDetailsSaveReqVO updateReqVO) {
        // 校验存在
        validateProductionRequisitionPlanDetailsExists(updateReqVO.getId());
        // 更新
        ProductionRequisitionPlanDetailsDO updateObj = BeanUtils.toBean(updateReqVO, ProductionRequisitionPlanDetailsDO.class);
        productionRequisitionPlanDetailsMapper.updateById(updateObj);
    }

    @Override
    public void deleteProductionRequisitionPlanDetails(Integer id) {
        // 校验存在
        validateProductionRequisitionPlanDetailsExists(id);
        // 删除
        productionRequisitionPlanDetailsMapper.deleteById(id);
    }

    private void validateProductionRequisitionPlanDetailsExists(Integer id) {
        if (productionRequisitionPlanDetailsMapper.selectById(id) == null) {
            throw exception(PRODUCTION_REQUISITION_PLAN_DETAILS_NOT_EXISTS);
        }
    }

    @Override
    public ProductionRequisitionPlanDetailsRespVO getProductionRequisitionPlanDetails(Integer id) {
        List<ProductionRequisitionPlanDetailsRespVO> respVOList = this.getProductionRequisitionPlanDetailsList(new ProductionRequisitionPlanDetailsReqVO().setId(id));
        if (CollUtil.isEmpty(respVOList)){
            return null;
        }
        return respVOList.get(0);
    }

    @Override
    public List<ProductionRequisitionPlanDetailsRespVO> getProductionRequisitionPlanDetailsList(ProductionRequisitionPlanDetailsReqVO reqVO) {
        MPJLambdaWrapperX<ProductionRequisitionPlanDetailsDO> wrapper = new MPJLambdaWrapperX<>();
        wrapper.leftJoin(MaterialDO.class, MaterialDO::getCode, ProductionRequisitionPlanDetailsDO::getProductCode)
                .eqIfPresent(ProductionRequisitionPlanDetailsDO::getId, reqVO.getId())
                .eqIfPresent(ProductionRequisitionPlanDetailsDO::getRequisitionNo, reqVO.getRequisitionNo())
                .selectAll(ProductionRequisitionPlanDetailsDO.class)
                .selectAs(MaterialDO::getName, ProductionRequisitionPlanDetailsRespVO::getProductName);
        return productionRequisitionPlanDetailsMapper.selectJoinList(ProductionRequisitionPlanDetailsRespVO.class, wrapper);
    }

}