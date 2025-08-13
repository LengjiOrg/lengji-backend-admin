package cn.iocoder.yudao.module.pss.service.productscaledetails;

import cn.hutool.core.collection.CollUtil;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.mybatis.core.query.MPJLambdaWrapperX;
import cn.iocoder.yudao.module.pss.controller.admin.productinfo.vo.ProductRespVO;
import cn.iocoder.yudao.module.pss.controller.admin.productscale.vo.ProductScaleSaveReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.productscaledetails.vo.ProductScaleDetailsReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.productscaledetails.vo.ProductScaleDetailsRespVO;
import cn.iocoder.yudao.module.pss.controller.admin.productscaledetails.vo.ProductScaleDetailsSaveReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.productscaledetails.vo.ProductScaleReqVO;
import cn.iocoder.yudao.module.pss.dal.dataobject.material.MaterialDO;
import cn.iocoder.yudao.module.pss.dal.dataobject.productinfo.ProductInfoDO;
import cn.iocoder.yudao.module.pss.dal.dataobject.productscale.ProductScaleDO;
import cn.iocoder.yudao.module.pss.dal.dataobject.productscaledetails.ProductScaleDetailsDO;
import cn.iocoder.yudao.module.pss.dal.mysql.productinfo.ProductInfoMapper;
import cn.iocoder.yudao.module.pss.dal.mysql.productscale.ProductScaleMapper;
import cn.iocoder.yudao.module.pss.dal.mysql.productscaledetails.ProductScaleDetailsMapper;
import cn.iocoder.yudao.module.pss.enums.PssStateEnum;
import cn.iocoder.yudao.module.pss.service.productscale.ProductScaleService;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.github.yulichang.wrapper.MPJLambdaWrapper;
import jakarta.annotation.Resource;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import java.math.RoundingMode;
import java.util.Comparator;
import java.util.List;

/**
 * 成品单个称重明细 Service 实现类
 *
 * @author 超级管理员
 */
@Service
@Validated
public class ProductScaleDetailsServiceImpl implements ProductScaleDetailsService {

    @Resource
    private ProductScaleDetailsMapper productScaleDetailsMapper;

    @Resource
    @Lazy
    private ProductScaleService productScaleService;

    @Resource
    private ProductScaleMapper productScaleMapper;

    @Resource
    private ProductInfoMapper productInfoMapper;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public ProductScaleDetailsDO createProductScaleDetails(ProductScaleDetailsSaveReqVO createReqVO) {
        // 插入
        ProductScaleDetailsDO productScaleDetails = BeanUtils.toBean(createReqVO, ProductScaleDetailsDO.class);
        ProductInfoDO productInfoDO = productInfoMapper.selectOne(ProductInfoDO::getProductCode, createReqVO.getProductCode());
        productScaleDetails.setOneProductAmount(productInfoDO.getSaleAmount()
                .multiply(productScaleDetails.getQuantity())
                .divide(productScaleDetails.getPiecesQty(), 2, RoundingMode.HALF_UP));
        productScaleDetails.setOriginOneProductAmount(productInfoDO.getOneProductAmount());
        productScaleDetails.setAmountDiff(productScaleDetails.getOneProductAmount().subtract(productScaleDetails.getOriginOneProductAmount()));
        productScaleDetails.setQuantityDiff(productScaleDetails.getAmountDiff().divide(productInfoDO.getSaleAmount(), 3, RoundingMode.HALF_UP));
        productScaleDetailsMapper.insert(productScaleDetails);
        return productScaleDetails;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateProductScaleDetails(ProductScaleDetailsSaveReqVO updateReqVO) {
        // 更新
        List<ProductScaleDetailsSaveReqVO> detailsList = updateReqVO.getDetailsList();
        if (CollUtil.isNotEmpty(detailsList)){
            List<ProductScaleDetailsDO> list = BeanUtils.toBean(detailsList, ProductScaleDetailsDO.class);
            productScaleDetailsMapper.updateBatch(list);
        }
    }

    @Override
    public List<ProductScaleDetailsRespVO> getProductScaleDetailsList(ProductScaleDetailsReqVO reqVO) {
        MPJLambdaWrapper<ProductScaleDetailsDO> queryWrapper = new MPJLambdaWrapperX<ProductScaleDetailsDO>()
                .leftJoin(ProductScaleDO.class, ProductScaleDO::getScaleNo, ProductScaleDetailsDO::getScaleNo)
                .leftJoin(ProductInfoDO.class, ProductInfoDO::getProductCode, ProductScaleDetailsDO::getProductCode)
                .leftJoin(MaterialDO.class, MaterialDO::getCode, ProductScaleDetailsDO::getProductCode)
                .eqIfPresent(ProductScaleDetailsDO::getScaleNo, reqVO.getScaleNo())
                .likeIfPresent(ProductScaleDetailsDO::getProductCode, reqVO.getProductCode())
                .likeIfPresent(ProductInfoDO::getProductName, reqVO.getProductName())
                .selectAll(ProductScaleDetailsDO.class)
                .selectAs(ProductInfoDO::getProductName, ProductScaleDetailsRespVO::getProductName)
                .selectAs(ProductInfoDO::getSaleAmount, ProductScaleDetailsRespVO::getSaleAmount)
                .selectAs(MaterialDO::getUnitName, ProductScaleDetailsRespVO::getUnitName);
        return productScaleDetailsMapper.selectJoinList(ProductScaleDetailsRespVO.class, queryWrapper);
    }

    @Override
    public List<ProductRespVO> queryScaleProductList() {
        List<ProductInfoDO> result = productInfoMapper.selectList(ProductInfoDO::getWeightSign, true);
        return BeanUtils.toBean(result, ProductRespVO.class).stream().sorted(Comparator.comparing(ProductRespVO::getProductCode)).toList();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void submitScaleResult(ProductScaleReqVO reqVO) {
        ProductScaleDetailsSaveReqVO saveReqVO = BeanUtils.toBean(reqVO, ProductScaleDetailsSaveReqVO.class);
        ProductScaleDO productScaleDO = productScaleMapper.selectOne(ProductScaleDO::getScaleDate, reqVO.getScaleDate());
        if (productScaleDO == null) {
            String scaleNo = productScaleService.createProductScale(BeanUtils.toBean(reqVO, ProductScaleSaveReqVO.class));
            saveReqVO.setScaleNo(scaleNo);
            this.createProductScaleDetails(saveReqVO);
        }else {
            LambdaUpdateWrapper<ProductScaleDetailsDO> wrapper = new LambdaUpdateWrapper<ProductScaleDetailsDO>()
                    .eq(ProductScaleDetailsDO::getScaleNo, productScaleDO.getScaleNo())
                    .eq(ProductScaleDetailsDO::getProductCode, saveReqVO.getProductCode());
            productScaleDetailsMapper.delete(wrapper);
            ProductScaleDetailsDO productScaleDetails = this.createProductScaleDetails(saveReqVO);
            if (PssStateEnum.SUBMITTED.getState().equals(productScaleDO.getState())) {
                LambdaUpdateWrapper<ProductInfoDO> updateWrapper = new LambdaUpdateWrapper<>();
                updateWrapper.set(ProductInfoDO::getOneProductAmount, productScaleDetails.getOneProductAmount())
                        .eq(ProductInfoDO::getProductCode, productScaleDetails.getProductCode());
                productInfoMapper.update(null, updateWrapper);
            }
        }
    }

}