package cn.iocoder.yudao.module.pss.dal.mysql.distributeafternoonresult;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.pss.controller.admin.distributeafternoonresult.vo.DistributeAfternoonResultPageReqVO;
import cn.iocoder.yudao.module.pss.dal.dataobject.distributeafternoonresult.DistributeAfternoonResultDO;
import org.apache.ibatis.annotations.Mapper;

/**
 * 午配结果 Mapper
 *
 * @author 超级管理员
 */
@Mapper
public interface DistributeAfternoonResultMapper extends BaseMapperX<DistributeAfternoonResultDO> {

    default PageResult<DistributeAfternoonResultDO> selectPage(DistributeAfternoonResultPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<DistributeAfternoonResultDO>()
                .eqIfPresent(DistributeAfternoonResultDO::getId, reqVO.getId())
                .geIfPresent(DistributeAfternoonResultDO::getResultDate, reqVO.getResultDateStart())
                .leIfPresent(DistributeAfternoonResultDO::getResultDate, reqVO.getResultDateEnd())
                .orderByDesc(DistributeAfternoonResultDO::getId));
    }

}