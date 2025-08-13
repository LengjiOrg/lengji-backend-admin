package cn.iocoder.yudao.module.pss.service.productionpotdetails;

import cn.hutool.core.collection.CollUtil;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.mybatis.core.query.MPJLambdaWrapperX;
import cn.iocoder.yudao.module.pss.controller.admin.productionpotdetails.vo.ProductionPotDetailsRefreshVO;
import cn.iocoder.yudao.module.pss.controller.admin.productionpotdetails.vo.ProductionPotDetailsReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.productionpotdetails.vo.ProductionPotDetailsRespVO;
import cn.iocoder.yudao.module.pss.controller.admin.productionpotdetails.vo.ProductionPotDetailsSaveReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.productionsinglepotconfig.vo.ProductionSinglePotConfigPageReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.productionsinglepotconfig.vo.ProductionSinglePotConfigRespVO;
import cn.iocoder.yudao.module.pss.dal.dataobject.material.MaterialDO;
import cn.iocoder.yudao.module.pss.dal.dataobject.productionpotdetails.ProductionPotDetailsDO;
import cn.iocoder.yudao.module.pss.dal.mysql.productionpotdetails.ProductionPotDetailsMapper;
import cn.iocoder.yudao.module.pss.service.productionsinglepotconfig.ProductionSinglePotConfigService;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.framework.common.pojo.PageParam.PAGE_SIZE_NONE;
import static cn.iocoder.yudao.module.pss.constants.ErrorCodeConstants.PRODUCTION_POT_DETAILS_NOT_EXISTS;

/**
 * 生产计划凑锅详情 Service 实现类
 *
 * @author 超级管理员
 */
@Service
@Validated
public class ProductionPotDetailsServiceImpl implements ProductionPotDetailsService {

    @Resource
    private ProductionPotDetailsMapper productionPotDetailsMapper;

    @Resource
    private ProductionSinglePotConfigService productionSinglePotConfigService;

    @Override
    public Integer createProductionPotDetails(ProductionPotDetailsSaveReqVO createReqVO) {
        // 插入
        ProductionPotDetailsDO productionPotDetails = BeanUtils.toBean(createReqVO, ProductionPotDetailsDO.class);
        productionPotDetailsMapper.insert(productionPotDetails);
        // 返回
        return productionPotDetails.getId();
    }

    @Override
    public void updateProductionPotDetails(ProductionPotDetailsSaveReqVO updateReqVO) {
        // 校验存在
        validateProductionPotDetailsExists(updateReqVO.getId());
        // 更新
        ProductionPotDetailsDO updateObj = BeanUtils.toBean(updateReqVO, ProductionPotDetailsDO.class);
        productionPotDetailsMapper.updateById(updateObj);
    }

    @Override
    public void deleteProductionPotDetails(Integer id) {
        // 校验存在
        validateProductionPotDetailsExists(id);
        // 删除
        productionPotDetailsMapper.deleteById(id);
    }

    private void validateProductionPotDetailsExists(Integer id) {
        if (productionPotDetailsMapper.selectById(id) == null) {
            throw exception(PRODUCTION_POT_DETAILS_NOT_EXISTS);
        }
    }

    @Override
    public ProductionPotDetailsRespVO getProductionPotDetails(Integer id) {
        List<ProductionPotDetailsRespVO> result = this.getProductionPotDetailsList(new ProductionPotDetailsReqVO().setId(id));
        if (CollUtil.isEmpty(result)){
            return null;
        }
        return result.get(0);
    }

    @Override
    public List<ProductionPotDetailsRespVO> getProductionPotDetailsList(ProductionPotDetailsReqVO reqVO) {
        MPJLambdaWrapperX<ProductionPotDetailsDO> wrapper = new MPJLambdaWrapperX<>();
        wrapper.leftJoin(MaterialDO.class, MaterialDO::getCode, ProductionPotDetailsDO::getProductCode)
                .eqIfPresent(ProductionPotDetailsDO::getId, reqVO.getId())
                .eqIfPresent(ProductionPotDetailsDO::getProductionNo, reqVO.getProductionNo())
                .selectAll(ProductionPotDetailsDO.class)
                .selectAs(MaterialDO::getName, ProductionPotDetailsRespVO::getProductName);
        return productionPotDetailsMapper.selectJoinList(ProductionPotDetailsRespVO.class, wrapper);
    }

    @Override
    public List<ProductionPotDetailsRefreshVO> refreshConfig(ProductionPotDetailsRefreshVO reqVO) {
        List<ProductionPotDetailsRefreshVO> refreshVOList = reqVO != null ? reqVO.getRefreshVOList() : null;
        if (CollUtil.isEmpty(refreshVOList)) {
            return new ArrayList<>();
        }

        List<String> productCodeList = refreshVOList.stream()
                .map(ProductionPotDetailsRefreshVO::getProductCode)
                .toList();

        if (CollUtil.isEmpty(productCodeList)) {
            return refreshVOList;
        }

        ProductionSinglePotConfigPageReqVO configPageReqVO = new ProductionSinglePotConfigPageReqVO();
        configPageReqVO.setPageSize(PAGE_SIZE_NONE);
        configPageReqVO.setMaterialCodeList(productCodeList);

        List<ProductionSinglePotConfigRespVO> configRespVOList = productionSinglePotConfigService
                .getProductionSinglePotConfigPage(configPageReqVO).getList();

        if (CollUtil.isEmpty(configRespVOList)) {
            return refreshVOList;
        }

        // 使用Map提高查找效率
        Map<String, ProductionSinglePotConfigRespVO> configMap = configRespVOList.stream()
                .filter(config -> config != null && config.getMaterialCode() != null)
                .collect(Collectors.toMap(ProductionSinglePotConfigRespVO::getMaterialCode,
                        config -> config, (existing, replacement) -> existing));

        for (ProductionPotDetailsRefreshVO refreshVO : refreshVOList) {
            if (refreshVO == null || refreshVO.getProductCode() == null) {
                continue;
            }

            ProductionSinglePotConfigRespVO configRespVO = configMap.get(refreshVO.getProductCode());
            if (configRespVO == null) {
                continue;
            }
            // 检查各个字段是否不相等，如果任一字段不相等则设置修改标识为true
            boolean isModified = isFieldDifferent(configRespVO.getMagnificationRatio(), refreshVO.getMagnificationRatio()) ||
                    isFieldDifferent(configRespVO.getFinalProductionPotStandard(), refreshVO.getFullSinglePotStandard()) ||
                    isFieldDifferent(configRespVO.getSemiProductionPotStandard(), refreshVO.getHalfSinglePotStandard()) ||
                    isFieldDifferent(configRespVO.getRowMaterialPotStandard(), refreshVO.getRawMaterialPotStandard());
            refreshVO.setModifyFlag(isModified);
            refreshVO.setMagnificationRatio(configRespVO.getMagnificationRatio());
            refreshVO.setFullSinglePotStandard(configRespVO.getFinalProductionPotStandard());
            refreshVO.setHalfSinglePotStandard(configRespVO.getSemiProductionPotStandard());
            refreshVO.setRawMaterialPotStandard(configRespVO.getRowMaterialPotStandard());
        }

        return refreshVOList;
    }

    /**
     * 比较两个字段是否不同（处理null值情况）
     */
    private boolean isFieldDifferent(Object configValue, Object refreshValue) {
        // 如果两个值都为null，则认为相同
        if (configValue == null && refreshValue == null) {
            return false;
        }
        // 如果其中一个为null，则认为不同
        if (configValue == null || refreshValue == null) {
            return true;
        }
        // 如果两个值都不为null，则比较它们的值
        if (configValue instanceof Comparable && refreshValue instanceof Comparable) {
            try {
                return ((Comparable) configValue).compareTo(refreshValue) != 0;
            } catch (ClassCastException e) {
                // 类型不匹配时，使用equals比较
                return !configValue.equals(refreshValue);
            }
        }
        return !configValue.equals(refreshValue);
    }

}