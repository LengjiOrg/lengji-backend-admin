package cn.iocoder.yudao.module.pss.dal.mysql.productsummary;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.pss.controller.admin.productsummary.vo.ProductSummaryPageReqVO;
import cn.iocoder.yudao.module.pss.dal.dataobject.productsummary.ProductSummaryDO;
import org.apache.ibatis.annotations.Mapper;

/**
 * 成品产量汇总 Mapper
 *
 * @author 超级管理员
 */
@Mapper
public interface ProductSummaryMapper extends BaseMapperX<ProductSummaryDO> {

    default PageResult<ProductSummaryDO> selectPage(ProductSummaryPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<ProductSummaryDO>()
                .eqIfPresent(ProductSummaryDO::getId, reqVO.getId())
                .geIfPresent(ProductSummaryDO::getProductionDate, reqVO.getProductionDateStart())
                .leIfPresent(ProductSummaryDO::getProductionDate, reqVO.getProductionDateEnd())
                .orderByDesc(ProductSummaryDO::getId));
    }

}