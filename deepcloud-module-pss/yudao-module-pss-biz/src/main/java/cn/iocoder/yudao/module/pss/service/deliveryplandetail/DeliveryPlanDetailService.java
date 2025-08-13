package cn.iocoder.yudao.module.pss.service.deliveryplandetail;

import cn.iocoder.yudao.module.pss.controller.admin.deliveryplandetail.vo.req.DelieryPlanDetailSaveListReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.deliveryplandetail.vo.req.DeliveryPlanDetailPageReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.deliveryplandetail.vo.resp.DeliveryPlanDetailInfoRespVO;
import cn.iocoder.yudao.module.pss.controller.admin.deliveryplandetail.vo.resp.DeliveryPlanDetailRespVO;
import jakarta.validation.Valid;
import org.springframework.web.multipart.MultipartFile;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * 配送方案详情 Service 接口
 *
 * @author 超级管理员
 */
public interface DeliveryPlanDetailService {

    /**
     * 创建配送方案详情
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Integer createDeliveryPlanDetail(@Valid DelieryPlanDetailSaveListReqVO createReqVO);


    /**
     * 获得配送方案详情分页
     *
     * @param pageReqVO 分页查询
     * @return 配送方案详情分页
     */
    DeliveryPlanDetailRespVO getDeliveryPlanDetailPage(DeliveryPlanDetailPageReqVO pageReqVO);

    /**
     * 导入配送方案
     * @param
     * @return
     */
    DeliveryPlanDetailRespVO importDeliveryPlanDetailExcel(MultipartFile file);

    /**
     * 转化为key value形式 配送方案
     * @param respVO
     * @return
     */
    LinkedHashMap<String, List<DeliveryPlanDetailInfoRespVO>> transDeliveryListToMap(DeliveryPlanDetailRespVO respVO);

}