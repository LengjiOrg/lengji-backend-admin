package cn.iocoder.yudao.module.pss.service.distributeninemodifyproduct;

import cn.hutool.core.collection.CollUtil;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.mybatis.core.query.MPJLambdaWrapperX;
import cn.iocoder.yudao.module.pss.controller.admin.distributeninemodifyproduct.vo.DistributeNineModifyProductReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.distributeninemodifyproduct.vo.DistributeNineModifyProductRespVO;
import cn.iocoder.yudao.module.pss.controller.admin.distributeninemodifyproduct.vo.DistributeNineModifyProductSaveReqVO;
import cn.iocoder.yudao.module.pss.dal.dataobject.distributeninemodifyproduct.DistributeNineModifyProductDO;
import cn.iocoder.yudao.module.pss.dal.dataobject.productinfo.ProductInfoDO;
import cn.iocoder.yudao.module.pss.dal.mysql.distributeninemodifyproduct.DistributeNineModifyProductMapper;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.util.List;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.pss.constants.ErrorCodeConstants.DISTRIBUTE_NINE_MODIFY_PRODUCT_NOT_EXISTS;

/**
 * 九点配调整商品编码 Service 实现类
 *
 * @author 超级管理员
 */
@Service
@Validated
public class DistributeNineModifyProductServiceImpl implements DistributeNineModifyProductService {

    @Resource
    private DistributeNineModifyProductMapper distributeNineModifyProductMapper;

    @Override
    public Integer createDistributeNineModifyProduct(DistributeNineModifyProductSaveReqVO createReqVO) {
        // 插入
        DistributeNineModifyProductDO distributeNineModifyProduct = BeanUtils.toBean(createReqVO, DistributeNineModifyProductDO.class);
        distributeNineModifyProductMapper.insert(distributeNineModifyProduct);
        // 返回
        return distributeNineModifyProduct.getId();
    }

    @Override
    public void updateDistributeNineModifyProduct(DistributeNineModifyProductSaveReqVO updateReqVO) {
        // 校验存在
        validateDistributeNineModifyProductExists(updateReqVO.getId());
        // 更新
        DistributeNineModifyProductDO updateObj = BeanUtils.toBean(updateReqVO, DistributeNineModifyProductDO.class);
        distributeNineModifyProductMapper.updateById(updateObj);
    }

    @Override
    public void deleteDistributeNineModifyProduct(Integer id) {
        // 校验存在
        validateDistributeNineModifyProductExists(id);
        // 删除
        distributeNineModifyProductMapper.deleteById(id);
    }

    private void validateDistributeNineModifyProductExists(Integer id) {
        if (distributeNineModifyProductMapper.selectById(id) == null) {
            throw exception(DISTRIBUTE_NINE_MODIFY_PRODUCT_NOT_EXISTS);
        }
    }

    @Override
    public DistributeNineModifyProductRespVO getDistributeNineModifyProduct(Integer id) {
        List<DistributeNineModifyProductRespVO> result = this.getDistributeNineModifyProductList(new DistributeNineModifyProductReqVO().setId(id));
        if (CollUtil.isEmpty(result)){
            return null;
        }
        return result.get(0);
    }

    @Override
    public List<DistributeNineModifyProductRespVO> getDistributeNineModifyProductList(DistributeNineModifyProductReqVO reqVO) {
        MPJLambdaWrapperX<DistributeNineModifyProductDO> wrapper = new MPJLambdaWrapperX<DistributeNineModifyProductDO>()
                .leftJoin(ProductInfoDO.class, ProductInfoDO::getProductCode, DistributeNineModifyProductDO::getProductCode)
                .eqIfPresent(DistributeNineModifyProductDO::getId, reqVO.getId())
                .eqIfPresent(DistributeNineModifyProductDO::getResultNo, reqVO.getResultNo())
                .likeIfPresent(ProductInfoDO::getProductName, reqVO.getProductName())
                .selectAll(DistributeNineModifyProductDO.class)
                .selectAs(ProductInfoDO::getProductName, DistributeNineModifyProductRespVO::getProductName);
        return distributeNineModifyProductMapper.selectJoinList(DistributeNineModifyProductRespVO.class, wrapper);
    }

}