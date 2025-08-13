package cn.iocoder.yudao.module.pss.service.distributeafternooninventorydetails;

import cn.iocoder.yudao.module.pss.controller.admin.distributeafternooninventorydetails.vo.DistributeAfternoonInventoryDetailsReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.distributeafternooninventorydetails.vo.DistributeAfternoonInventoryDetailsRespVO;
import cn.iocoder.yudao.module.pss.controller.admin.distributeafternooninventorydetails.vo.DistributeAfternoonInventoryDetailsSaveReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.distributeafternooninventorydetails.vo.DistributeAfternoonInventoryDetailsScaleReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.productinfo.vo.ProductRespVO;

import java.util.List;

/**
 * 午配库存明细 Service 接口
 *
 * @author 超级管理员
 */
public interface DistributeAfternoonInventoryDetailsService {

    /**
     * 更新午配库存明细
     *
     * @param updateReqVO 更新信息
     */
    void updateDistributeAfternoonInventoryDetails(DistributeAfternoonInventoryDetailsSaveReqVO updateReqVO);

    /**
     * 删除午配库存明细
     *
     * @param reqVO 删除信息
     */
    void deleteDistributeAfternoonInventoryDetails(DistributeAfternoonInventoryDetailsReqVO reqVO);

    /**
     * 获得午配库存明细列表
     *
     * @param reqVO 查询
     * @return 午配库存明细列表
     */
    List<DistributeAfternoonInventoryDetailsRespVO> getDistributeAfternoonInventoryDetailsList(DistributeAfternoonInventoryDetailsReqVO reqVO);

    /**
     * 查询午配库存商品列表
     * @return 午配库存商品列表
     */
    List<ProductRespVO> getProductList();

    /**
     * 提交午配库存
     *
     * @param reqVO 提交信息
     */
    void submitAfternoonInventory(DistributeAfternoonInventoryDetailsScaleReqVO reqVO);
}