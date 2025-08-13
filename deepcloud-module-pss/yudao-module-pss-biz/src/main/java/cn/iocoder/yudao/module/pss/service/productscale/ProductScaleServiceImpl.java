package cn.iocoder.yudao.module.pss.service.productscale;

import cn.hutool.core.collection.CollUtil;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.module.pss.controller.admin.productscale.vo.ProductScalePageReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.productscale.vo.ProductScaleRespVO;
import cn.iocoder.yudao.module.pss.controller.admin.productscale.vo.ProductScaleSaveReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.productscaledetails.vo.ProductScaleDetailsReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.productscaledetails.vo.ProductScaleDetailsRespVO;
import cn.iocoder.yudao.module.pss.dal.dataobject.productinfo.ProductInfoDO;
import cn.iocoder.yudao.module.pss.dal.dataobject.productscale.ProductScaleDO;
import cn.iocoder.yudao.module.pss.dal.mysql.productinfo.ProductInfoMapper;
import cn.iocoder.yudao.module.pss.dal.mysql.productscale.ProductScaleMapper;
import cn.iocoder.yudao.module.pss.dal.redis.PssNoRedisDao;
import cn.iocoder.yudao.module.pss.enums.PssStateEnum;
import cn.iocoder.yudao.module.pss.service.productscaledetails.ProductScaleDetailsService;
import cn.iocoder.yudao.module.system.api.user.AdminUserApi;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.framework.web.core.util.WebFrameworkUtils.getLoginUserId;
import static cn.iocoder.yudao.module.pss.constants.ErrorCodeConstants.PRODUCT_SCALE_NOT_EXISTS;
import static cn.iocoder.yudao.module.pss.utils.UserInfoUtil.fetchUserInfoMap;

/**
 * 成品单个称重 Service 实现类
 *
 * @author 超级管理员
 */
@Service
@Validated
public class ProductScaleServiceImpl implements ProductScaleService {

    @Resource
    private ProductScaleMapper productScaleMapper;

    @Resource
    private ProductScaleDetailsService productScaleDetailsService;

    @Resource
    private ProductInfoMapper productInfoMapper;

    @Resource
    private AdminUserApi adminUserApi;

    @Resource
    private PssNoRedisDao pssNoRedisDao;

    @Override
    public String createProductScale(ProductScaleSaveReqVO createReqVO) {
        // 插入
        ProductScaleDO productScale = BeanUtils.toBean(createReqVO, ProductScaleDO.class);
        String scaleNo = pssNoRedisDao.generate(PssNoRedisDao.PRODUCT_SCALE_NO_PREFIX, "");
        productScale.setScaleNo(scaleNo);
        productScale.setState(PssStateEnum.UNSUBMITTED.getState());
        productScaleMapper.insert(productScale);
        // 返回
        return productScale.getScaleNo();
    }

    @Override
    public void deleteProductScale(Integer id) {
        // 校验存在
        validateProductScaleExists(id);
        // 删除
        productScaleMapper.deleteById(id);
    }

    private void validateProductScaleExists(Integer id) {
        if (productScaleMapper.selectById(id) == null) {
            throw exception(PRODUCT_SCALE_NOT_EXISTS);
        }
    }

    @Override
    public ProductScaleRespVO getProductScale(Integer id, String productCode, String productName) {
        PageResult<ProductScaleRespVO> pageResult = this.getProductScalePage(new ProductScalePageReqVO().setId(id));
        if (CollUtil.isEmpty(pageResult.getList())) {
            return null;
        }
        ProductScaleRespVO respVO = pageResult.getList().get(0);
        ProductScaleDetailsReqVO reqVO = new ProductScaleDetailsReqVO();
        reqVO.setScaleNo(respVO.getScaleNo());
        reqVO.setProductCode(productCode);
        reqVO.setProductName(productName);
        respVO.setDetails(productScaleDetailsService.getProductScaleDetailsList(reqVO));
        return respVO;
    }

    @Override
    public PageResult<ProductScaleRespVO> getProductScalePage(ProductScalePageReqVO pageReqVO) {
        PageResult<ProductScaleRespVO> pageResult = BeanUtils.toBean(productScaleMapper.selectPage(pageReqVO), ProductScaleRespVO.class);
        if (CollUtil.isNotEmpty(pageResult.getList())) {
            List<ProductScaleRespVO> list = pageResult.getList();
            // 获取用户信息
            Map<Long, String> userInfoMap = fetchUserInfoMap(list, ProductScaleRespVO::getCreator, ProductScaleRespVO::getUpdater, adminUserApi);
            for (ProductScaleRespVO respVO : list) {
                respVO.setStateName(PssStateEnum.getByState(respVO.getState()));
                respVO.setCreator(userInfoMap.get(Long.valueOf(respVO.getCreator())));
                respVO.setUpdater(userInfoMap.get(Long.valueOf(respVO.getUpdater())));
            }
        }
        return pageResult;
    }

    @Override
    public void submitProductScale(Integer id) {
        LambdaUpdateWrapper<ProductScaleDO> updateWrapper = new LambdaUpdateWrapper<>();
        updateWrapper.set(ProductScaleDO::getState, PssStateEnum.SUBMITTED.getState())
                .eq(ProductScaleDO::getId, id);
        productScaleMapper.update(updateWrapper);
        ProductScaleRespVO productScale = this.getProductScale(id, null, null);
        List<ProductScaleDetailsRespVO> details = productScale.getDetails();
        if (CollUtil.isNotEmpty(details)) {
            Map<String, BigDecimal> amountMap = details.stream().collect(Collectors.toMap(ProductScaleDetailsRespVO::getProductCode, ProductScaleDetailsRespVO::getOneProductAmount));
            List<String> productCodeList = details.stream().map(ProductScaleDetailsRespVO::getProductCode).toList();
            LambdaQueryWrapper<ProductInfoDO> queryWrapper = new LambdaQueryWrapper<>();
            queryWrapper.in(ProductInfoDO::getProductCode, productCodeList);
            List<ProductInfoDO> productInfoList = productInfoMapper.selectList(queryWrapper);
            for (ProductInfoDO infoDO : productInfoList) {
                infoDO.setOneProductAmount(amountMap.get(infoDO.getProductCode()));
                infoDO.setUpdater(getLoginUserId().toString());
                infoDO.setUpdateTime(null);
            }
            productInfoMapper.updateBatch(productInfoList);
        }
    }

    @Override
    public void recallProductScale(Integer id) {
        LambdaUpdateWrapper<ProductScaleDO> updateWrapper = new LambdaUpdateWrapper<>();
        updateWrapper.set(ProductScaleDO::getState, PssStateEnum.UNSUBMITTED.getState())
                .eq(ProductScaleDO::getId, id);
        productScaleMapper.update(updateWrapper);
        ProductScaleRespVO productScale = this.getProductScale(id, null, null);
        List<ProductScaleDetailsRespVO> details = productScale.getDetails();
        if (CollUtil.isNotEmpty(details)) {
            Map<String, BigDecimal> amountMap = details.stream().collect(Collectors.toMap(ProductScaleDetailsRespVO::getProductCode, ProductScaleDetailsRespVO::getOriginOneProductAmount));
            List<String> productCodeList = details.stream().map(ProductScaleDetailsRespVO::getProductCode).toList();
            LambdaQueryWrapper<ProductInfoDO> queryWrapper = new LambdaQueryWrapper<>();
            queryWrapper.in(ProductInfoDO::getProductCode, productCodeList);
            List<ProductInfoDO> productInfoList = productInfoMapper.selectList(queryWrapper);
            for (ProductInfoDO infoDO : productInfoList) {
                infoDO.setOneProductAmount(amountMap.get(infoDO.getProductCode()));
                infoDO.setUpdater(getLoginUserId().toString());
                infoDO.setUpdateTime(null);
            }
            productInfoMapper.updateBatch(productInfoList);
        }
    }

}