package cn.iocoder.yudao.module.pss.service.deliveryplan;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.pss.controller.admin.deliveryplan.vo.DeliveryPlanPageReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.deliveryplan.vo.DeliveryPlanRespVO;

/**
 * 配送方案 Service 接口
 *
 * @author 超级管理员
 */
public interface DeliveryPlanService {

    /**
     * 删除配送方案
     *
     * @param id 编号
     */
    void deleteDeliveryPlan(Integer id);


    /**
     * 获得配送方案分页
     *
     * @param pageReqVO 分页查询
     * @return 配送方案分页
     */
    PageResult<DeliveryPlanRespVO> getDeliveryPlanPage(DeliveryPlanPageReqVO pageReqVO);

    /**
     * 生效方案
     *
     * @param
     * @return
     */
    boolean effectPlan(Integer id);

}