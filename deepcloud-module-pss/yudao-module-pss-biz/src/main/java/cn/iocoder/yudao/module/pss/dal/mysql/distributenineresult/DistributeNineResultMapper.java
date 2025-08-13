package cn.iocoder.yudao.module.pss.dal.mysql.distributenineresult;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.pss.controller.admin.distributenineresult.vo.DistributeNineResultPageReqVO;
import cn.iocoder.yudao.module.pss.dal.dataobject.distributenineresult.DistributeNineResultDO;
import org.apache.ibatis.annotations.Mapper;

/**
 * 九点配结果 Mapper
 *
 * @author 超级管理员
 */
@Mapper
public interface DistributeNineResultMapper extends BaseMapperX<DistributeNineResultDO> {

    default PageResult<DistributeNineResultDO> selectPage(DistributeNineResultPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<DistributeNineResultDO>()
                .eqIfPresent(DistributeNineResultDO::getId, reqVO.getId())
                .eqIfPresent(DistributeNineResultDO::getResultDate, reqVO.getResultDate())
                .geIfPresent(DistributeNineResultDO::getResultDate, reqVO.getResultDateStart())
                .leIfPresent(DistributeNineResultDO::getResultDate, reqVO.getResultDateEnd())
                .orderByDesc(DistributeNineResultDO::getId));
    }

}