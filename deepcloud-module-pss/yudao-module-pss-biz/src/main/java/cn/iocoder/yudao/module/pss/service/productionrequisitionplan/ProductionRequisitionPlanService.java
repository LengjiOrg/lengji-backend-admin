package cn.iocoder.yudao.module.pss.service.productionrequisitionplan;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.pss.controller.admin.productionrequisitionplan.vo.ProductionRequisitionPlanPageReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.productionrequisitionplan.vo.ProductionRequisitionPlanRespVO;
import cn.iocoder.yudao.module.pss.controller.admin.productionrequisitionplan.vo.ProductionRequisitionPlanSaveReqVO;
import jakarta.validation.Valid;

/**
 * 原材料领用计划 Service 接口
 *
 * @author 超级管理员
 */
public interface ProductionRequisitionPlanService {

    /**
     * 创建原材料领用计划
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Integer createProductionRequisitionPlan(@Valid ProductionRequisitionPlanSaveReqVO createReqVO);

    /**
     * 更新原材料领用计划
     *
     * @param updateReqVO 更新信息
     */
    void updateProductionRequisitionPlan(@Valid ProductionRequisitionPlanSaveReqVO updateReqVO);

    /**
     * 删除原材料领用计划
     *
     * @param id 编号
     */
    void deleteProductionRequisitionPlan(Integer id);

    /**
     * 获得原材料领用计划
     *
     * @param id 编号
     * @return 原材料领用计划
     */
    ProductionRequisitionPlanRespVO getProductionRequisitionPlan(Integer id);

    /**
     * 获得原材料领用计划分页
     *
     * @param pageReqVO 分页查询
     * @return 原材料领用计划分页
     */
    PageResult<ProductionRequisitionPlanRespVO> getProductionRequisitionPlanPage(ProductionRequisitionPlanPageReqVO pageReqVO);

    /**
     * 提交原材料领用计划
     * @param id
     */
    void submitProductionRequisitionPlan(Integer id);

    /**
     * 撤回原材料领用计划
     * @param id
     */
    void recallProductionRequisitionPlan(Integer id);

}