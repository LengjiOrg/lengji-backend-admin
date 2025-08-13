package cn.iocoder.yudao.module.pss.service.otherrequisitionplandetail;

import cn.hutool.core.collection.CollUtil;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.module.pss.controller.admin.otherrequisitionplandetail.vo.OtherRequisitionPlanDetailReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.otherrequisitionplandetail.vo.OtherRequisitionPlanDetailRespVO;
import cn.iocoder.yudao.module.pss.controller.admin.otherrequisitionplandetail.vo.OtherRequisitionPlanDetailSaveReqVO;
import cn.iocoder.yudao.module.pss.dal.dataobject.otherrequisitionplandetail.OtherRequisitionPlanDetailDO;
import cn.iocoder.yudao.module.pss.dal.mysql.otherrequisitionplandetail.OtherRequisitionPlanDetailMapper;
import cn.iocoder.yudao.module.pss.enums.PssStateEnum;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.util.List;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.pss.constants.ErrorCodeConstants.OTHER_REQUISITION_PLAN_DETAIL_NOT_EXISTS;

/**
 * 出库申请详情 Service 实现类
 *
 * @author 超级管理员
 */
@Service
@Validated
public class OtherRequisitionPlanDetailServiceImpl implements OtherRequisitionPlanDetailService {

    @Resource
    private OtherRequisitionPlanDetailMapper otherRequisitionPlanDetailMapper;

    @Override
    public Integer createOtherRequisitionPlanDetail(OtherRequisitionPlanDetailSaveReqVO createReqVO) {
        // 插入
        OtherRequisitionPlanDetailDO otherRequisitionPlanDetail = BeanUtils.toBean(createReqVO, OtherRequisitionPlanDetailDO.class);
        otherRequisitionPlanDetailMapper.insert(otherRequisitionPlanDetail);
        // 返回
        return otherRequisitionPlanDetail.getId();
    }

    @Override
    public void updateOtherRequisitionPlanDetail(OtherRequisitionPlanDetailSaveReqVO updateReqVO) {
        // 校验存在
        validateOtherRequisitionPlanDetailExists(updateReqVO.getId());
        // 更新
        OtherRequisitionPlanDetailDO updateObj = BeanUtils.toBean(updateReqVO, OtherRequisitionPlanDetailDO.class);
        otherRequisitionPlanDetailMapper.updateById(updateObj);
    }

    @Override
    public void deleteOtherRequisitionPlanDetail(Integer id) {
        // 校验存在
        validateOtherRequisitionPlanDetailExists(id);
        // 删除
        otherRequisitionPlanDetailMapper.deleteById(id);
    }

    private void validateOtherRequisitionPlanDetailExists(Integer id) {
        if (otherRequisitionPlanDetailMapper.selectById(id) == null) {
            throw exception(OTHER_REQUISITION_PLAN_DETAIL_NOT_EXISTS);
        }
    }

    @Override
    public OtherRequisitionPlanDetailDO getOtherRequisitionPlanDetail(Integer id) {
        return otherRequisitionPlanDetailMapper.selectById(id);
    }

    @Override
    public List<OtherRequisitionPlanDetailRespVO> getOtherRequisitionPlanDetailList(OtherRequisitionPlanDetailReqVO reqVO) {
        List<OtherRequisitionPlanDetailRespVO> result = otherRequisitionPlanDetailMapper.getOtherRequisitionPlanDetailList(reqVO);
        if (CollUtil.isNotEmpty(result)){
            for (OtherRequisitionPlanDetailRespVO respVO : result) {
                respVO.setStoreStatusName(PssStateEnum.getByState(respVO.getStoreStatus()));
            }
        }
        return result;
    }

}