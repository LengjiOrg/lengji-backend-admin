package cn.iocoder.yudao.module.pss.service.productsummary;

import cn.hutool.core.collection.CollUtil;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.module.pss.controller.admin.productsummary.vo.ProductSummaryPageReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.productsummary.vo.ProductSummaryRespVO;
import cn.iocoder.yudao.module.pss.controller.admin.productsummary.vo.ProductSummarySaveReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.productsummarydetails.vo.ProductSummaryDetailsReqVO;
import cn.iocoder.yudao.module.pss.dal.dataobject.productsummary.ProductSummaryDO;
import cn.iocoder.yudao.module.pss.dal.mysql.productsummary.ProductSummaryMapper;
import cn.iocoder.yudao.module.pss.service.productsummarydetails.ProductSummaryDetailsService;
import cn.iocoder.yudao.module.system.api.user.AdminUserApi;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.util.List;
import java.util.Map;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.pss.constants.ErrorCodeConstants.PRODUCT_SUMMARY_NOT_EXISTS;
import static cn.iocoder.yudao.module.pss.utils.UserInfoUtil.fetchUserInfoMap;

/**
 * 成品产量汇总 Service 实现类
 *
 * @author 超级管理员
 */
@Service
@Validated
public class ProductSummaryServiceImpl implements ProductSummaryService {

    @Resource
    private ProductSummaryMapper productSummaryMapper;

    @Resource
    private AdminUserApi adminUserApi;

    @Resource
    private ProductSummaryDetailsService productSummaryDetailsService;

    @Override
    public Integer createProductSummary(ProductSummarySaveReqVO createReqVO) {
        // 插入
        ProductSummaryDO productSummary = BeanUtils.toBean(createReqVO, ProductSummaryDO.class);
        productSummaryMapper.insert(productSummary);
        // 返回
        return productSummary.getId();
    }

    @Override
    public void updateProductSummary(ProductSummarySaveReqVO updateReqVO) {
        // 校验存在
        validateProductSummaryExists(updateReqVO.getId());
        // 更新
        ProductSummaryDO updateObj = BeanUtils.toBean(updateReqVO, ProductSummaryDO.class);
        productSummaryMapper.updateById(updateObj);
    }

    @Override
    public void deleteProductSummary(Integer id) {
        // 校验存在
        validateProductSummaryExists(id);
        // 删除
        productSummaryMapper.deleteById(id);
    }

    private void validateProductSummaryExists(Integer id) {
        if (productSummaryMapper.selectById(id) == null) {
            throw exception(PRODUCT_SUMMARY_NOT_EXISTS);
        }
    }

    @Override
    public ProductSummaryRespVO getProductSummary(Integer id, String productCode, String productName) {
        PageResult<ProductSummaryRespVO> pageResult = this.getProductSummaryPage(new ProductSummaryPageReqVO().setId(id));
        if (CollUtil.isEmpty(pageResult.getList())) {
            return null;
        }
        ProductSummaryRespVO respVO = pageResult.getList().get(0);
        ProductSummaryDetailsReqVO reqVO = new ProductSummaryDetailsReqVO();
        reqVO.setId(id);
        reqVO.setProductCode(productCode);
        reqVO.setProductName(productName);
        respVO.setDetails(productSummaryDetailsService.getProductSummaryDetailsList(reqVO));
        return respVO;
    }

    @Override
    public PageResult<ProductSummaryRespVO> getProductSummaryPage(ProductSummaryPageReqVO pageReqVO) {
        PageResult<ProductSummaryRespVO> pageResult = BeanUtils.toBean(productSummaryMapper.selectPage(pageReqVO), ProductSummaryRespVO.class);
        if (CollUtil.isNotEmpty(pageResult.getList())) {
            List<ProductSummaryRespVO> list = pageResult.getList();
            // 获取用户信息
            Map<Long, String> userInfoMap = fetchUserInfoMap(list, ProductSummaryRespVO::getCreator, ProductSummaryRespVO::getUpdater, adminUserApi);
            for (ProductSummaryRespVO respVO : list) {
                respVO.setCreator(userInfoMap.get(Long.valueOf(respVO.getCreator())));
                respVO.setUpdater(userInfoMap.get(Long.valueOf(respVO.getUpdater())));
            }
        }
        return pageResult;
    }

}