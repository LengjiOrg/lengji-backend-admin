package cn.iocoder.yudao.module.pss.dal.mysql.materialorigin;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.pss.dal.dataobject.materialorigin.MaterialOriginDO;
import cn.iocoder.yudao.module.pss.controller.admin.materialorigin.vo.MaterialOriginPageReqVO;
import org.apache.ibatis.annotations.Mapper;

/**
 * 物料产地字典 Mapper
 *
 * @author 芋道源码
 */
@Mapper
public interface MaterialOriginMapper extends BaseMapperX<MaterialOriginDO> {

    default PageResult<MaterialOriginDO> selectPage(MaterialOriginPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<MaterialOriginDO>()
                .eqIfPresent(MaterialOriginDO::getId, reqVO.getId())
                .likeIfPresent(MaterialOriginDO::getOrigin, reqVO.getOrigin())
                .eqIfPresent(MaterialOriginDO::getSort, reqVO.getSort())
                .likeIfPresent(MaterialOriginDO::getDescription, reqVO.getDescription())
                .orderByAsc(MaterialOriginDO::getSort));
    }

}