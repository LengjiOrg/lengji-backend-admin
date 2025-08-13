package cn.iocoder.yudao.module.bpm.listener;

import cn.iocoder.yudao.module.bpm.event.BpmProcessInstanceStatusEvent;
import cn.iocoder.yudao.module.bpm.event.BpmProcessInstanceStatusEventListener;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

/**
 * 新增到货单的结果的监听器实现类
 *
 * @author Administrator
 */
@Component
@Slf4j
public class PurchaseDeliveryAddListener extends BpmProcessInstanceStatusEventListener {

    @Override
    protected String getProcessDefinitionKey() {
        return "delivery_add";
    }

    @Override
    protected void onEvent(BpmProcessInstanceStatusEvent event) {
        log.info("[onEvent][event({})]", event);
    }

}
