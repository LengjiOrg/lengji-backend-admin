package cn.iocoder.yudao.module.pss.dal.mysql.purchaseorderdetails;

import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.pss.dal.dataobject.purchaseorderdetails.PurchaseOrderDetailsDO;
import cn.iocoder.yudao.module.pss.controller.admin.purchaseorder.vo.PurchaseOrderQuery;
import cn.iocoder.yudao.module.pss.controller.admin.purchaseorder.vo.PurchaseOrderDetailsVO;
import com.baomidou.mybatisplus.core.metadata.IPage;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * PurchaseDetailsMapper
 *
 * @author Administrator
 * @date 2025-05-19 11:44:56
 */
@Mapper
public interface PurchaseOrderDetailsMapper extends BaseMapperX<PurchaseOrderDetailsDO> {

    /**
     * 分页查询采购订单明细（返回 VO）
     */
    IPage<PurchaseOrderDetailsVO> selectPage(IPage<?> page, @Param("query") PurchaseOrderQuery query);

    List<PurchaseOrderDetailsVO> selectWithoutPage(@Param("query") PurchaseOrderQuery query);

}
