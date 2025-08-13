package cn.iocoder.yudao.module.pss.service.purchaseorder;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.pss.controller.admin.purchaseorder.vo.*;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

/**
 * @author Administrator
 * @date 2025/5/19 11:12
 */
@Service
public interface PurchaseOrderService {

    /**
     * 创建订单
     * @param purchaseOrderAddBO
     * @return
     */
    Long createOrder(PurchaseOrderAddBO purchaseOrderAddBO);

    /**
     * 更新订单的状态
     *
     * @param id 编号
     * @param status 结果
     */
    void updateOrderStatus(Long id, Integer status);

    /**
     * 完结订单
     * @param idList 编号列表
     */
    void endOrder(List<Long> idList);

    /**
     * 订单分页
     *
     * @param purchaseOrderQuery 分页查询
     * @return 订单分页
     */
    PageResult<PurchaseOrderDetailsVO> getPurchaseOrderVOPage(PurchaseOrderQuery purchaseOrderQuery);

    /**
     * 订单列表
     *
     * @param purchaseOrderQuery 列表查询
     * @return 订单列表
     */
    List<PurchaseOrderDetailsVO> getPurchaseOrderVOList(PurchaseOrderQuery purchaseOrderQuery);

    /**
     * 删除订单
     *
     * @param id 编号
     */
    void delete(Long id);

    /**
     * 获取订单详情
     *
     * @param id 编号
     * @return 订单
     */
    PurchaseOrderVO getOrderDetails(Long id);

    /**
     * 修改订单
     *
     * @param purchaseOrderUpdateBO 订单信息
     */
    void updateOrder(PurchaseOrderUpdateBO purchaseOrderUpdateBO);

    /**
     * 订单到货
     *
     * @param id          订单编号
     * @param warehouseNo 仓库编号
     */
    void arrived(Long id, String warehouseNo);

    /**
     * 提交订单
     *
     * @param id 订单编号
     */
    void submit(Long id);

    /**
     * 获取订单的统计数据
     *
     * @return 订单的统计数据
     */
    Map<String, Long> getApproveStatistics();

    /**
     * 获取采购计划列表
     *
     * @param reqVO 采购计划请求参数
     * @return 采购计划列表
     */
    List<PurchasePlanRespVO> getPurchasePlanList(PurchasePlanReqVO reqVO);
}
