package cn.iocoder.yudao.module.bpm.listener;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.module.bpm.event.BpmProcessInstanceStatusEvent;
import cn.iocoder.yudao.module.bpm.event.BpmProcessInstanceStatusEventListener;
import cn.iocoder.yudao.module.pss.api.PurchaseApi;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.bpm.enums.ErrorCodeConstants.PURCHASE_PROCESS_FAILED;

/**
 * 盘点管理审核的结果的监听器实现类
 *
 * @author Administrator
 */
@Component
@Slf4j
public class CountPlanCheckListener extends BpmProcessInstanceStatusEventListener {

    @Autowired
    private PurchaseApi purchaseApi;

    @Override
    protected String getProcessDefinitionKey() {
        return "count_plan_check";
    }

    @Override
    protected void onEvent(BpmProcessInstanceStatusEvent event) {
        log.info("[onEvent][event({})]", event);
        try  {
            CommonResult<Boolean> result = purchaseApi.updateCountPlanStatus(Long.parseLong(event.getBusinessKey()), event.getStatus());
            if (!result.isSuccess()){
                log.error("处理流程实例状态事件失败，delegateTask={}, error={}", event, result.getMsg());
                throw exception(PURCHASE_PROCESS_FAILED);
            }
        } catch (Exception e) {
            throw exception(PURCHASE_PROCESS_FAILED);
        }
    }

}
