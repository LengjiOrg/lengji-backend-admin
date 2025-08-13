package cn.iocoder.yudao.module.pss.dal.mysql.productinfo;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.pss.controller.admin.productinfo.vo.ProductInfoPageReqVO;
import cn.iocoder.yudao.module.pss.dal.dataobject.productinfo.ProductInfoDO;
import org.apache.ibatis.annotations.Mapper;

/**
 * 商品信息 Mapper
 *
 * @author 超级管理员
 */
@Mapper
public interface ProductInfoMapper extends BaseMapperX<ProductInfoDO> {

    default PageResult<ProductInfoDO> selectPage(ProductInfoPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<ProductInfoDO>()
                .likeIfPresent(ProductInfoDO::getProductCode, reqVO.getProductCode())
                .likeIfPresent(ProductInfoDO::getProductName, reqVO.getProductName())
                .eqIfPresent(ProductInfoDO::getProductType, reqVO.getProductType())
                .eqIfPresent(ProductInfoDO::getOffShelf, reqVO.getOffShelf())
                .eqIfPresent(ProductInfoDO::getSaleProportion, reqVO.getSaleProportion())
                .eqIfPresent(ProductInfoDO::getWeightSign, reqVO.getWeightSign())
                .eqIfPresent(ProductInfoDO::getPlanDeliveryProduct, reqVO.getPlanDeliveryProduct())
                .eqIfPresent(ProductInfoDO::getEarlyDelivery, reqVO.getEarlyDelivery())
                .eqIfPresent(ProductInfoDO::getNoonDelivery, reqVO.getNoonDelivery())
                .eqIfPresent(ProductInfoDO::getProductCheck, reqVO.getProductCheck())
                .eqIfPresent(ProductInfoDO::getMoonSalePlan, reqVO.getMoonSalePlan())
                .eqIfPresent(ProductInfoDO::getOrderApply, reqVO.getOrderApply())
                .eqIfPresent(ProductInfoDO::getEmptyStatistics, reqVO.getEmptyStatistics())
                .eqIfPresent(ProductInfoDO::getPieceDelivery, reqVO.getPieceDelivery())
                .orderByDesc(ProductInfoDO::getId));
    }

}