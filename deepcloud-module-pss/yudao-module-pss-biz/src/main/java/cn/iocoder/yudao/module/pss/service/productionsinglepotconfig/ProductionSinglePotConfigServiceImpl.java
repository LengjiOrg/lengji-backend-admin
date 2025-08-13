package cn.iocoder.yudao.module.pss.service.productionsinglepotconfig;

import cn.hutool.core.collection.CollUtil;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.mybatis.core.query.MPJLambdaWrapperX;
import cn.iocoder.yudao.module.pss.controller.admin.productionsinglepotconfig.vo.ProductionSinglePotConfigPageReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.productionsinglepotconfig.vo.ProductionSinglePotConfigRespVO;
import cn.iocoder.yudao.module.pss.controller.admin.productionsinglepotconfig.vo.ProductionSinglePotConfigSaveReqVO;
import cn.iocoder.yudao.module.pss.dal.dataobject.material.MaterialDO;
import cn.iocoder.yudao.module.pss.dal.dataobject.productionsinglepotconfig.ProductionSinglePotConfigDO;
import cn.iocoder.yudao.module.pss.dal.mysql.productionsinglepotconfig.ProductionSinglePotConfigMapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.pss.constants.ErrorCodeConstants.PRODUCTION_SINGLE_POT_CONFIG_EXISTS;
import static cn.iocoder.yudao.module.pss.constants.ErrorCodeConstants.PRODUCTION_SINGLE_POT_CONFIG_NOT_EXISTS;

/**
 * 生产计划单锅参数 Service 实现类
 *
 * @author 超级管理员
 */
@Service
@Validated
public class ProductionSinglePotConfigServiceImpl implements ProductionSinglePotConfigService {

    @Resource
    private ProductionSinglePotConfigMapper productionSinglePotConfigMapper;

    @Override
    public Integer createProductionSinglePotConfig(ProductionSinglePotConfigSaveReqVO createReqVO) {
        // 校验唯一性
        validateUnique(createReqVO.getMaterialCode());
        // 插入
        ProductionSinglePotConfigDO productionSinglePotConfig = BeanUtils.toBean(createReqVO, ProductionSinglePotConfigDO.class);
        productionSinglePotConfigMapper.insert(productionSinglePotConfig);
        // 返回
        return productionSinglePotConfig.getId();
    }

    private void validateUnique(String materialCode) {
        if (productionSinglePotConfigMapper.selectOne(ProductionSinglePotConfigDO::getMaterialCode, materialCode) != null) {
            throw exception(PRODUCTION_SINGLE_POT_CONFIG_EXISTS);
        }
    }

    @Override
    public void updateProductionSinglePotConfig(ProductionSinglePotConfigSaveReqVO updateReqVO) {
        // 校验存在
        validateProductionSinglePotConfigExists(updateReqVO.getId());
        // 更新
        LambdaUpdateWrapper<ProductionSinglePotConfigDO> updateWrapper = new LambdaUpdateWrapper<>();
        updateWrapper.set(ProductionSinglePotConfigDO::getProductionPotStandard, updateReqVO.getProductionPotStandard())
                .set(ProductionSinglePotConfigDO::getRowMaterialPotStandard, updateReqVO.getRowMaterialPotStandard())
                .set(ProductionSinglePotConfigDO::getSemiProductionPotStandard, updateReqVO.getSemiProductionPotStandard())
                .set(ProductionSinglePotConfigDO::getFinalProductionPotStandard, updateReqVO.getFinalProductionPotStandard())
                .set(ProductionSinglePotConfigDO::getReservedPot, updateReqVO.getReservedPot())
                .set(ProductionSinglePotConfigDO::getMagnificationRatio, updateReqVO.getMagnificationRatio())
                .eq(ProductionSinglePotConfigDO::getId, updateReqVO.getId());
        productionSinglePotConfigMapper.update(null, updateWrapper);
    }

    @Override
    public void deleteProductionSinglePotConfig(Integer id) {
        // 校验存在
        validateProductionSinglePotConfigExists(id);
        // 删除
        productionSinglePotConfigMapper.deleteById(id);
    }

    private void validateProductionSinglePotConfigExists(Integer id) {
        if (productionSinglePotConfigMapper.selectById(id) == null) {
            throw exception(PRODUCTION_SINGLE_POT_CONFIG_NOT_EXISTS);
        }
    }

    @Override
    public ProductionSinglePotConfigRespVO getProductionSinglePotConfig(Integer id) {
        PageResult<ProductionSinglePotConfigRespVO> result = this.getProductionSinglePotConfigPage(new ProductionSinglePotConfigPageReqVO().setId(id));
        if (CollUtil.isEmpty(result.getList())){
            return null;
        }
        return result.getList().get(0);
    }

    @Override
    public PageResult<ProductionSinglePotConfigRespVO> getProductionSinglePotConfigPage(ProductionSinglePotConfigPageReqVO pageReqVO) {
        MPJLambdaWrapperX<ProductionSinglePotConfigDO> wrapper = new MPJLambdaWrapperX<ProductionSinglePotConfigDO>()
                .leftJoin(MaterialDO.class, MaterialDO::getCode, ProductionSinglePotConfigDO::getMaterialCode)
                .selectAll(ProductionSinglePotConfigDO.class)
                .selectAs(MaterialDO::getName, ProductionSinglePotConfigRespVO::getMaterialName)
                .eqIfPresent(ProductionSinglePotConfigDO::getId, pageReqVO.getId())
                .likeIfPresent(ProductionSinglePotConfigDO::getMaterialCode, pageReqVO.getMaterialCode())
                .inIfPresent(ProductionSinglePotConfigDO::getMaterialCode, pageReqVO.getMaterialCodeList())
                .likeIfPresent(MaterialDO::getName, pageReqVO.getMaterialName());
        return productionSinglePotConfigMapper.selectJoinPage(pageReqVO, ProductionSinglePotConfigRespVO.class, wrapper);
    }

}