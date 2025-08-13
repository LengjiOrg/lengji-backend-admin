package cn.iocoder.yudao.module.pss.controller.admin.dayendmaterialgroup;

import cn.iocoder.yudao.framework.apilog.core.annotation.ApiAccessLog;
import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.excel.core.util.ExcelUtils;
import cn.iocoder.yudao.module.pss.controller.admin.dayendmaterialgroup.vo.DayEndMaterialGroupPageReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.dayendmaterialgroup.vo.DayEndMaterialGroupRespVO;
import cn.iocoder.yudao.module.pss.controller.admin.dayendmaterialgroup.vo.DayEndMaterialGroupSaveReqVO;
import cn.iocoder.yudao.module.pss.service.dayendmaterialgroup.DayEndMaterialGroupService;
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
@Tag(name = "管理后台 - 日盘点物料分组")
@RestController
@RequestMapping("/pss/day-end-material-group")
@Validated
public class DayEndMaterialGroupController {

    @Resource
    private DayEndMaterialGroupService dayEndMaterialGroupService;

    @PostMapping("/create")
    @Operation(summary = "创建日盘点物料分组")
    @PreAuthorize("@ss.hasPermission('pss:day-end-material-group:create')")
    public CommonResult<Boolean> createDayEndMaterialGroup(@RequestBody DayEndMaterialGroupSaveReqVO createReqVO) {
        dayEndMaterialGroupService.createDayEndMaterialGroup(createReqVO);
        return success(true);
    }

    @PostMapping("/update")
    @Operation(summary = "更新日盘点物料分组")
    @PreAuthorize("@ss.hasPermission('pss:day-end-material-group:update')")
    public CommonResult<Boolean> updateDayEndMaterialGroup(@RequestBody DayEndMaterialGroupSaveReqVO updateReqVO) {
        dayEndMaterialGroupService.updateDayEndMaterialGroup(updateReqVO);
        return success(true);
    }

    @GetMapping("/delete")
    @Operation(summary = "删除日盘点物料分组")
    @PreAuthorize("@ss.hasPermission('pss:day-end-material-group:delete')")
    public CommonResult<Boolean> deleteDayEndMaterialGroup(@RequestParam("id") Integer id) {
        dayEndMaterialGroupService.deleteDayEndMaterialGroup(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得日盘点物料分组")
    @PreAuthorize("@ss.hasPermission('pss:day-end-material-group:query')")
    public CommonResult<DayEndMaterialGroupRespVO> getDayEndMaterialGroup(@RequestParam("id") Integer id) {
        DayEndMaterialGroupRespVO dayEndMaterialGroup = dayEndMaterialGroupService.getDayEndMaterialGroup(id);
        return success(dayEndMaterialGroup);
    }

    @GetMapping("/page")
    @Operation(summary = "获得日盘点物料分组分页")
    @PreAuthorize("@ss.hasPermission('pss:day-end-material-group:query')")
    public CommonResult<PageResult<DayEndMaterialGroupRespVO>> getDayEndMaterialGroupPage(@Valid DayEndMaterialGroupPageReqVO pageReqVO) {
        PageResult<DayEndMaterialGroupRespVO> pageResult = dayEndMaterialGroupService.getDayEndMaterialGroupPage(pageReqVO);
        return success(pageResult);
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出日盘点物料分组 Excel")
    @PreAuthorize("@ss.hasPermission('pss:day-end-material-group:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportDayEndMaterialGroupExcel(@Valid DayEndMaterialGroupPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<DayEndMaterialGroupRespVO> list = dayEndMaterialGroupService.getDayEndMaterialGroupPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "日盘点物料分组.xls", "数据", DayEndMaterialGroupRespVO.class, list);
    }

}