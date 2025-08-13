package cn.iocoder.yudao.module.pss.service.productionpotdetails;

import cn.iocoder.yudao.module.pss.controller.admin.productionpotdetails.vo.ProductionPotDetailsRefreshVO;
import cn.iocoder.yudao.module.pss.controller.admin.productionpotdetails.vo.ProductionPotDetailsReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.productionpotdetails.vo.ProductionPotDetailsRespVO;
import cn.iocoder.yudao.module.pss.controller.admin.productionpotdetails.vo.ProductionPotDetailsSaveReqVO;
import jakarta.validation.Valid;

import java.util.List;

/**
 * 生产计划凑锅详情 Service 接口
 *
 * @author 超级管理员
 */
public interface ProductionPotDetailsService {

    /**
     * 创建生产计划凑锅详情
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Integer createProductionPotDetails(@Valid ProductionPotDetailsSaveReqVO createReqVO);

    /**
     * 更新生产计划凑锅详情
     *
     * @param updateReqVO 更新信息
     */
    void updateProductionPotDetails(@Valid ProductionPotDetailsSaveReqVO updateReqVO);

    /**
     * 删除生产计划凑锅详情
     *
     * @param id 编号
     */
    void deleteProductionPotDetails(Integer id);

    /**
     * 获得生产计划凑锅详情
     *
     * @param id 编号
     * @return 生产计划凑锅详情
     */
    ProductionPotDetailsRespVO getProductionPotDetails(Integer id);

    /**
     * 获得生产计划凑锅详情列表
     *
     * @param reqVO 查询
     * @return 生产计划凑锅详情列表
     */
    List<ProductionPotDetailsRespVO> getProductionPotDetailsList(ProductionPotDetailsReqVO reqVO);

    /**
     * 刷新参数
     * @param reqVO 刷新参数入参
     * @return 刷新参数
     */
    List<ProductionPotDetailsRefreshVO> refreshConfig(ProductionPotDetailsRefreshVO reqVO);
}