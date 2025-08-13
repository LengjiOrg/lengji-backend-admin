package cn.iocoder.yudao.module.pss.dal.mysql.materialrelation;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.pss.controller.admin.materialrelation.vo.MaterialRelationPageReqVO;
import cn.iocoder.yudao.module.pss.dal.dataobject.materialrelation.MaterialRelationDO;
import org.apache.ibatis.annotations.Mapper;

/**
 * 物料属性关联关系 Mapper
 *
 * @author 超级管理员
 */
@Mapper
public interface MaterialRelationMapper extends BaseMapperX<MaterialRelationDO> {

    default PageResult<MaterialRelationDO> selectPage(MaterialRelationPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<MaterialRelationDO>()
                .eqIfPresent(MaterialRelationDO::getMaterialCode, reqVO.getMaterialCode())
                .eqIfPresent(MaterialRelationDO::getBrand, reqVO.getBrand())
                .eqIfPresent(MaterialRelationDO::getModel, reqVO.getModel())
                .eqIfPresent(MaterialRelationDO::getSpec, reqVO.getSpec())
                .eqIfPresent(MaterialRelationDO::getOrigin, reqVO.getOrigin())
                .orderByDesc(MaterialRelationDO::getCreateTime));
    }

}