package cn.iocoder.yudao.module.pss.service.purchasedelivery;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.pss.controller.admin.purchasedelivery.vo.*;
import cn.iocoder.yudao.module.pss.dto.PurchaseDeliveryUpdateDTO;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

/**
 * @author Administrator
 */
@Service
public interface PurchaseDeliveryService {

    void deal(PurchaseDeliveryUpdateDTO purchaseDeliveryUpdateDTO);

    void delete(Long id);

    PurchaseDeliveryVO getDeliveryDetails(Long id);

    PageResult<PurchaseDeliveryVO> selectPage(PurchaseDeliveryQuery purchaseDeliveryQuery);

    List<PurchaseDeliveryVO> selectWithoutPage(PurchaseDeliveryQuery purchaseDeliveryQuery);

    /**
     * 根据仓库查询采购到货单列表
     *
     * @param warehouseNo 仓库编号
     * @return 采购到货单列表
     */
    List<PurchaseDeliveryScaleVO> queryByWarehouse(String warehouseNo);

    /**
     * 提交采购入库称重数据
     *
     * @param data 称重数据
     */
    void commitDeliveryWeight(DeliveryScaleBO data);

    Map<String, Long> getStoreStatusStatistics();
}
