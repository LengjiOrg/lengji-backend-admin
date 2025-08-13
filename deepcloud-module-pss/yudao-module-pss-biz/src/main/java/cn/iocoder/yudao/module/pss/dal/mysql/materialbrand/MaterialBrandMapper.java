package cn.iocoder.yudao.module.pss.dal.mysql.materialbrand;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;

import cn.iocoder.yudao.module.pss.dal.dataobject.materialbrand.MaterialBrandDO;
import cn.iocoder.yudao.module.pss.controller.admin.materialbrand.vo.MaterialBrandPageReqVO;
import org.apache.ibatis.annotations.Mapper;

/**
 * 品牌字典 Mapper
 *
 * @author 芋道源码
 */
@Mapper
public interface MaterialBrandMapper extends BaseMapperX<MaterialBrandDO> {

    default PageResult<MaterialBrandDO> selectPage(MaterialBrandPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<MaterialBrandDO>()
                .eqIfPresent(MaterialBrandDO::getId, reqVO.getId())
                .likeIfPresent(MaterialBrandDO::getBrand, reqVO.getBrand())
                .orderByAsc(MaterialBrandDO::getSort));
    }

}