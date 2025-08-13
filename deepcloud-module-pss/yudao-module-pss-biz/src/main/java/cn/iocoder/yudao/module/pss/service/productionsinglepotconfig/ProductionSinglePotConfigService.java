package cn.iocoder.yudao.module.pss.service.productionsinglepotconfig;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.pss.controller.admin.productionsinglepotconfig.vo.ProductionSinglePotConfigPageReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.productionsinglepotconfig.vo.ProductionSinglePotConfigRespVO;
import cn.iocoder.yudao.module.pss.controller.admin.productionsinglepotconfig.vo.ProductionSinglePotConfigSaveReqVO;
import jakarta.validation.Valid;

/**
 * 生产计划单锅参数 Service 接口
 *
 * @author 超级管理员
 */
public interface ProductionSinglePotConfigService {

    /**
     * 创建生产计划单锅参数
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Integer createProductionSinglePotConfig(@Valid ProductionSinglePotConfigSaveReqVO createReqVO);

    /**
     * 更新生产计划单锅参数
     *
     * @param updateReqVO 更新信息
     */
    void updateProductionSinglePotConfig(@Valid ProductionSinglePotConfigSaveReqVO updateReqVO);

    /**
     * 删除生产计划单锅参数
     *
     * @param id 编号
     */
    void deleteProductionSinglePotConfig(Integer id);

    /**
     * 获得生产计划单锅参数
     *
     * @param id 编号
     * @return 生产计划单锅参数
     */
    ProductionSinglePotConfigRespVO getProductionSinglePotConfig(Integer id);

    /**
     * 获得生产计划单锅参数分页
     *
     * @param pageReqVO 分页查询
     * @return 生产计划单锅参数分页
     */
    PageResult<ProductionSinglePotConfigRespVO> getProductionSinglePotConfigPage(ProductionSinglePotConfigPageReqVO pageReqVO);

}