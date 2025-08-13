package cn.iocoder.yudao.module.pss.service.distributecheck;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.pss.controller.admin.distributecheck.vo.*;
import jakarta.validation.Valid;

import java.util.List;

/**
 * 分拣与复核差异 Service 接口
 *
 * @author 超级管理员
 */
public interface DistributeCheckService {

    /**
     * 获得分拣与复核差异列表
     *
     * @param reqVO 查询
     * @return 分拣与复核差异列表
     */
    List<DistributeCheckRespVO> getDistributeCheckList(DistributeCheckReqVO reqVO);

    /**
     * 获得分拣与复核差异明细
     *
     * @param reqVO 查询
     * @return 分拣与复核差异明细
     */
    List<DistributeCheckRespVO> getDistributeCheckDetails(DistributeCheckReqVO reqVO);

    /**
     * 查询配送计划与分拣差异
     * @param reqVO 查询参数
     * @return 配送计划与分拣差异
     */
    List<DistributeResultDiffRespVO> queryDistributeResultDiff(@Valid DistributeResultDiffReqVO reqVO);

    /**
     * 查询配送复核信息
     * @param resultDate 配送结果日期
     * @return 配送复核信息
     */
    List<DistributeCheckScaleInfoVO> getDistributeCheckInfo(String resultDate);

    /**
     * 分拣与复核差异提交
     *
     * @param reqVO 提交信息
     */
    void commitDistributeCheck(@Valid DistributeCheckScaleReqVO reqVO);

    /**
     * 每日配送数据汇总-按单品汇总
     * @param reqVO 查询参数
     * @return 每日配送数据汇总-按单品汇总
     */
    PageResult<DistributeProductSummaryRespVO> getDistributeProductSummary(DistributeSummaryReqVO reqVO);

    /**
     * 每日配送数据汇总-按门店汇总
     * @param reqVO 查询参数
     * @return 每日配送数据汇总-按门店汇总
     */
    PageResult<DistributeStoreSummaryRespVO> getDistributeStoreSummary(DistributeSummaryReqVO reqVO);

    /**
     * 每日配送箱数合计
     * @param reqVO 查询参数
     * @return 每日配送箱数合计
     */
    List<DistributeBoxSummaryRespVO> getDistributeBoxSummary(@Valid DistributeSummaryReqVO reqVO);
}