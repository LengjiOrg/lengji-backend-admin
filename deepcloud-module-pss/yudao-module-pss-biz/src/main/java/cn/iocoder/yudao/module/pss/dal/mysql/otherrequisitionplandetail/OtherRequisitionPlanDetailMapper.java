package cn.iocoder.yudao.module.pss.dal.mysql.otherrequisitionplandetail;

import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.pss.controller.admin.otherrequisitionplan.vo.OtherRequisitionScaleVO;
import cn.iocoder.yudao.module.pss.controller.admin.otherrequisitionplandetail.vo.OtherRequisitionPlanDetailReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.otherrequisitionplandetail.vo.OtherRequisitionPlanDetailRespVO;
import cn.iocoder.yudao.module.pss.dal.dataobject.otherrequisitionplandetail.OtherRequisitionPlanDetailDO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 出库申请详情 Mapper
 *
 * @author 超级管理员
 */
@Mapper
public interface OtherRequisitionPlanDetailMapper extends BaseMapperX<OtherRequisitionPlanDetailDO> {

    List<OtherRequisitionPlanDetailRespVO> getOtherRequisitionPlanDetailList(@Param("query") OtherRequisitionPlanDetailReqVO reqVO);

    List<OtherRequisitionScaleVO> getRecentOtherRequisitionPlans();
}