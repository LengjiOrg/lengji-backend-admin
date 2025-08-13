package cn.iocoder.yudao.module.pss.dal.mysql.packageplaninfo;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.pss.controller.admin.packageplaninfo.vo.PackagePlanInfoPageReqVO;
import cn.iocoder.yudao.module.pss.dal.dataobject.packageplaninfo.PackagePlanInfoDO;
import org.apache.ibatis.annotations.Mapper;

/**
 * 包装计划模版信息 Mapper
 *
 * @author 超级管理员
 */
@Mapper
public interface PackagePlanInfoMapper extends BaseMapperX<PackagePlanInfoDO> {

    default PageResult<PackagePlanInfoDO> selectPage(PackagePlanInfoPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<PackagePlanInfoDO>()
                .eqIfPresent(PackagePlanInfoDO::getProductCode, reqVO.getProductCode())
                .eqIfPresent(PackagePlanInfoDO::getSpec, reqVO.getSpec())
                .eqIfPresent(PackagePlanInfoDO::getWeight, reqVO.getWeight())
                .orderByDesc(PackagePlanInfoDO::getId));
    }

}