package cn.iocoder.yudao.module.pss.dal.mysql.materialmodel;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.pss.dal.dataobject.materialmodel.MaterialModelDO;
import cn.iocoder.yudao.module.pss.controller.admin.materialmodel.vo.MaterialModelPageReqVO;
import org.apache.ibatis.annotations.Mapper;

/**
 * 物料型号字典 Mapper
 *
 * @author 芋道源码
 */
@Mapper
public interface MaterialModelMapper extends BaseMapperX<MaterialModelDO> {

    default PageResult<MaterialModelDO> selectPage(MaterialModelPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<MaterialModelDO>()
                .eqIfPresent(MaterialModelDO::getId, reqVO.getId())
                .likeIfPresent(MaterialModelDO::getModel, reqVO.getModel())
                .eqIfPresent(MaterialModelDO::getSort, reqVO.getSort())
                .likeIfPresent(MaterialModelDO::getDescription, reqVO.getDescription())
                .orderByAsc(MaterialModelDO::getSort));
    }

}