package cn.iocoder.yudao.module.bpm.api.task;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.module.bpm.api.task.dto.BpmProcessInstanceCancelReqDTO;
import cn.iocoder.yudao.module.bpm.api.task.dto.BpmProcessInstanceCreateReqDTO;
import cn.iocoder.yudao.module.bpm.api.task.dto.BpmTaskApproveReqDTO;
import cn.iocoder.yudao.module.bpm.api.task.dto.BpmTaskPageReqDTO;
import cn.iocoder.yudao.module.bpm.enums.ApiConstants;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@FeignClient(name = ApiConstants.NAME) // TODO 芋艿：fallbackFactory =
@Tag(name = "RPC 服务 - 流程实例")
public interface BpmProcessInstanceApi {

    String PREFIX = ApiConstants.PREFIX + "/process-instance";

    @PostMapping(PREFIX + "/create")
    @Operation(summary = "创建流程实例（提供给内部），返回实例编号")
    @Parameter(name = "userId", description = "用户编号", required = true, example = "1")
    CommonResult<String> createProcessInstance(@RequestParam("userId") Long userId,
                                               @Valid @RequestBody BpmProcessInstanceCreateReqDTO reqDTO);

    @PostMapping(PREFIX + "/getTaskTodoPage")
    @Operation(summary = "获取 Todo 待办任务分页")
    @Parameter(name = "userId", description = "用户编号", required = true, example = "1")
    CommonResult<List<String>> getTaskTodoPage(@RequestParam("userId") Long userId, @Valid @RequestBody BpmTaskPageReqDTO pageReqDTO);

    @GetMapping("/list")
    @Operation(summary = "获得模型分页")
    @Parameter(name = "name", description = "模型名称", example = "芋艿")
    CommonResult<List<Long>> getModelList(@RequestParam(value = "name", required = false) String name);

    @PostMapping(PREFIX + "/approve")
    @Operation(summary = "通过任务")
    @Parameter(name = "userId", description = "用户编号", required = true, example = "1")
    CommonResult<Boolean> approveTask(@RequestParam("userId") Long userId, @Valid @RequestBody BpmTaskApproveReqDTO reqDTO);

    @PostMapping(PREFIX + "/cancel-by-start-user")
    @Operation(summary = "用户取消流程实例", description = "取消发起的流程")
    @Parameter(name = "userId", description = "用户编号", required = true, example = "1")
    CommonResult<Boolean> cancelProcessInstanceByStartUser(@RequestParam("userId") Long userId, @Valid @RequestBody BpmProcessInstanceCancelReqDTO cancelReqDTO);

    @GetMapping(PREFIX + "/getTaskAssingneeList")
    @Operation(summary = "获取任务审批人员列表")
    CommonResult<List<Long>> getTaskAssingneeList(@RequestParam("processInstanceId") String processInstanceId, @RequestParam("name") String name);

}
