package cn.iocoder.yudao.module.pss.dal.mysql.productscale;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.pss.controller.admin.productscale.vo.ProductScalePageReqVO;
import cn.iocoder.yudao.module.pss.dal.dataobject.productscale.ProductScaleDO;
import org.apache.ibatis.annotations.Mapper;

/**
 * 成品单个称重 Mapper
 *
 * @author 超级管理员
 */
@Mapper
public interface ProductScaleMapper extends BaseMapperX<ProductScaleDO> {

    default PageResult<ProductScaleDO> selectPage(ProductScalePageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<ProductScaleDO>()
                .eqIfPresent(ProductScaleDO::getId, reqVO.getId())
                .eqIfPresent(ProductScaleDO::getScaleNo, reqVO.getScaleNo())
                .geIfPresent(ProductScaleDO::getScaleDate, reqVO.getScaleDateStart())
                .leIfPresent(ProductScaleDO::getScaleDate, reqVO.getScaleDateEnd())
                .eqIfPresent(ProductScaleDO::getState, reqVO.getState())
                .orderByDesc(ProductScaleDO::getId));
    }

}