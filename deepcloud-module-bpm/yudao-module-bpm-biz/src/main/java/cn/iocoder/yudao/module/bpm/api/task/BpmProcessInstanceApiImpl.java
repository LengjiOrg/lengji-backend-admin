package cn.iocoder.yudao.module.bpm.api.task;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.module.bpm.api.task.dto.BpmProcessInstanceCancelReqDTO;
import cn.iocoder.yudao.module.bpm.api.task.dto.BpmProcessInstanceCreateReqDTO;
import cn.iocoder.yudao.module.bpm.api.task.dto.BpmTaskApproveReqDTO;
import cn.iocoder.yudao.module.bpm.api.task.dto.BpmTaskPageReqDTO;
import cn.iocoder.yudao.module.bpm.controller.admin.definition.vo.model.BpmModelMetaInfoVO;
import cn.iocoder.yudao.module.bpm.controller.admin.task.vo.instance.BpmProcessInstanceCancelReqVO;
import cn.iocoder.yudao.module.bpm.controller.admin.task.vo.task.BpmTaskApproveReqVO;
import cn.iocoder.yudao.module.bpm.controller.admin.task.vo.task.BpmTaskPageReqVO;
import cn.iocoder.yudao.module.bpm.convert.definition.BpmModelConvert;
import cn.iocoder.yudao.module.bpm.service.definition.BpmModelService;
import cn.iocoder.yudao.module.bpm.service.task.BpmProcessInstanceService;
import cn.iocoder.yudao.module.bpm.service.task.BpmTaskService;
import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import org.flowable.engine.repository.Model;
import org.flowable.task.api.Task;
import org.flowable.task.api.TaskInfo;
import org.flowable.task.api.history.HistoricTaskInstance;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;
import static cn.iocoder.yudao.framework.common.util.collection.CollectionUtils.convertSetByFlatMap;
import static cn.iocoder.yudao.framework.security.core.util.SecurityFrameworkUtils.getLoginUserId;

/**
 * Flowable 流程实例 Api 实现类
 *
 * @author 芋道源码
 * @author jason
 */
@RestController
@Validated
public class BpmProcessInstanceApiImpl implements BpmProcessInstanceApi {

    @Resource
    private BpmProcessInstanceService processInstanceService;

    @Resource
    private BpmTaskService bpmTaskService;

    @Resource
    private BpmModelService bpmModelService;

    @Override
    public CommonResult<String> createProcessInstance(Long userId, @Valid BpmProcessInstanceCreateReqDTO reqDTO) {
        return success(processInstanceService.createProcessInstance(userId, reqDTO));
    }

    @Override
    public CommonResult<List<String>> getTaskTodoPage(Long userId, @Valid BpmTaskPageReqDTO pageReqDTO) {
        pageReqDTO.setPageSize(PageParam.PAGE_SIZE_NONE);
        PageResult<Task> taskTodoPage = bpmTaskService.getTaskTodoPage(getLoginUserId(), BeanUtils.toBean(pageReqDTO, BpmTaskPageReqVO.class));
        List<String> processInstanceIdList = taskTodoPage.getList().stream().map(Task::getProcessInstanceId).distinct().collect(Collectors.toList());
        return success(processInstanceIdList);
    }

    @Override
    public CommonResult<List<Long>> getModelList(String name) {
        List<Model> modelList = bpmModelService.getModelList(name);
        if (modelList.isEmpty()) {
            return success(Collections.emptyList());
        }
        // 获得 User Map
        Set<Long> userIds = convertSetByFlatMap(modelList, model -> {
            BpmModelMetaInfoVO metaInfo = BpmModelConvert.INSTANCE.parseMetaInfo(model);
            return metaInfo != null ? metaInfo.getStartUserIds().stream() : Stream.empty();
        });
        return success(new ArrayList<>(userIds));
    }

    @Override
    public CommonResult<Boolean> approveTask(Long userId, BpmTaskApproveReqDTO reqDTO) {
        List<HistoricTaskInstance> list = bpmTaskService.getTaskListByProcessInstanceId(reqDTO.getId(), true);
        List<String> taskIdList = list.stream().filter(task ->
                task.getName().equals(reqDTO.getName())
                && "created".equals(task.getState())
                && userId.toString().equals(task.getAssignee()))
                .map(TaskInfo::getId).toList();
        BpmTaskApproveReqVO reqVO = new BpmTaskApproveReqVO().setId(taskIdList.get(0));
        bpmTaskService.approveTask(getLoginUserId(), reqVO);
        return success(true);
    }

    @Override
    public CommonResult<Boolean> cancelProcessInstanceByStartUser(Long userId, BpmProcessInstanceCancelReqDTO cancelReqDTO) {
        processInstanceService.cancelProcessInstanceByStartUser(userId, BeanUtils.toBean(cancelReqDTO, BpmProcessInstanceCancelReqVO.class));
        return success(true);
    }

    @Override
    public CommonResult<List<Long>> getTaskAssingneeList(String processInstanceId, String name) {
        List<HistoricTaskInstance> list = bpmTaskService.getTaskListByProcessInstanceId(processInstanceId, true);
        List<Long> userIdList = list.stream().filter(h -> h.getName().equals(name) && "created".equals(h.getState()))
                .map(h -> Long.valueOf(h.getAssignee())).toList();
        return success(userIdList);
    }

}
