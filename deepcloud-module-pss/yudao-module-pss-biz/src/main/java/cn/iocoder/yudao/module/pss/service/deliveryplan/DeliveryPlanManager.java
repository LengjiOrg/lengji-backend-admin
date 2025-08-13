package cn.iocoder.yudao.module.pss.service.deliveryplan;

import cn.iocoder.yudao.module.pss.dal.dataobject.deliveryplan.DeliveryPlanDO;
import cn.iocoder.yudao.module.pss.dal.dataobject.deliveryplandetail.DeliveryPlanDetailDO;

import java.util.List;

public interface DeliveryPlanManager {

    /**
     * 生效配送计划
     * @param
     * @param deliveryPlanList
     */
    void updatePlanEffect(Integer id, List<DeliveryPlanDO> deliveryPlanList);

    /**
     * 配送计划和详情
     * @param id
     */
    void deleteDeliveryPlan(Integer id);

}
