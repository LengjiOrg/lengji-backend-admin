package cn.iocoder.yudao.module.pss.service.otherrequisitionplandetail;

import cn.iocoder.yudao.module.pss.controller.admin.otherrequisitionplandetail.vo.OtherRequisitionPlanDetailReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.otherrequisitionplandetail.vo.OtherRequisitionPlanDetailRespVO;
import cn.iocoder.yudao.module.pss.controller.admin.otherrequisitionplandetail.vo.OtherRequisitionPlanDetailSaveReqVO;
import cn.iocoder.yudao.module.pss.dal.dataobject.otherrequisitionplandetail.OtherRequisitionPlanDetailDO;
import jakarta.validation.Valid;

import java.util.List;

/**
 * 出库申请详情 Service 接口
 *
 * @author 超级管理员
 */
public interface OtherRequisitionPlanDetailService {

    /**
     * 创建出库申请详情
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Integer createOtherRequisitionPlanDetail(@Valid OtherRequisitionPlanDetailSaveReqVO createReqVO);

    /**
     * 更新出库申请详情
     *
     * @param updateReqVO 更新信息
     */
    void updateOtherRequisitionPlanDetail(@Valid OtherRequisitionPlanDetailSaveReqVO updateReqVO);

    /**
     * 删除出库申请详情
     *
     * @param id 编号
     */
    void deleteOtherRequisitionPlanDetail(Integer id);

    /**
     * 获得出库申请详情
     *
     * @param id 编号
     * @return 出库申请详情
     */
    OtherRequisitionPlanDetailDO getOtherRequisitionPlanDetail(Integer id);

    /**
     * 获得出库申请详情分页
     *
     * @param reqVO 分页查询
     * @return 出库申请详情分页
     */
    List<OtherRequisitionPlanDetailRespVO> getOtherRequisitionPlanDetailList(OtherRequisitionPlanDetailReqVO reqVO);

}