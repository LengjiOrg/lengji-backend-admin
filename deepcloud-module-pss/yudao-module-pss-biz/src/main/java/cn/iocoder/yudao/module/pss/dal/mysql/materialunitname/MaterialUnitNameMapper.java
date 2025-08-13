package cn.iocoder.yudao.module.pss.dal.mysql.materialunitname;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.pss.controller.admin.materialunitname.vo.MaterialUnitNamePageReqVO;
import cn.iocoder.yudao.module.pss.dal.dataobject.materialunitname.MaterialUnitNameDO;
import org.apache.ibatis.annotations.Mapper;

/**
 * 数量单位 Mapper
 *
 * @author 超级管理员
 */
@Mapper
public interface MaterialUnitNameMapper extends BaseMapperX<MaterialUnitNameDO> {

    default PageResult<MaterialUnitNameDO> selectPage(MaterialUnitNamePageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<MaterialUnitNameDO>()
                .eqIfPresent(MaterialUnitNameDO::getId, reqVO.getId())
                .likeIfPresent(MaterialUnitNameDO::getUnitName, reqVO.getUnitName())
                .eqIfPresent(MaterialUnitNameDO::getSort, reqVO.getSort())
                .likeIfPresent(MaterialUnitNameDO::getDescription, reqVO.getDescription())
                .orderByAsc(MaterialUnitNameDO::getSort));
    }

}