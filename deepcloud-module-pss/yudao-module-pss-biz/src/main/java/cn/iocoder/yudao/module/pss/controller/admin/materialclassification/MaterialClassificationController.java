package cn.iocoder.yudao.module.pss.controller.admin.materialclassification;

import cn.iocoder.yudao.framework.apilog.core.annotation.ApiAccessLog;
import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.excel.core.util.ExcelUtils;
import cn.iocoder.yudao.module.pss.controller.admin.materialclassification.vo.MaterialClassificationExportVO;
import cn.iocoder.yudao.module.pss.controller.admin.materialclassification.vo.MaterialClassificationQueryReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.materialclassification.vo.MaterialClassificationRespVO;
import cn.iocoder.yudao.module.pss.controller.admin.materialclassification.vo.MaterialClassificationSaveReqVO;
import cn.iocoder.yudao.module.pss.service.materialclassification.MaterialClassificationService;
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
@Tag(name = "管理后台 - 物料分类信息")
@RestController
@RequestMapping("/pss/material-classification")
@Validated
public class MaterialClassificationController {

    @Resource
    private MaterialClassificationService materialClassificationService;

    @PostMapping("/create")
    @Operation(summary = "创建物料分类信息")
    @PreAuthorize("@ss.hasPermission('pss:material-classification:create')")
    public CommonResult<Integer> createMaterialClassification(@Valid @RequestBody MaterialClassificationSaveReqVO createReqVO) {
        return success(materialClassificationService.createMaterialClassification(createReqVO));
    }

    @PostMapping("/update")
    @Operation(summary = "更新物料分类信息")
    @PreAuthorize("@ss.hasPermission('pss:material-classification:update')")
    public CommonResult<Boolean> updateMaterialClassification(@Valid @RequestBody MaterialClassificationSaveReqVO updateReqVO) {
        materialClassificationService.updateMaterialClassification(updateReqVO);
        return success(true);
    }

    @GetMapping("/delete")
    @Operation(summary = "删除物料分类信息")
    @PreAuthorize("@ss.hasPermission('pss:material-classification:delete')")
    public CommonResult<Boolean> deleteMaterialClassification(@RequestParam("id") Integer id) {
        materialClassificationService.deleteMaterialClassification(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得物料分类信息")
    @PreAuthorize("@ss.hasPermission('pss:material-classification:get')")
    public CommonResult<MaterialClassificationRespVO> getMaterialClassification(@RequestParam("id") Integer id) {
        MaterialClassificationRespVO materialClassification = materialClassificationService.getMaterialClassification(id);
        return success(materialClassification);
    }

    @GetMapping("/list")
    @Operation(summary = "获得物料分类信息列表")
    @PreAuthorize("@ss.hasPermission('pss:material-classification:list')")
    public CommonResult<List<MaterialClassificationRespVO>> getMaterialClassificationList(@Valid MaterialClassificationQueryReqVO reqVO) {
        List<MaterialClassificationRespVO> list = materialClassificationService.getMaterialClassificationList(reqVO);
        return success(list);
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出物料分类信息 Excel")
    @PreAuthorize("@ss.hasPermission('pss:material-classification:export-excel')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportMaterialClassificationExcel(@Valid MaterialClassificationQueryReqVO reqVO,
              HttpServletResponse response) throws IOException {
        List<MaterialClassificationExportVO> list = materialClassificationService.getExportData(reqVO);
        // 导出 Excel
        ExcelUtils.write(response, "物料分类信息.xls", "数据", MaterialClassificationExportVO.class, list);
    }

}