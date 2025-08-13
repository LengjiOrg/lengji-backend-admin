package cn.iocoder.yudao.module.pss.controller.admin.material;

import cn.iocoder.yudao.framework.apilog.core.annotation.ApiAccessLog;
import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.excel.core.util.ExcelUtils;
import cn.iocoder.yudao.module.pss.controller.admin.material.vo.*;
import cn.iocoder.yudao.module.pss.service.material.MaterialService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static cn.iocoder.yudao.framework.apilog.core.enums.OperateTypeEnum.EXPORT;
import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

/**
 * @author Administrator
 */
@Tag(name = "管理后台 - 物料基础信息")
@RestController
@RequestMapping("/pss/material")
@Validated
public class MaterialController {

    @Resource
    private MaterialService materialService;

    @PostMapping("/create")
    @Operation(summary = "创建物料基础信息")
    @PreAuthorize("@ss.hasPermission('pss:material:create')")
    public CommonResult<Integer> createMaterial(@Valid @RequestBody MaterialSaveReqVO createReqVO) {
        return success(materialService.createMaterial(createReqVO));
    }

    @PostMapping("/update")
    @Operation(summary = "更新物料基础信息")
    @PreAuthorize("@ss.hasPermission('pss:material:update')")
    public CommonResult<Boolean> updateMaterial(@Valid @RequestBody MaterialSaveReqVO updateReqVO) {
        materialService.updateMaterial(updateReqVO);
        return success(true);
    }

    @GetMapping("/delete")
    @Operation(summary = "删除物料基础信息")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('pss:material:delete')")
    public CommonResult<Boolean> deleteMaterial(@RequestParam("id") Integer id) {
        materialService.deleteMaterial(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得物料基础信息")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('pss:material:get')")
    public CommonResult<MaterialRespVO> getMaterial(@RequestParam("id") Integer id) {
        MaterialRespVO material = materialService.getMaterial(id);
        return success(material);
    }

    @GetMapping("/page")
    @Operation(summary = "获得物料基础信息分页")
    @PreAuthorize("@ss.hasPermission('pss:material:page')")
    public CommonResult<PageResult<MaterialRespVO>> getMaterialPage(@Valid MaterialPageReqVO pageReqVO) {
        if (!pageReqVO.getPageFlag()) {
            pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        }
        PageResult<MaterialRespVO> pageResult = materialService.getMaterialPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, MaterialRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出物料基础信息 Excel")
    @PreAuthorize("@ss.hasPermission('pss:material:export-excel')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportMaterialExcel(@Valid MaterialPageReqVO pageReqVO,
                                    HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<MaterialRespVO> list = materialService.getMaterialPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "物料基础信息.xls", "数据", MaterialExportVO.class,
                BeanUtils.toBean(list, MaterialExportVO.class));
    }

    @GetMapping("/getByMaterialCodes")
    @Operation(summary = "根据物料编码获取物料基础信息")
    @PreAuthorize("@ss.hasRole('scale')")
    public CommonResult<Map<String, Object>> getByMaterialCodes(@RequestParam("materialCodes") String[] materialCodes) {
        Map<String, Object> result = new HashMap<>(16);
        result.put("materialList", materialService.getByMaterialCodes(materialCodes));
        return success(result);
    }

    @GetMapping("/list")
    @Operation(summary = "查询分类编码下物料信息")
    @PreAuthorize("@ss.hasPermission('pss:material:page')")
    public CommonResult<List<MaterialListRespVO>> getMaterialList() {
        return success(materialService.getMaterialList());
    }

}