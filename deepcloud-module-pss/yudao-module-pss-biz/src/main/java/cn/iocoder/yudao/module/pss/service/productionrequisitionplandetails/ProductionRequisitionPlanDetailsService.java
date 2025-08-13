package cn.iocoder.yudao.module.pss.service.productionrequisitionplandetails;

import cn.iocoder.yudao.module.pss.controller.admin.productionrequisitionplandetails.vo.ProductionRequisitionPlanDetailsReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.productionrequisitionplandetails.vo.ProductionRequisitionPlanDetailsRespVO;
import cn.iocoder.yudao.module.pss.controller.admin.productionrequisitionplandetails.vo.ProductionRequisitionPlanDetailsSaveReqVO;
import jakarta.validation.Valid;

import java.util.List;

/**
 * 原材料领用计划详情 Service 接口
 *
 * @author 超级管理员
 */
public interface ProductionRequisitionPlanDetailsService {

    /**
     * 创建原材料领用计划详情
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Integer createProductionRequisitionPlanDetails(@Valid ProductionRequisitionPlanDetailsSaveReqVO createReqVO);

    /**
     * 更新原材料领用计划详情
     *
     * @param updateReqVO 更新信息
     */
    void updateProductionRequisitionPlanDetails(@Valid ProductionRequisitionPlanDetailsSaveReqVO updateReqVO);

    /**
     * 删除原材料领用计划详情
     *
     * @param id 编号
     */
    void deleteProductionRequisitionPlanDetails(Integer id);

    /**
     * 获得原材料领用计划详情
     *
     * @param id 编号
     * @return 原材料领用计划详情
     */
    ProductionRequisitionPlanDetailsRespVO getProductionRequisitionPlanDetails(Integer id);

    /**
     * 获得原材料领用计划详情列表
     *
     * @param reqVO 查询
     * @return 原材料领用计划详情列表
     */
    List<ProductionRequisitionPlanDetailsRespVO> getProductionRequisitionPlanDetailsList(ProductionRequisitionPlanDetailsReqVO reqVO);

}