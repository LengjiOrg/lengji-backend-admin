package cn.iocoder.yudao.module.pss.controller.admin.packageplaninfo;

import cn.iocoder.yudao.framework.apilog.core.annotation.ApiAccessLog;
import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.excel.core.util.ExcelUtils;
import cn.iocoder.yudao.module.pss.controller.admin.packageplaninfo.vo.PackagePlanInfoPageReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.packageplaninfo.vo.PackagePlanInfoRespVO;
import cn.iocoder.yudao.module.pss.controller.admin.packageplaninfo.vo.PackagePlanInfoSaveReqVO;
import cn.iocoder.yudao.module.pss.dal.dataobject.packageplaninfo.PackagePlanInfoDO;
import cn.iocoder.yudao.module.pss.service.packageplaninfo.PackagePlanInfoService;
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
@Tag(name = "管理后台 - 包装计划模版信息")
@RestController
@RequestMapping("/pss/package-plan-info")
@Validated
public class PackagePlanInfoController {

    @Resource
    private PackagePlanInfoService packagePlanInfoService;

    @PostMapping("/create")
    @Operation(summary = "创建包装计划模版信息")
    @PreAuthorize("@ss.hasPermission('pss:package-plan-info:create')")
    public CommonResult<Integer> createPackagePlanInfo(@Valid @RequestBody PackagePlanInfoSaveReqVO createReqVO) {
        return success(packagePlanInfoService.createPackagePlanInfo(createReqVO));
    }

    @PostMapping("/update")
    @Operation(summary = "更新包装计划模版信息")
    @PreAuthorize("@ss.hasPermission('pss:package-plan-info:update')")
    public CommonResult<Boolean> updatePackagePlanInfo(@Valid @RequestBody PackagePlanInfoSaveReqVO updateReqVO) {
        packagePlanInfoService.updatePackagePlanInfo(updateReqVO);
        return success(true);
    }

    @GetMapping("/delete")
    @Operation(summary = "删除包装计划模版信息")
    @PreAuthorize("@ss.hasPermission('pss:package-plan-info:delete')")
    public CommonResult<Boolean> deletePackagePlanInfo(@RequestParam("id") Integer id) {
        packagePlanInfoService.deletePackagePlanInfo(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得包装计划模版信息")
    @PreAuthorize("@ss.hasPermission('pss:package-plan-info:query')")
    public CommonResult<PackagePlanInfoRespVO> getPackagePlanInfo(@RequestParam("id") Integer id) {
        PackagePlanInfoDO packagePlanInfo = packagePlanInfoService.getPackagePlanInfo(id);
        return success(BeanUtils.toBean(packagePlanInfo, PackagePlanInfoRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得包装计划模版信息分页")
    @PreAuthorize("@ss.hasPermission('pss:package-plan-info:query')")
    public CommonResult<PageResult<PackagePlanInfoRespVO>> getPackagePlanInfoPage(@Valid PackagePlanInfoPageReqVO pageReqVO) {
        PageResult<PackagePlanInfoDO> pageResult = packagePlanInfoService.getPackagePlanInfoPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, PackagePlanInfoRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出包装计划模版信息 Excel")
    @PreAuthorize("@ss.hasPermission('pss:package-plan-info:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportPackagePlanInfoExcel(@Valid PackagePlanInfoPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<PackagePlanInfoDO> list = packagePlanInfoService.getPackagePlanInfoPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "包装计划模版信息.xls", "数据", PackagePlanInfoRespVO.class,
                        BeanUtils.toBean(list, PackagePlanInfoRespVO.class));
    }

}