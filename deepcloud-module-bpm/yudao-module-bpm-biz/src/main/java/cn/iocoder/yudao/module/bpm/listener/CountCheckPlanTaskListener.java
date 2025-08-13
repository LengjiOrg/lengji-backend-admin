package cn.iocoder.yudao.module.bpm.listener;

import cn.hutool.core.map.MapUtil;
import lombok.extern.slf4j.Slf4j;
import org.flowable.engine.delegate.TaskListener;
import org.flowable.task.service.delegate.DelegateTask;
import org.flowable.variable.api.persistence.entity.VariableInstance;

import java.util.HashMap;
import java.util.Map;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.bpm.enums.ErrorCodeConstants.DELIVERY_DATA_IS_NULL;
import static cn.iocoder.yudao.module.bpm.enums.ErrorCodeConstants.PURCHASE_PROCESS_FAILED;

/**
 * 到货单的处理监听器
 * @author Administrator
 */
@Slf4j
public class CountCheckPlanTaskListener implements TaskListener {

    @Override
    public void notify(DelegateTask delegateTask) {
        log.info("[execute][task({}) 被调用]", delegateTask.getId());
        try {
            // 获取表单变量
            Map<String, VariableInstance> variableInstances = delegateTask.getVariableInstances();
            if (MapUtil.isEmpty(variableInstances)) {
                log.warn("任务表单数据为空，processInstanceId={}", delegateTask.getProcessInstanceId());
                throw exception(DELIVERY_DATA_IS_NULL, delegateTask.getId());
            }
            Map<String, String> variableMap = new HashMap<>();
            for (Map.Entry<String, VariableInstance> entry : variableInstances.entrySet()) {
                VariableInstance variableInstance = entry.getValue();
                String name = variableInstance.getName();
                String textValue = variableInstance.getTextValue();
                variableMap.put(name, textValue);
            }

            // 调用业务接口
//            PurchaseApi purchaseApi = SpringUtils.getBean(PurchaseApi.class);
//            CommonResult<Boolean> result = purchaseApi.deal(variableMap);
//            if (!result.isSuccess()) {
//                log.warn("处理流程实例状态失败，processInstanceId={}, error={}", delegateTask.getProcessInstanceId(), result.getMsg());
//                throw exception(PURCHASE_PROCESS_FAILED);
//            }
        } catch (Exception e) {
            throw exception(PURCHASE_PROCESS_FAILED);
        }
    }

}