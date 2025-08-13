package cn.iocoder.yudao.module.pss.dal.mysql.distributenineresultdetails;

import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.pss.controller.admin.distributecheck.vo.DistributeCheckScaleStoreInfoVO;
import cn.iocoder.yudao.module.pss.controller.admin.distributecheck.vo.DistributeResultDiffReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.distributecheck.vo.DistributeResultDiffRespVO;
import cn.iocoder.yudao.module.pss.controller.admin.distributeline.vo.DistributeBoxRespVO;
import cn.iocoder.yudao.module.pss.controller.admin.distributeresult.vo.*;
import cn.iocoder.yudao.module.pss.dal.dataobject.distributenineresultdetails.DistributeNineResultDetailsDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 九点配结果明细 Mapper
 *
 * @author 超级管理员
 */
@Mapper
public interface DistributeNineResultDetailsMapper extends BaseMapperX<DistributeNineResultDetailsDO> {

    List<DistributeResultScaleSummaryRespVO> selectNineResultDetailsSummary(DistributeResultScaleSummaryReqVO reqVO);

    List<DistributeResultStoreInfoVO> selectNineProductStoreInfo(DistributeResultScaleSummaryReqVO reqVO);

    List<DistributeResultDetailsScaleRespVO> selectNineDistributeDetails(DistributeResultDetailsScaleReqVO reqVO);

    List<DistributeResultDiffRespVO> selectNineDistributeResultDiff(DistributeResultDiffReqVO reqVO);

    List<DistributeCheckScaleStoreInfoVO> selectDistributeCheckStoreInfo(String resultNo);

    List<DistributeBoxRespVO> calculateDistributeBox(String resultDate, Integer type);
}