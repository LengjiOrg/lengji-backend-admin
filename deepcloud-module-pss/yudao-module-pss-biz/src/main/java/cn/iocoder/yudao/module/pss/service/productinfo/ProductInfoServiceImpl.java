package cn.iocoder.yudao.module.pss.service.productinfo;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.pss.constants.ErrorCodeConstants.PRODUCT_INFO_EXISTS;
import static cn.iocoder.yudao.module.pss.constants.ErrorCodeConstants.PRODUCT_INFO_NOT_EXISTS;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.date.LocalDateTimeUtil;
import cn.hutool.core.util.StrUtil;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.module.pss.controller.admin.productinfo.vo.ProductInfoGetRespVO;
import cn.iocoder.yudao.module.pss.controller.admin.productinfo.vo.ProductInfoPageReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.productinfo.vo.ProductInfoRespVO;
import cn.iocoder.yudao.module.pss.controller.admin.productinfo.vo.ProductInfoSaveReqVO;
import cn.iocoder.yudao.module.pss.dal.dataobject.material.MaterialDO;
import cn.iocoder.yudao.module.pss.dal.dataobject.productinfo.ProductInfoDO;
import cn.iocoder.yudao.module.pss.dal.mysql.material.MaterialMapper;
import cn.iocoder.yudao.module.pss.dal.mysql.productinfo.ProductInfoMapper;
import cn.iocoder.yudao.module.pss.enums.ProductInfoTypeEnum;
import cn.iocoder.yudao.module.pss.utils.CommonUtils;
import cn.iocoder.yudao.module.system.api.user.AdminUserApi;
import cn.iocoder.yudao.module.system.api.user.dto.AdminUserRespDTO;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import jakarta.annotation.Resource;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import org.jetbrains.annotations.NotNull;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

/**
 * 商品信息 Service 实现类
 *
 * @author 超级管理员
 */
@Service
@Validated
public class ProductInfoServiceImpl implements ProductInfoService {

    @Resource
    private ProductInfoMapper productInfoMapper;
    @Resource
    private AdminUserApi adminUserApi;
    @Resource
    private MaterialMapper materialMapper;

    @Override
    public Long createProductInfo(ProductInfoSaveReqVO createReqVO) {
        ProductInfoDO productInfoDO = productInfoMapper.selectOne(
                new LambdaQueryWrapper<ProductInfoDO>().eq(ProductInfoDO::getProductCode, createReqVO.getProductCode()));
        if (productInfoDO != null) {
            throw exception(PRODUCT_INFO_EXISTS);
        }
        // 插入
        ProductInfoDO productInfo = BeanUtils.toBean(createReqVO, ProductInfoDO.class);
        productInfoMapper.insert(productInfo);
        // 返回
        return productInfo.getId();
    }

    @Override
    public void updateProductInfo(ProductInfoSaveReqVO updateReqVO) {
        // 校验存在
        validateProductInfoExists(updateReqVO.getId());
        // 更新
        ProductInfoDO updateObj = BeanUtils.toBean(updateReqVO, ProductInfoDO.class);
        productInfoMapper.updateById(updateObj);
    }

    @Override
    public void deleteProductInfo(Long id) {
        // 校验存在
        validateProductInfoExists(id);
        // 删除
        productInfoMapper.deleteById(id);
    }

    @Override
    public List<ProductInfoDO> getProductInfoList() {
        return productInfoMapper.selectList();
    }

    private void validateProductInfoExists(Long id) {
        if (productInfoMapper.selectById(id) == null) {
            throw exception(PRODUCT_INFO_NOT_EXISTS);
        }
    }

    @Override
    public ProductInfoGetRespVO getProductInfo(Long id) {
        ProductInfoDO productInfoDO = productInfoMapper.selectById(id);
        ProductInfoGetRespVO result = BeanUtils.toBean(productInfoDO, ProductInfoGetRespVO.class);
        if (StrUtil.isNotBlank(productInfoDO.getProductTempCode())) {
            MaterialDO materialDO = materialMapper.selectOne(new LambdaQueryWrapper<MaterialDO>().eq(MaterialDO::getCode, productInfoDO.getProductTempCode()));
            if (materialDO != null) {
                result.setProductTempName(materialDO.getName());
            }
        }
        return result;
    }

    @Override
    public PageResult<ProductInfoRespVO> getProductInfoPage(ProductInfoPageReqVO pageReqVO) {
        if (!pageReqVO.getPageFlag()){
            pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        }
        PageResult<ProductInfoDO> productInfoPageResult = productInfoMapper.selectPage(pageReqVO);
        if (productInfoPageResult == null || CollUtil.isEmpty(productInfoPageResult.getList())) {
            return new PageResult<>();
        }
        List<ProductInfoDO> productList = productInfoPageResult.getList();
        // 获取用户map  key 用户id  value 用户名称
        Map<Long, String> userInfoMap = getUserInfoMap(productList);
        // 获取模板店铺map key code value 店铺名称
        Map<String, String> productTempMap = getProductTempMap(productList);

        List<ProductInfoRespVO> result = new ArrayList<>();
        productList.forEach(item -> {
            ProductInfoRespVO respVO = fillProductInfoRespVO(item, userInfoMap, productTempMap);
            result.add(respVO);
        });
        return new PageResult<>(result, productInfoPageResult.getTotal());
    }

    private Map<String, String> getProductTempMap(List<ProductInfoDO> productList) {
        List<String> productTempCodeList = productList.stream().map(ProductInfoDO::getProductTempCode).filter(StrUtil::isNotBlank).distinct().toList();
        if (CollUtil.isEmpty(productTempCodeList)) {
            return null;
        }
        List<MaterialDO> productInfoTempList = materialMapper.selectList(new LambdaQueryWrapper<MaterialDO>().in(MaterialDO::getCode, productTempCodeList));
        Map<String, String> productTempMap = null;
        if (CollUtil.isNotEmpty(productInfoTempList)) {
            productTempMap = productInfoTempList.stream().collect(Collectors.toMap(MaterialDO::getCode, MaterialDO::getName));
        }
        return productTempMap;
    }


    private Map<Long, String> getUserInfoMap(List<ProductInfoDO> productList) {
        // 获取用户信息
        List<Long> userIdSet = productList.stream().flatMap(item -> Stream.of(item.getCreator(), item.getUpdater()))
                .filter(StrUtil::isNotBlank)
                .map(Long::valueOf)
                .distinct()
                .toList();
        return adminUserApi.getUserList(userIdSet).getCheckedData().stream().collect(Collectors.toMap(AdminUserRespDTO::getId, AdminUserRespDTO::getNickname));
    }

    @NotNull
    private static ProductInfoRespVO fillProductInfoRespVO(ProductInfoDO item, Map<Long, String> userInfoMap, Map<String, String> productTempMap) {
        ProductInfoRespVO respVO = BeanUtils.toBean(item, ProductInfoRespVO.class);
        respVO.setOffShelf(CommonUtils.convertBooleanToString(item.getOffShelf()));
        respVO.setSaleProportion(CommonUtils.convertBooleanToString(item.getSaleProportion()));
        respVO.setWeightSign(CommonUtils.convertBooleanToString(item.getWeightSign()));
        respVO.setPlanDeliveryProduct(CommonUtils.convertBooleanToString(item.getPlanDeliveryProduct()));
        respVO.setEarlyDelivery(CommonUtils.convertBooleanToString(item.getEarlyDelivery()));
        respVO.setMoonSalePlan(CommonUtils.convertBooleanToString(item.getMoonSalePlan()));
        respVO.setProductCheck(CommonUtils.convertBooleanToString(item.getProductCheck()));
        respVO.setOrderApply(CommonUtils.convertBooleanToString(item.getOrderApply()));
        respVO.setNoonDelivery(CommonUtils.convertBooleanToString(item.getNoonDelivery()));
        respVO.setEmptyStatistics(CommonUtils.convertBooleanToString(item.getEmptyStatistics()));
        respVO.setPieceDelivery(CommonUtils.convertBooleanToString(item.getPieceDelivery()));
        respVO.setCreateTime(LocalDateTimeUtil.formatNormal(item.getCreateTime()));
        respVO.setUpdateTime(LocalDateTimeUtil.formatNormal(item.getUpdateTime()));
        respVO.setProductType(ProductInfoTypeEnum.getByCode(respVO.getProductType()));
        if (StrUtil.isNotEmpty(item.getProductTempCode())) {
            respVO.setProductTempName(productTempMap.get(item.getProductTempCode()));
        }
        if (StrUtil.isNotBlank(item.getCreator())) {
            respVO.setCreator(userInfoMap.get(Long.valueOf(item.getCreator())));
        }
        if (StrUtil.isNotBlank(item.getUpdater())) {
            respVO.setUpdater(userInfoMap.get(Long.valueOf(item.getUpdater())));
        }
        return respVO;
    }


}