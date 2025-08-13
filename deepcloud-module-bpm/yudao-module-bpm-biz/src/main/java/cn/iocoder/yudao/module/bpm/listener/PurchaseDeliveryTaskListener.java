package cn.iocoder.yudao.module.bpm.listener;

import cn.hutool.core.date.DateUtil;
import cn.hutool.core.map.MapUtil;
import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.util.spring.SpringUtils;
import cn.iocoder.yudao.module.pss.api.PurchaseApi;
import cn.iocoder.yudao.module.pss.dto.PurchaseDeliveryUpdateDTO;
import lombok.extern.slf4j.Slf4j;
import org.flowable.engine.delegate.TaskListener;
import org.flowable.task.service.delegate.DelegateTask;
import org.flowable.variable.api.persistence.entity.VariableInstance;

import java.math.BigDecimal;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.bpm.enums.ErrorCodeConstants.*;

/**
 * 到货单的处理监听器
 * @author Administrator
 */
@Slf4j
public class PurchaseDeliveryTaskListener implements TaskListener {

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

            // 构建更新参数
            PurchaseDeliveryUpdateDTO purchaseDeliveryUpdateDTO = buildPurchaseDeliveryUpdateDTO(delegateTask, variableMap);

            // 调用业务接口
            PurchaseApi purchaseApi = SpringUtils.getBean(PurchaseApi.class);
            CommonResult<Boolean> result = purchaseApi.deal(purchaseDeliveryUpdateDTO);
            if (!result.isSuccess()) {
                log.warn("处理流程实例状态失败，processInstanceId={}, error={}", delegateTask.getProcessInstanceId(), result.getMsg());
                throw exception(PURCHASE_PROCESS_FAILED);
            }
        } catch (Exception e) {
            throw exception(PURCHASE_PROCESS_FAILED);
        }
    }

    private PurchaseDeliveryUpdateDTO buildPurchaseDeliveryUpdateDTO(
            DelegateTask delegateTask,
            Map<String, String> taskFormVariable) {
        // 解析 deliveryDate
        String deliveryDateStr = taskFormVariable.get("deliveryDate");
        Date deliveryDate = null;
        if (deliveryDateStr != null) {
            try {
                deliveryDate = DateUtil.parse(deliveryDateStr);
            } catch (Exception e) {
                log.warn("日期格式错误：deliveryDate={}, error={}", deliveryDateStr, e.getMessage());
                throw exception(DELIVERY_DATE_FORMAT_ERROR, deliveryDateStr, e.getMessage());
            }
        }
        return new PurchaseDeliveryUpdateDTO()
                .setProcessInstanceId(delegateTask.getProcessInstanceId())
                .setDeliveryDate(deliveryDate)
                .setBrand(taskFormVariable.get("brand"))
                .setModel(taskFormVariable.get("model"))
                .setSpec(taskFormVariable.get("spec"))
                .setOrigin(taskFormVariable.get("origin"))
                .setPlannedQty(parseBigDecimal(taskFormVariable.get("plannedQty")))
                .setPlannedPiecesQty(parseBigDecimal(taskFormVariable.get("plannedPiecesQty")))
                .setWarehouseNo(taskFormVariable.get("warehouseNo"))
                .setMemo(taskFormVariable.get("memo"));
    }

    private BigDecimal parseBigDecimal(Object obj) {
        if (obj == null) {
            return null;
        }
        try {
            return new BigDecimal(obj.toString());
        } catch (NumberFormatException e) {
            log.warn("数值格式错误：{}", obj, e);
            return null;
        }
    }

}