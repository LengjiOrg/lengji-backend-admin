package cn.iocoder.yudao.module.pss.service.productsummarydetails;

import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.mybatis.core.query.MPJLambdaWrapperX;
import cn.iocoder.yudao.module.pss.controller.admin.productsummarydetails.vo.ProductSummaryDetailsReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.productsummarydetails.vo.ProductSummaryDetailsRespVO;
import cn.iocoder.yudao.module.pss.controller.admin.productsummarydetails.vo.ProductSummaryDetailsSaveReqVO;
import cn.iocoder.yudao.module.pss.dal.dataobject.material.MaterialDO;
import cn.iocoder.yudao.module.pss.dal.dataobject.productinfo.ProductInfoDO;
import cn.iocoder.yudao.module.pss.dal.dataobject.productsummary.ProductSummaryDO;
import cn.iocoder.yudao.module.pss.dal.dataobject.productsummarydetails.ProductSummaryDetailsDO;
import cn.iocoder.yudao.module.pss.dal.mysql.productsummarydetails.ProductSummaryDetailsMapper;
import com.github.yulichang.wrapper.MPJLambdaWrapper;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.util.List;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.pss.constants.ErrorCodeConstants.PRODUCT_SUMMARY_DETAILS_NOT_EXISTS;

/**
 * 成品产量汇总明细 Service 实现类
 *
 * @author 超级管理员
 */
@Service
@Validated
public class ProductSummaryDetailsServiceImpl implements ProductSummaryDetailsService {

    @Resource
    private ProductSummaryDetailsMapper productSummaryDetailsMapper;

    @Override
    public Integer createProductSummaryDetails(ProductSummaryDetailsSaveReqVO createReqVO) {
        // 插入
        ProductSummaryDetailsDO productSummaryDetails = BeanUtils.toBean(createReqVO, ProductSummaryDetailsDO.class);
        productSummaryDetailsMapper.insert(productSummaryDetails);
        // 返回
        return productSummaryDetails.getId();
    }

    @Override
    public void updateProductSummaryDetails(ProductSummaryDetailsSaveReqVO updateReqVO) {
        // 校验存在
        validateProductSummaryDetailsExists(updateReqVO.getId());
        // 更新
        ProductSummaryDetailsDO updateObj = BeanUtils.toBean(updateReqVO, ProductSummaryDetailsDO.class);
        productSummaryDetailsMapper.updateById(updateObj);
    }

    @Override
    public void deleteProductSummaryDetails(Integer id) {
        // 校验存在
        validateProductSummaryDetailsExists(id);
        // 删除
        productSummaryDetailsMapper.deleteById(id);
    }

    private void validateProductSummaryDetailsExists(Integer id) {
        if (productSummaryDetailsMapper.selectById(id) == null) {
            throw exception(PRODUCT_SUMMARY_DETAILS_NOT_EXISTS);
        }
    }

    @Override
    public ProductSummaryDetailsDO getProductSummaryDetails(Integer id) {
        return productSummaryDetailsMapper.selectById(id);
    }

    @Override
    public List<ProductSummaryDetailsRespVO> getProductSummaryDetailsList(ProductSummaryDetailsReqVO reqVO) {
        MPJLambdaWrapper<ProductSummaryDetailsDO> queryWrapper = new MPJLambdaWrapperX<ProductSummaryDetailsDO>()
                .leftJoin(ProductSummaryDO.class, ProductSummaryDO::getProductionDate, ProductSummaryDetailsDO::getProductionDate)
                .leftJoin(ProductInfoDO.class, ProductInfoDO::getProductCode, ProductSummaryDetailsDO::getProductCode)
                .leftJoin(MaterialDO.class, MaterialDO::getCode, ProductSummaryDetailsDO::getProductCode)
                .eqIfPresent(ProductSummaryDO::getId, reqVO.getId())
                .likeIfPresent(ProductSummaryDetailsDO::getProductCode, reqVO.getProductCode())
                .likeIfPresent(ProductInfoDO::getProductName, reqVO.getProductName())
                .selectAll(ProductSummaryDetailsDO.class)
                .selectAs(ProductInfoDO::getProductName, ProductSummaryDetailsRespVO::getProductName)
                .selectAs(MaterialDO::getUnitName, ProductSummaryDetailsRespVO::getUnitName);
        return productSummaryDetailsMapper.selectJoinList(ProductSummaryDetailsRespVO.class, queryWrapper);
    }

}