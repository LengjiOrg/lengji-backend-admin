package cn.iocoder.yudao.module.pss.dal.mysql.productionrequisitionplan;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.pss.controller.admin.productionrequisitionplan.vo.ProductionRequisitionPlanPageReqVO;
import cn.iocoder.yudao.module.pss.dal.dataobject.productionrequisitionplan.ProductionRequisitionPlanDO;
import org.apache.ibatis.annotations.Mapper;

/**
 * 原材料领用计划 Mapper
 *
 * @author 超级管理员
 */
@Mapper
public interface ProductionRequisitionPlanMapper extends BaseMapperX<ProductionRequisitionPlanDO> {

    default PageResult<ProductionRequisitionPlanDO> selectPage(ProductionRequisitionPlanPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<ProductionRequisitionPlanDO>()
                .eqIfPresent(ProductionRequisitionPlanDO::getRequisitionNo, reqVO.getRequisitionNo())
                .geIfPresent(ProductionRequisitionPlanDO::getCurDate, reqVO.getCurDateStart())
                .leIfPresent(ProductionRequisitionPlanDO::getCurDate, reqVO.getCurDateEnd())
                .geIfPresent(ProductionRequisitionPlanDO::getRequisitionDate, reqVO.getRequisitionDateStart())
                .leIfPresent(ProductionRequisitionPlanDO::getRequisitionDate, reqVO.getRequisitionDateEnd())
                .geIfPresent(ProductionRequisitionPlanDO::getProductionDate, reqVO.getProductionDateStart())
                .leIfPresent(ProductionRequisitionPlanDO::getProductionDate, reqVO.getProductionDateEnd())
                .eqIfPresent(ProductionRequisitionPlanDO::getState, reqVO.getState())
                .orderByDesc(ProductionRequisitionPlanDO::getId));
    }

}