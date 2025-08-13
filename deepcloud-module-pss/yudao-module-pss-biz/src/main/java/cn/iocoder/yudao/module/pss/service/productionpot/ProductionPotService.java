package cn.iocoder.yudao.module.pss.service.productionpot;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.pss.controller.admin.productionpot.vo.ProductionPotPageReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.productionpot.vo.ProductionPotRespVO;
import cn.iocoder.yudao.module.pss.controller.admin.productionpot.vo.ProductionPotSaveReqVO;
import jakarta.validation.Valid;

/**
 * 生产计划凑锅 Service 接口
 *
 * @author 超级管理员
 */
public interface ProductionPotService {

    /**
     * 创建生产计划凑锅
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Integer createProductionPot(@Valid ProductionPotSaveReqVO createReqVO);

    /**
     * 更新生产计划凑锅
     *
     * @param updateReqVO 更新信息
     */
    void updateProductionPot(@Valid ProductionPotSaveReqVO updateReqVO);

    /**
     * 删除生产计划凑锅
     *
     * @param id 编号
     */
    void deleteProductionPot(Integer id);

    /**
     * 获得生产计划凑锅
     *
     * @param id 编号
     * @return 生产计划凑锅
     */
    ProductionPotRespVO getProductionPot(Integer id);

    /**
     * 获得生产计划凑锅分页
     *
     * @param pageReqVO 分页查询
     * @return 生产计划凑锅分页
     */
    PageResult<ProductionPotRespVO> getProductionPotPage(ProductionPotPageReqVO pageReqVO);

    /**
     * 提交生产计划凑锅
     * @param id
     */
    void submitProductionPot(Integer id);

    /**
     * 撤销生产计划凑锅
     * @param id
     */
    void recallProductionPot(Integer id);
}