package cn.iocoder.yudao.module.pss.dal.mysql.materialspec;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.pss.controller.admin.materialspec.vo.MaterialSpecPageReqVO;
import cn.iocoder.yudao.module.pss.dal.dataobject.materialspec.MaterialSpecDO;
import org.apache.ibatis.annotations.Mapper;

/**
 * 物料规格字典 Mapper
 *
 * @author 芋道源码
 */
@Mapper
public interface MaterialSpecMapper extends BaseMapperX<MaterialSpecDO> {

    default PageResult<MaterialSpecDO> selectPage(MaterialSpecPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<MaterialSpecDO>()
                .eqIfPresent(MaterialSpecDO::getId, reqVO.getId())
                .eqIfPresent(MaterialSpecDO::getSpec, reqVO.getSpec())
                .orderByAsc(MaterialSpecDO::getSort));
    }

}