package cn.iocoder.yudao.module.pss.service.purchasereturn;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.pss.controller.admin.purchasereturn.vo.*;

import java.util.List;

/**
 * 采购退货单 Service 接口
 *
 * @author 芋道源码
 */
public interface PurchaseReturnService {

    /**
     * 创建采购退货单
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Integer createPurchaseReturn(PurchaseReturnSaveReqVO createReqVO);

    /**
     * 更新采购退货单
     *
     * @param updateReqVO 更新信息
     */
    void updatePurchaseReturn(PurchaseReturnSaveReqVO updateReqVO);

    /**
     * 删除采购退货单
     *
     * @param id 编号
     */
    void deletePurchaseReturn(Integer id);

    /**
     * 获得采购退货单分页
     *
     * @param pageReqVO 分页查询
     * @return 采购退货单分页
     */
    PageResult<PurchaseReturnRespVO> getPurchaseReturnPage(PurchaseReturnPageReqVO pageReqVO);

    List<PurchaseReturnRespVO> getPurchaseReturnWithoutPage(PurchaseReturnPageReqVO pageReqVO);

    /**
     * 根据仓库查询采购到货单列表
     *
     * @param warehouseNo 仓库编号
     * @return 采购到货单列表
     */
    List<PurchaseReturnScaleVO> queryByWarehouse(String warehouseNo);

    /**
     * 提交采购入库称重数据
     *
     * @param data 称重数据
     */
    void commitReturnWeight(ReturnScaleBO data);

    List<PurchaseReturnBatchInfoVO> getReturnBatchInfo(Long id);

    void returnGoods(PurchaseReturnSaveReqVO reqVO);

    PurchaseReturnRespVO getReturnDetails(Long id);
}