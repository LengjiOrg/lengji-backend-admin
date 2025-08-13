package cn.iocoder.yudao.module.pss.dal.mysql.distributecheck;

import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.pss.controller.admin.distributecheck.vo.*;
import cn.iocoder.yudao.module.pss.dal.dataobject.distributecheck.DistributeCheckDO;
import com.baomidou.mybatisplus.core.metadata.IPage;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 分拣与复核差异 Mapper
 *
 * @author 超级管理员
 */
@Mapper
public interface DistributeCheckMapper extends BaseMapperX<DistributeCheckDO> {

    List<DistributeCheckRespVO> getDistributeCheckList(DistributeCheckReqVO reqVO);

    IPage<DistributeProductSummaryRespVO> getDistributeProductSummaryWithNine(IPage<DistributeProductSummaryRespVO> page, @Param("query") DistributeSummaryReqVO reqVO);

    IPage<DistributeProductSummaryRespVO> getDistributeProductSummary(IPage<DistributeProductSummaryRespVO> page, @Param("query") DistributeSummaryReqVO reqVO);

    IPage<DistributeStoreSummaryRespVO> getDistributeStoreSummaryWithNine(IPage<DistributeStoreSummaryRespVO> page, @Param("query") DistributeSummaryReqVO reqVO);

    IPage<DistributeStoreSummaryRespVO> getDistributeStoreSummary(IPage<DistributeStoreSummaryRespVO> page, @Param("query") DistributeSummaryReqVO reqVO);

    List<DistributeBoxSummaryRespVO> getDistributeBoxSummary(DistributeSummaryReqVO reqVO);

    List<DistributeBoxSummaryRespVO> getDistributeBoxSummaryWithNine(DistributeSummaryReqVO reqVO);
}