package cn.iocoder.yudao.module.pss.dal.mysql.weightdetails;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.pss.controller.admin.weightdetails.vo.WeightDetailsPageReqVO;
import cn.iocoder.yudao.module.pss.dal.dataobject.weightdetails.WeightDetailsDO;
import org.apache.ibatis.annotations.Mapper;

/**
 * 称重明细 Mapper
 *
 * @author 超级管理员
 */
@Mapper
public interface WeightDetailsMapper extends BaseMapperX<WeightDetailsDO> {

    default PageResult<WeightDetailsDO> selectPage(WeightDetailsPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<WeightDetailsDO>()
                .betweenIfPresent(WeightDetailsDO::getCreateTime, reqVO.getCreateTime())
                .eqIfPresent(WeightDetailsDO::getVersion, reqVO.getVersion())
                .eqIfPresent(WeightDetailsDO::getSourceNo, reqVO.getSourceNo())
                .eqIfPresent(WeightDetailsDO::getNetWeight, reqVO.getNetWeight())
                .eqIfPresent(WeightDetailsDO::getPiecesQty, reqVO.getPiecesQty())
                .eqIfPresent(WeightDetailsDO::getTareTrolley, reqVO.getTareTrolley())
                .eqIfPresent(WeightDetailsDO::getTarePackage, reqVO.getTarePackage())
                .eqIfPresent(WeightDetailsDO::getScaleCode, reqVO.getScaleCode())
                .eqIfPresent(WeightDetailsDO::getScaleTime, reqVO.getScaleTime())
                .eqIfPresent(WeightDetailsDO::getOperatorId, reqVO.getOperatorId())
                .orderByDesc(WeightDetailsDO::getId));
    }
}