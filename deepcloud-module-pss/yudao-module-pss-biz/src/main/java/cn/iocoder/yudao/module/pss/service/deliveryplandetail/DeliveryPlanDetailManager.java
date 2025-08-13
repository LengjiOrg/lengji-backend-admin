package cn.iocoder.yudao.module.pss.service.deliveryplandetail;

import cn.iocoder.yudao.module.pss.controller.admin.deliveryplandetail.vo.req.DelieryPlanDetailSaveListReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.deliveryplandetail.vo.req.DeliveryPlanDetailSaveReqVO;

import java.util.Collection;

/**
 * @author Administrator
 */
public interface DeliveryPlanDetailManager {

    Integer insertOrUpdateInfo(DelieryPlanDetailSaveListReqVO createReqVO, Collection<DeliveryPlanDetailSaveReqVO> lists);

}
