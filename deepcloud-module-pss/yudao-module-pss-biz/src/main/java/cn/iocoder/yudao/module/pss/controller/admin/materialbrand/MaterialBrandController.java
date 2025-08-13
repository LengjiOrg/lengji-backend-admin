package cn.iocoder.yudao.module.pss.controller.admin.materialbrand;

import cn.iocoder.yudao.framework.apilog.core.annotation.ApiAccessLog;
import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.excel.core.util.ExcelUtils;
import cn.iocoder.yudao.module.pss.controller.admin.materialbrand.vo.MaterialBrandExportVO;
import cn.iocoder.yudao.module.pss.controller.admin.materialbrand.vo.MaterialBrandPageReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.materialbrand.vo.MaterialBrandRespVO;
import cn.iocoder.yudao.module.pss.controller.admin.materialbrand.vo.MaterialBrandSaveReqVO;
import cn.iocoder.yudao.module.pss.dal.dataobject.materialbrand.MaterialBrandDO;
import cn.iocoder.yudao.module.pss.service.materialbrand.MaterialBrandService;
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
@Tag(name = "管理后台 - 品牌字典")
@RestController
@RequestMapping("/pss/material-brand")
@Validated
public class MaterialBrandController {

    @Resource
    private MaterialBrandService materialBrandService;

    @PostMapping("/create")
    @Operation(summary = "创建品牌字典")
    @PreAuthorize("@ss.hasPermission('pss:material-brand:create')")
    public CommonResult<Integer> createMaterialBrand(@Valid @RequestBody MaterialBrandSaveReqVO createReqVO) {
        return success(materialBrandService.createMaterialBrand(createReqVO));
    }

    @PostMapping("/update")
    @Operation(summary = "更新品牌字典")
    @PreAuthorize("@ss.hasPermission('pss:material-brand:update')")
    public CommonResult<Boolean> updateMaterialBrand(@Valid @RequestBody MaterialBrandSaveReqVO updateReqVO) {
        materialBrandService.updateMaterialBrand(updateReqVO);
        return success(true);
    }

    @GetMapping("/delete")
    @Operation(summary = "删除品牌字典")
    @PreAuthorize("@ss.hasPermission('pss:material-brand:delete')")
    public CommonResult<Boolean> deleteMaterialBrand(@RequestParam("id") Integer id) {
        materialBrandService.deleteMaterialBrand(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得品牌字典")
    @PreAuthorize("@ss.hasPermission('pss:material-brand:get')")
    public CommonResult<MaterialBrandRespVO> getMaterialBrand(@RequestParam("id") Integer id) {
        MaterialBrandDO materialBrand = materialBrandService.getMaterialBrand(id);
        return success(BeanUtils.toBean(materialBrand, MaterialBrandRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得品牌字典分页")
    @PreAuthorize("@ss.hasPermission('pss:material-brand:page')")
    public CommonResult<PageResult<MaterialBrandRespVO>> getMaterialBrandPage(@Valid MaterialBrandPageReqVO pageReqVO) {
        PageResult<MaterialBrandDO> pageResult = materialBrandService.getMaterialBrandPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, MaterialBrandRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出品牌字典 Excel")
    @PreAuthorize("@ss.hasPermission('pss:material-brand:export-excel')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportMaterialBrandExcel(@Valid MaterialBrandPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<MaterialBrandDO> list = materialBrandService.getMaterialBrandPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "品牌字典.xls", "数据", MaterialBrandExportVO.class,
                        BeanUtils.toBean(list, MaterialBrandExportVO.class));
    }

}