package cn.iocoder.yudao.module.pss.dal.mysql.distributemorningresult;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.pss.controller.admin.distributemorningresult.vo.DistributeMorningResultPageReqVO;
import cn.iocoder.yudao.module.pss.dal.dataobject.distributemorningresult.DistributeMorningResultDO;
import org.apache.ibatis.annotations.Mapper;

/**
 * 早配结果 Mapper
 *
 * @author 超级管理员
 */
@Mapper
public interface DistributeMorningResultMapper extends BaseMapperX<DistributeMorningResultDO> {

    default PageResult<DistributeMorningResultDO> selectPage(DistributeMorningResultPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<DistributeMorningResultDO>()
                .eqIfPresent(DistributeMorningResultDO::getId, reqVO.getId())
                .eqIfPresent(DistributeMorningResultDO::getResultNo, reqVO.getResultNo())
                .geIfPresent(DistributeMorningResultDO::getResultDate, reqVO.getResultDateStart())
                .leIfPresent(DistributeMorningResultDO::getResultDate, reqVO.getResultDateEnd())
                .orderByDesc(DistributeMorningResultDO::getId));
    }

}