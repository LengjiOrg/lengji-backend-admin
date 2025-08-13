package cn.iocoder.yudao.module.pss.controller.admin.scalegroupinformation;

import cn.iocoder.yudao.framework.apilog.core.annotation.ApiAccessLog;
import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.excel.core.util.ExcelUtils;
import cn.iocoder.yudao.module.pss.controller.admin.scalegroupinformation.vo.ScaleGroupInformationPageReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.scalegroupinformation.vo.ScaleGroupInformationRespVO;
import cn.iocoder.yudao.module.pss.controller.admin.scalegroupinformation.vo.ScaleGroupInformationSaveReqVO;
import cn.iocoder.yudao.module.pss.service.scalegroupinformation.ScaleGroupInformationService;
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
@Tag(name = "管理后台 - 秤分组管理")
@RestController
@RequestMapping("/pss/scale-group-information")
@Validated
public class ScaleGroupInformationController {

    @Resource
    private ScaleGroupInformationService scaleGroupInformationService;

    @PostMapping("/create")
    @Operation(summary = "创建秤分组管理")
    @PreAuthorize("@ss.hasPermission('pss:scale-group-information:create')")
    public CommonResult<Integer> createScaleGroupInformation(@Valid @RequestBody ScaleGroupInformationSaveReqVO createReqVO) {
        return success(scaleGroupInformationService.createScaleGroupInformation(createReqVO));
    }

    @PostMapping("/update")
    @Operation(summary = "更新秤分组管理")
    @PreAuthorize("@ss.hasPermission('pss:scale-group-information:update')")
    public CommonResult<Boolean> updateScaleGroupInformation(@Valid @RequestBody ScaleGroupInformationSaveReqVO updateReqVO) {
        scaleGroupInformationService.updateScaleGroupInformation(updateReqVO);
        return success(true);
    }

    @GetMapping("/delete")
    @Operation(summary = "删除秤分组管理")
    @PreAuthorize("@ss.hasPermission('pss:scale-group-information:delete')")
    public CommonResult<Boolean> deleteScaleGroupInformation(@RequestParam("id") Integer id) {
        scaleGroupInformationService.deleteScaleGroupInformation(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得秤分组管理")
    @PreAuthorize("@ss.hasPermission('pss:scale-group-information:query')")
    public CommonResult<ScaleGroupInformationRespVO> getScaleGroupInformation(@RequestParam("scaleCode") String scaleCode, Integer groupId, String warehouseNo) {
        ScaleGroupInformationRespVO scaleGroupInformation = scaleGroupInformationService.getScaleGroupInformation(scaleCode, groupId, warehouseNo);
        return success(scaleGroupInformation);
    }

    @GetMapping("/page")
    @Operation(summary = "获得秤分组管理分页")
    @PreAuthorize("@ss.hasPermission('pss:scale-group-information:query')")
    public CommonResult<PageResult<ScaleGroupInformationRespVO>> getScaleGroupInformationPage(@Valid ScaleGroupInformationPageReqVO pageReqVO) {
        PageResult<ScaleGroupInformationRespVO> pageResult = scaleGroupInformationService.getScaleGroupInformationPage(pageReqVO);
        return success(pageResult);
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出秤分组管理 Excel")
    @PreAuthorize("@ss.hasPermission('pss:scale-group-information:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportScaleGroupInformationExcel(@Valid ScaleGroupInformationPageReqVO reqVO,
              HttpServletResponse response) throws IOException {
        List<ScaleGroupInformationRespVO> list = scaleGroupInformationService.getScaleGroupInformationWithoutPage(reqVO);
        // 导出 Excel
        ExcelUtils.write(response, "秤分组管理.xls", "数据", ScaleGroupInformationRespVO.class, list);
    }

}