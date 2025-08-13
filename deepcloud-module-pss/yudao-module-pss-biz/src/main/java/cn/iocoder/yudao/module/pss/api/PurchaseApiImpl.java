package cn.iocoder.yudao.module.pss.api;

import cn.iocoder.yudao.framework.common.exception.ErrorCode;
import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.module.pss.constants.MessageTemplateConstants;
import cn.iocoder.yudao.module.pss.controller.admin.purchasedelivery.vo.PurchaseDeliveryQuery;
import cn.iocoder.yudao.module.pss.controller.admin.purchasedelivery.vo.PurchaseDeliveryVO;
import cn.iocoder.yudao.module.pss.dal.dataobject.purchasedelivery.PurchaseDeliveryDO;
import cn.iocoder.yudao.module.pss.dal.mysql.purchasedelivery.PurchaseDeliveryMapper;
import cn.iocoder.yudao.module.pss.dto.PurchaseDeliveryUpdateDTO;
import cn.iocoder.yudao.module.pss.enums.PssStateEnum;
import cn.iocoder.yudao.module.pss.service.countplan.CountPlanService;
import cn.iocoder.yudao.module.pss.service.deliveryproofdocument.DeliveryProofDocumentService;
import cn.iocoder.yudao.module.pss.service.purchasedelivery.PurchaseDeliveryService;
import cn.iocoder.yudao.module.pss.service.purchaseorder.PurchaseOrderService;
import cn.iocoder.yudao.module.system.api.notify.NotifyMessageSendApi;
import cn.iocoder.yudao.module.system.api.notify.dto.NotifySendSingleToUserReqDTO;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static cn.iocoder.yudao.framework.common.pojo.CommonResult.error;
import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

/**
 * @author Administrator
 */
@RestController // 提供 RESTful API 接口，给 Feign 调用
@Validated
public class PurchaseApiImpl implements PurchaseApi {

    @Resource
    private PurchaseOrderService purchaseOrderService;

    @Resource
    private PurchaseDeliveryService purchaseDeliveryService;

    @Resource
    private DeliveryProofDocumentService deliveryProofDocumentService;

    @Resource
    private PurchaseDeliveryMapper purchaseDeliveryMapper;

    @Resource
    private NotifyMessageSendApi notifyMessageSendApi;

    @Resource
    private CountPlanService countPlanService;

    @Override
    public CommonResult<Boolean> updateOrderStatus(@RequestParam("id") Long id, @RequestParam("status") Integer status) {
        try {
            purchaseOrderService.updateOrderStatus(id, status);
            return success(true);
        }catch (Exception e){
            return error(new ErrorCode(500, e.getMessage()));
        }


    }

    @Override
    public CommonResult<Boolean> deal(@RequestBody PurchaseDeliveryUpdateDTO purchaseDeliveryUpdateDTO) {
        try {
            purchaseDeliveryService.deal(purchaseDeliveryUpdateDTO);
            return success(true);
        } catch (Exception e) {
            return error(new ErrorCode(500, e.getMessage()));
        }

    }

    @Override
    public CommonResult<Boolean> updateProofDocumentStatus(@RequestParam("id") Integer id, @RequestParam("status") Integer status) {
        try {
            deliveryProofDocumentService.updateProofDocumentStatus(id, status);
            return success(true);
        } catch (Exception e) {
            return error(new ErrorCode(500, e.getMessage()));
        }
    }

    @Override
    public CommonResult<Boolean> updateDeliveryStatusAndSend(String processInstanceId, List<String> userIdList) {
        try{
            // 更新到货单状态
            LambdaUpdateWrapper<PurchaseDeliveryDO> updateWrapper = new LambdaUpdateWrapper<>();
            updateWrapper.set(PurchaseDeliveryDO::getState, PssStateEnum.CONFIRM.getState())
                    .eq(PurchaseDeliveryDO::getProcessInstanceId, processInstanceId);
            purchaseDeliveryMapper.update(updateWrapper);
            // 发送撤销通知
            sendMessage(processInstanceId, userIdList);
            return success(true);
        } catch (Exception e){
            return error(new ErrorCode(500, e.getMessage()));
        }
    }

    @Override
    public CommonResult<Boolean> updateCountPlanStatus(@RequestParam("id") Long id, @RequestParam("status") Integer status) {
        try {
            countPlanService.updateCountPlanStatus(id, status);
            return success(true);
        } catch (Exception e) {
            return error(new ErrorCode(500, e.getMessage()));
        }
    }

    private void sendMessage(String processInstanceId, List<String> userIdList) {
        // 查询到货单信息
        List<PurchaseDeliveryVO> list = purchaseDeliveryService.selectWithoutPage(new PurchaseDeliveryQuery().setProcessInstanceId(processInstanceId));
        String deliveryNo = list.get(0).getDeliveryNo();
        String materialName = list.get(0).getMaterialName();

        // 构造消息
        Map<String, Object> msgMap = new HashMap<>(2);
        msgMap.put("deliveryNo", deliveryNo);
        msgMap.put("materialName", materialName);
        // 发送站内信
        for (String userId : userIdList) {
            notifyMessageSendApi.sendSingleMessageToAdmin(
                    new NotifySendSingleToUserReqDTO()
                            .setUserId(Long.valueOf(userId))
                            .setTemplateCode(MessageTemplateConstants.SMS_PURCHASE_DELIVERY_RECALL)
                            .setTemplateParams(msgMap)).checkError();
        }
    }

}
