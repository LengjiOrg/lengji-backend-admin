package cn.iocoder.yudao.module.pss.service.disributeresult;

import cn.iocoder.yudao.module.pss.controller.admin.distributeresult.vo.*;

import java.util.List;

/**
 * 分拣 Service 接口
 *
 * @author 超级管理员
 */
public interface DistributeResultService {

    List<DistributeResultScaleSummaryRespVO> queryDistributeResultSummary(DistributeResultScaleSummaryReqVO reqVO);

    List<DistributeResultDetailsScaleRespVO> queryDistributeDetails(DistributeResultDetailsScaleReqVO reqVO);

    void commitDistributeResult(DistributeResultScaleReqVO reqVO);

    void endDistributeResult(DistributeResultScaleReqVO reqVO);

    List<DistributeBranchLineVO> getDistributeBranchLine();

}