package cn.iocoder.yudao.module.pss.dal.mysql.distributeafternoonresultdetails;

import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.pss.controller.admin.distributecheck.vo.DistributeCheckScaleStoreInfoVO;
import cn.iocoder.yudao.module.pss.controller.admin.distributecheck.vo.DistributeResultDiffReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.distributecheck.vo.DistributeResultDiffRespVO;
import cn.iocoder.yudao.module.pss.controller.admin.distributeresult.vo.*;
import cn.iocoder.yudao.module.pss.dal.dataobject.distributeafternoonresultdetails.DistributeAfternoonResultDetailsDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 午配结果明细 Mapper
 *
 * @author 超级管理员
 */
@Mapper
public interface DistributeAfternoonResultDetailsMapper extends BaseMapperX<DistributeAfternoonResultDetailsDO> {

    List<DistributeResultScaleSummaryRespVO> selectAfternoonResultDetailsSummary(DistributeResultScaleSummaryReqVO reqVO);

    List<DistributeResultStoreInfoVO> selectAfternoonProductStoreInfo(DistributeResultScaleSummaryReqVO reqVO);

    List<DistributeResultDetailsScaleRespVO> selectAfternoonDistributeDetails(DistributeResultDetailsScaleReqVO reqVO);

    List<DistributeResultDiffRespVO> selectAfternoonDistributeResultDiff(DistributeResultDiffReqVO reqVO);

    List<DistributeCheckScaleStoreInfoVO> selectDistributeCheckStoreInfo(String resultNo);
}