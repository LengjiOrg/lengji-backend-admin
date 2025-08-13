package cn.iocoder.yudao.module.pss.service.deliveryplatform;

import java.util.*;

import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.*;
import cn.iocoder.yudao.module.pss.controller.admin.deliveryplatform.vo.*;
import cn.iocoder.yudao.module.pss.dal.dataobject.deliveryplatform.DeliveryPlatformDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;

/**
 * 物流车月台时间 Service 接口
 *
 * @author 超级管理员
 */
public interface DeliveryPlatformService {

    /**
     * 创建物流车月台时间
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Integer createDeliveryPlatform(@Valid DeliveryPlatformSaveReqVO createReqVO);

    /**
     * 更新物流车月台时间
     *
     * @param updateReqVO 更新信息
     */
    void updateDeliveryPlatform(@Valid DeliveryPlatformSaveReqVO updateReqVO);

    /**
     * 删除物流车月台时间
     *
     * @param id 编号
     */
    void deleteDeliveryPlatform(Integer id);

    /**
     * 获得物流车月台时间
     *
     * @return 物流车月台时间
     */
    DeliveryPlatformListRespVO getDeliveryPlatform();

    /**
     *  导出excel
     * @param vo
     * @param response
     */
    void exprotDeliveryPlatForm(DeliveryPlatformListRespVO vo, HttpServletResponse response);


}