package cn.iocoder.yudao.module.pss.dal.mysql.purchaseorder;

import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.pss.dal.dataobject.purchaseorder.PurchaseOrderDO;
import org.apache.ibatis.annotations.Mapper;

/**
 * PurchaseOrderMapper
 *
 * @author Administrator
 * @date 2025-05-19 11:44:56
 */
@Mapper
public interface PurchaseOrderMapper extends BaseMapperX<PurchaseOrderDO> {

    default PurchaseOrderDO selectByOrderNo(String orderNo) {
        return selectOne(PurchaseOrderDO::getOrderNo, orderNo);
    }
}
