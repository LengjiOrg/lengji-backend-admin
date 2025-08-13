package cn.iocoder.yudao.module.pss.dal.mysql.material;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.pss.dal.dataobject.material.MaterialDO;
import cn.iocoder.yudao.module.pss.controller.admin.material.vo.MaterialPageReqVO;
import org.apache.ibatis.annotations.Mapper;

/**
 * 物料基础信息 Mapper
 *
 * @author 芋道源码
 */
@Mapper
public interface MaterialMapper extends BaseMapperX<MaterialDO> {

    default PageResult<MaterialDO> selectPage(MaterialPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<MaterialDO>()
                .eqIfPresent(MaterialDO::getId, reqVO.getId())
                .likeIfPresent(MaterialDO::getCode, reqVO.getCode())
                .likeIfPresent(MaterialDO::getName, reqVO.getName())
                .likeIfPresent(MaterialDO::getAlias, reqVO.getAlias())
                .eqIfPresent(MaterialDO::getProcurementType, reqVO.getProcurementType())
                .eqIfPresent(MaterialDO::getFreshType, reqVO.getFreshType())
                .eqIfPresent(MaterialDO::getOriginType, reqVO.getOriginType())
                .eqIfPresent(MaterialDO::getPigProduct, reqVO.getPigProduct())
                .inIfPresent(MaterialDO::getClassification, reqVO.getClassificationList())
                .eqIfPresent(MaterialDO::getBatchEnable, reqVO.getBatchEnable())
                .eqIfPresent(MaterialDO::getScaleRequired, reqVO.getScaleRequired())
                .orderByAsc(MaterialDO::getSort));
    }

}