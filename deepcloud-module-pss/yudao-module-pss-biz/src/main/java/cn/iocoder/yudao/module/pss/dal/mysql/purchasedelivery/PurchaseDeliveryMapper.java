package cn.iocoder.yudao.module.pss.dal.mysql.purchasedelivery;

import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.pss.controller.admin.purchasedelivery.vo.PurchaseDeliveryQuery;
import cn.iocoder.yudao.module.pss.controller.admin.purchasedelivery.vo.PurchaseDeliveryScaleVO;
import cn.iocoder.yudao.module.pss.controller.admin.purchasedelivery.vo.PurchaseDeliveryVO;
import cn.iocoder.yudao.module.pss.dal.dataobject.purchasedelivery.PurchaseDeliveryDO;
import com.baomidou.mybatisplus.core.metadata.IPage;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * PurchaseDeliveryMapper
 *
 * @author Administrator
 */
@Mapper
public interface PurchaseDeliveryMapper extends BaseMapperX<PurchaseDeliveryDO> {

    IPage<PurchaseDeliveryVO> selectPage(IPage<?> page, @Param("query") PurchaseDeliveryQuery query);

    List<PurchaseDeliveryVO> selectWithoutPage(@Param("query") PurchaseDeliveryQuery query);
}
