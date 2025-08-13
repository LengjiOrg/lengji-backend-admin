package cn.iocoder.yudao.module.pss.controller.admin.scaleinformation;

import cn.iocoder.yudao.framework.apilog.core.annotation.ApiAccessLog;
import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.excel.core.util.ExcelUtils;
import cn.iocoder.yudao.module.pss.controller.admin.scaleinformation.vo.ScaleInformationInfoVO;
import cn.iocoder.yudao.module.pss.controller.admin.scaleinformation.vo.ScaleInformationPageReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.scaleinformation.vo.ScaleInformationRespVO;
import cn.iocoder.yudao.module.pss.controller.admin.scaleinformation.vo.ScaleInformationSaveReqVO;
import cn.iocoder.yudao.module.pss.service.scaleinformation.ScaleInformationService;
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
@Tag(name = "管理后台 - 秤基本信息")
@RestController
@RequestMapping("/pss/scale-information")
@Validated
public class ScaleInformationController {

    @Resource
    private ScaleInformationService scaleInformationService;

    @GetMapping("/queryDayEndGroupsByScaleCode")
    @Operation(summary = "通过秤编号查询日盘物料分组")
    @PreAuthorize("@ss.hasRole('scale')")
    public CommonResult<List<String>> queryDayEndGroupsByScaleCode(@Valid ScaleInformationInfoVO createReqVO) {
        return success(scaleInformationService.queryDayEndGroupsByScaleCode(createReqVO));
    }

    @PostMapping("/create")
    @Operation(summary = "创建秤基本信息")
    @PreAuthorize("@ss.hasPermission('pss:scale-information:create')")
    public CommonResult<Integer> createScaleInformation(@Valid @RequestBody ScaleInformationSaveReqVO createReqVO) {
        return success(scaleInformationService.createScaleInformation(createReqVO));
    }

    @PostMapping("/update")
    @Operation(summary = "更新秤基本信息")
    @PreAuthorize("@ss.hasPermission('pss:scale-information:update')")
    public CommonResult<Boolean> updateScaleInformation(@Valid @RequestBody ScaleInformationSaveReqVO updateReqVO) {
        scaleInformationService.updateScaleInformation(updateReqVO);
        return success(true);
    }

    @GetMapping("/delete")
    @Operation(summary = "删除秤基本信息")
    @PreAuthorize("@ss.hasPermission('pss:scale-information:delete')")
    public CommonResult<Boolean> deleteScaleInformation(@RequestParam("id") Integer id) {
        scaleInformationService.deleteScaleInformation(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得秤基本信息")
    @PreAuthorize("@ss.hasPermission('pss:scale-information:query')")
    public CommonResult<ScaleInformationRespVO> getScaleInformation(@RequestParam("id") Integer id) {
        ScaleInformationRespVO scaleInformation = scaleInformationService.getScaleInformation(id);
        return success(scaleInformation);
    }

    @GetMapping("/page")
    @Operation(summary = "获得秤基本信息分页")
    @PreAuthorize("@ss.hasPermission('pss:scale-information:query')")
    public CommonResult<PageResult<ScaleInformationRespVO>> getScaleInformationPage(@Valid ScaleInformationPageReqVO pageReqVO) {
        PageResult<ScaleInformationRespVO> pageResult = scaleInformationService.getScaleInformationPage(pageReqVO);
        return success(pageResult);
    }

    @GetMapping("/list")
    @Operation(summary = "获得秤基本信息列表")
    @PreAuthorize("@ss.hasPermission('pss:scale-information:query')")
    public CommonResult<List<ScaleInformationRespVO>> getScaleInformationList(ScaleInformationPageReqVO reqVO) {
        List<ScaleInformationRespVO> result = scaleInformationService.getScaleInformationList(reqVO);
        return success(result);
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出秤基本信息 Excel")
    @PreAuthorize("@ss.hasPermission('pss:scale-information:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportScaleInformationExcel(@Valid ScaleInformationPageReqVO pageReqVO,
                                            HttpServletResponse response) throws IOException {
        List<ScaleInformationRespVO> list = scaleInformationService.getScaleInformationWithoutPage(pageReqVO);
        // 导出 Excel
        ExcelUtils.write(response, "秤基本信息.xls", "数据", ScaleInformationRespVO.class, list);
    }

}