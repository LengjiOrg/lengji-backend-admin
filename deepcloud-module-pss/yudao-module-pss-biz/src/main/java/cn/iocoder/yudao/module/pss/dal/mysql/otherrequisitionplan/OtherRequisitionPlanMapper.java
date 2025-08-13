package cn.iocoder.yudao.module.pss.dal.mysql.otherrequisitionplan;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.pss.controller.admin.otherrequisitionplan.vo.OtherRequisitionPlanPageReqVO;
import cn.iocoder.yudao.module.pss.dal.dataobject.otherrequisitionplan.OtherRequisitionPlanDO;
import org.apache.commons.lang3.StringUtils;
import org.apache.ibatis.annotations.Mapper;

/**
 * 其他物料出库计划 Mapper
 *
 * @author 超级管理员
 */
@Mapper
public interface OtherRequisitionPlanMapper extends BaseMapperX<OtherRequisitionPlanDO> {

    default PageResult<OtherRequisitionPlanDO> selectPage(OtherRequisitionPlanPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<OtherRequisitionPlanDO>()
                .eqIfPresent(OtherRequisitionPlanDO::getId, reqVO.getId())
                .likeIfPresent(OtherRequisitionPlanDO::getRequisitionNo, reqVO.getRequisitionNo())
                .eqIfPresent(OtherRequisitionPlanDO::getApplicantDepartment, reqVO.getApplicantDepartment())
                .eqIfPresent(OtherRequisitionPlanDO::getRequisitionType, reqVO.getRequisitionType())
                .eqIfPresent(OtherRequisitionPlanDO::getState, reqVO.getState())
                .ge(StringUtils.isNotEmpty(reqVO.getBusinessDateStart()), OtherRequisitionPlanDO::getBusinessDate, reqVO.getBusinessDateStart())
                .le(StringUtils.isNotEmpty(reqVO.getBusinessDateEnd()), OtherRequisitionPlanDO::getBusinessDate, reqVO.getBusinessDateEnd())
                .orderByDesc(OtherRequisitionPlanDO::getId));
    }

}