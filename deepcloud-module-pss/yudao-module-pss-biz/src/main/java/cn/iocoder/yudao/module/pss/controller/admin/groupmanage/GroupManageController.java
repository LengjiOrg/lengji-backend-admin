package cn.iocoder.yudao.module.pss.controller.admin.groupmanage;

import cn.iocoder.yudao.framework.apilog.core.annotation.ApiAccessLog;
import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.excel.core.util.ExcelUtils;
import cn.iocoder.yudao.module.pss.controller.admin.groupmanage.vo.GroupManageReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.groupmanage.vo.GroupManageRespVO;
import cn.iocoder.yudao.module.pss.controller.admin.groupmanage.vo.GroupManageSaveReqVO;
import cn.iocoder.yudao.module.pss.dal.dataobject.groupmanage.GroupManageDO;
import cn.iocoder.yudao.module.pss.service.groupmanage.GroupManageService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.util.List;

import static cn.iocoder.yudao.framework.apilog.core.enums.OperateTypeEnum.EXPORT;
import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

/**
 * @author Administrator
 */
@Tag(name = "管理后台 - 分组管理")
@RestController
@RequestMapping("/pss/group-manage")
@Validated
public class GroupManageController {

    @Resource
    private GroupManageService groupManageService;

    @PostMapping("/create")
    @Operation(summary = "创建分组管理")
    @PreAuthorize("@ss.hasPermission('pss:group-manage:create')")
    public CommonResult<Integer> createGroupManage(@Valid @RequestBody GroupManageSaveReqVO createReqVO) {
        return success(groupManageService.createGroupManage(createReqVO));
    }

    @PostMapping("/update")
    @Operation(summary = "更新分组管理")
    @PreAuthorize("@ss.hasPermission('pss:group-manage:update')")
    public CommonResult<Boolean> updateGroupManage(@Valid @RequestBody GroupManageSaveReqVO updateReqVO) {
        groupManageService.updateGroupManage(updateReqVO);
        return success(true);
    }

    @GetMapping("/delete")
    @Operation(summary = "删除分组管理")
    @PreAuthorize("@ss.hasPermission('pss:group-manage:delete')")
    public CommonResult<Boolean> deleteGroupManage(@RequestParam("id") Integer id) {
        groupManageService.deleteGroupManage(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得分组管理")
    @PreAuthorize("@ss.hasPermission('pss:group-manage:query')")
    public CommonResult<GroupManageRespVO> getGroupManage(@RequestParam("id") Integer id) {
        GroupManageDO groupManage = groupManageService.getGroupManage(id);
        return success(BeanUtils.toBean(groupManage, GroupManageRespVO.class));
    }

    @GetMapping("/list")
    @Operation(summary = "获得分组管理列表")
    @PreAuthorize("@ss.hasPermission('pss:group-manage:query')")
    public CommonResult<List<GroupManageRespVO>> getGroupManageList(GroupManageReqVO reqVO) {
        List<GroupManageDO> result = groupManageService.getGroupManageList(reqVO);
        return success(BeanUtils.toBean(result, GroupManageRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出分组管理 Excel")
    @PreAuthorize("@ss.hasPermission('pss:group-manage:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportGroupManageExcel(@Valid GroupManageReqVO reqVO, HttpServletResponse response) throws IOException {
        List<GroupManageDO> list = groupManageService.getGroupManageList(reqVO);
        // 导出 Excel
        ExcelUtils.write(response, "分组管理.xls", "数据", GroupManageRespVO.class,
                        BeanUtils.toBean(list, GroupManageRespVO.class));
    }

}