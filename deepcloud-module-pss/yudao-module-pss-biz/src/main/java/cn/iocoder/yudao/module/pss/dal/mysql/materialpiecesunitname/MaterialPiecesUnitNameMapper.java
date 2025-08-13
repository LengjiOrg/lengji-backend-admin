package cn.iocoder.yudao.module.pss.dal.mysql.materialpiecesunitname;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.pss.controller.admin.materialpiecesunitname.vo.MaterialPiecesUnitNamePageReqVO;
import cn.iocoder.yudao.module.pss.dal.dataobject.materialpiecesunitname.MaterialPiecesUnitNameDO;
import org.apache.ibatis.annotations.Mapper;

/**
 * 件数单位 Mapper
 *
 * @author 超级管理员
 */
@Mapper
public interface MaterialPiecesUnitNameMapper extends BaseMapperX<MaterialPiecesUnitNameDO> {

    default PageResult<MaterialPiecesUnitNameDO> selectPage(MaterialPiecesUnitNamePageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<MaterialPiecesUnitNameDO>()
                .eqIfPresent(MaterialPiecesUnitNameDO::getId, reqVO.getId())
                .likeIfPresent(MaterialPiecesUnitNameDO::getUnitName, reqVO.getUnitName())
                .eqIfPresent(MaterialPiecesUnitNameDO::getSort, reqVO.getSort())
                .likeIfPresent(MaterialPiecesUnitNameDO::getDescription, reqVO.getDescription())
                .orderByAsc(MaterialPiecesUnitNameDO::getSort));
    }

}