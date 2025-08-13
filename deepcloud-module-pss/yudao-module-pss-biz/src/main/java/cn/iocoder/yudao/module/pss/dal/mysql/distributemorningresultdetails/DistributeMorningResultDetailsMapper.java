package cn.iocoder.yudao.module.pss.dal.mysql.distributemorningresultdetails;

import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.pss.controller.admin.distributecheck.vo.DistributeCheckScaleStoreInfoVO;
import cn.iocoder.yudao.module.pss.controller.admin.distributecheck.vo.DistributeResultDiffReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.distributecheck.vo.DistributeResultDiffRespVO;
import cn.iocoder.yudao.module.pss.controller.admin.distributeline.vo.DistributeBoxRespVO;
import cn.iocoder.yudao.module.pss.controller.admin.distributeresult.vo.*;
import cn.iocoder.yudao.module.pss.dal.dataobject.distributemorningresultdetails.DistributeMorningResultDetailsDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 早配结果明细 Mapper
 *
 * @author 超级管理员
 */
@Mapper
public interface DistributeMorningResultDetailsMapper extends BaseMapperX<DistributeMorningResultDetailsDO> {

    List<DistributeResultScaleSummaryRespVO> selectMorningResultDetailsSummary(DistributeResultScaleSummaryReqVO reqVO);

    List<DistributeResultStoreInfoVO> selectMorningProductStoreInfo(DistributeResultScaleSummaryReqVO reqVO);

    List<DistributeResultDetailsScaleRespVO> selectMorningDistributeDetails(DistributeResultDetailsScaleReqVO reqVO);

    List<DistributeResultDiffRespVO> selectMorningDistributeResultDiff(DistributeResultDiffReqVO reqVO);

    List<DistributeCheckScaleStoreInfoVO> selectDistributeCheckStoreInfo(String resultNo);

    List<DistributeBoxRespVO> calculateDistributeBox(String resultDate, Integer type);
}