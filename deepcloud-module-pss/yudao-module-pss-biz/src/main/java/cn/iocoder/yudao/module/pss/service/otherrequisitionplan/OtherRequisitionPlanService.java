package cn.iocoder.yudao.module.pss.service.otherrequisitionplan;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.pss.controller.admin.otherrequisitionplan.vo.*;

import java.util.List;

/**
 * 出库申请 Service 接口
 *
 * @author 超级管理员
 */
public interface OtherRequisitionPlanService {

    /**
     * 创建出库申请
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Integer createOtherRequisitionPlan(OtherRequisitionPlanSaveReqVO createReqVO);

    /**
     * 更新出库申请
     *
     * @param updateReqVO 更新信息
     */
    void updateOtherRequisitionPlan(OtherRequisitionPlanSaveReqVO updateReqVO);

    /**
     * 删除出库申请
     *
     * @param id 编号
     */
    void deleteOtherRequisitionPlan(Integer id);

    /**
     * 获得出库申请
     *
     * @param id 编号
     * @return 出库申请
     */
    OtherRequisitionPlanRespVO getOtherRequisitionPlan(Integer id);

    /**
     * 获得出库申请分页
     *
     * @param pageReqVO 分页查询
     * @return 出库申请分页
     */
    PageResult<OtherRequisitionPlanRespVO> getOtherRequisitionPlanPage(OtherRequisitionPlanPageReqVO pageReqVO);

    /**
     * 获取近期其他物料出库计划列表
     *
     * @return 近期其他物料出库计划列表
     */
    List<OtherRequisitionScaleVO> getRecentOtherRequisitionPlans();

    /**
     * 提交其他领用出库重量
     * @param data 其他领用称重
     */
    void commitRequisitionWeight(OtherRequisitionScaleBO data);

    void recallOtherRequisitionPlan(Integer id);

    void distributeOtherRequisitionPlan(Integer id);
}