package cn.iocoder.yudao.module.pss.controller.admin.materialpiecesunitname;

import cn.iocoder.yudao.framework.apilog.core.annotation.ApiAccessLog;
import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.excel.core.util.ExcelUtils;
import cn.iocoder.yudao.module.pss.controller.admin.materialpiecesunitname.vo.MaterialPiecesUnitNameExportVO;
import cn.iocoder.yudao.module.pss.controller.admin.materialpiecesunitname.vo.MaterialPiecesUnitNamePageReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.materialpiecesunitname.vo.MaterialPiecesUnitNameRespVO;
import cn.iocoder.yudao.module.pss.controller.admin.materialpiecesunitname.vo.MaterialPiecesUnitNameSaveReqVO;
import cn.iocoder.yudao.module.pss.dal.dataobject.materialpiecesunitname.MaterialPiecesUnitNameDO;
import cn.iocoder.yudao.module.pss.service.materialpiecesunitname.MaterialPiecesUnitNameService;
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
@Tag(name = "管理后台 - 件数单位")
@RestController
@RequestMapping("/pss/material-pieces-unit-name")
@Validated
public class MaterialPiecesUnitNameController {

    @Resource
    private MaterialPiecesUnitNameService materialPiecesUnitNameService;

    @PostMapping("/create")
    @Operation(summary = "创建件数单位")
    @PreAuthorize("@ss.hasPermission('pss:material-pieces-unit-name:create')")
    public CommonResult<Integer> createMaterialPiecesUnitName(@Valid @RequestBody MaterialPiecesUnitNameSaveReqVO createReqVO) {
        return success(materialPiecesUnitNameService.createMaterialPiecesUnitName(createReqVO));
    }

    @PostMapping("/update")
    @Operation(summary = "更新件数单位")
    @PreAuthorize("@ss.hasPermission('pss:material-pieces-unit-name:update')")
    public CommonResult<Boolean> updateMaterialPiecesUnitName(@Valid @RequestBody MaterialPiecesUnitNameSaveReqVO updateReqVO) {
        materialPiecesUnitNameService.updateMaterialPiecesUnitName(updateReqVO);
        return success(true);
    }

    @GetMapping("/delete")
    @Operation(summary = "删除件数单位")
    @PreAuthorize("@ss.hasPermission('pss:material-pieces-unit-name:delete')")
    public CommonResult<Boolean> deleteMaterialPiecesUnitName(@RequestParam("id") Integer id) {
        materialPiecesUnitNameService.deleteMaterialPiecesUnitName(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得件数单位")
    @PreAuthorize("@ss.hasPermission('pss:material-pieces-unit-name:get')")
    public CommonResult<MaterialPiecesUnitNameRespVO> getMaterialPiecesUnitName(@RequestParam("id") Integer id) {
        MaterialPiecesUnitNameDO materialPiecesUnitName = materialPiecesUnitNameService.getMaterialPiecesUnitName(id);
        return success(BeanUtils.toBean(materialPiecesUnitName, MaterialPiecesUnitNameRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得件数单位分页")
    @PreAuthorize("@ss.hasPermission('pss:material-pieces-unit-name:page')")
    public CommonResult<PageResult<MaterialPiecesUnitNameRespVO>> getMaterialPiecesUnitNamePage(@Valid MaterialPiecesUnitNamePageReqVO pageReqVO) {
        PageResult<MaterialPiecesUnitNameDO> pageResult = materialPiecesUnitNameService.getMaterialPiecesUnitNamePage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, MaterialPiecesUnitNameRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出件数单位 Excel")
    @PreAuthorize("@ss.hasPermission('pss:material-pieces-unit-name:export-excel')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportMaterialPiecesUnitNameExcel(@Valid MaterialPiecesUnitNamePageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<MaterialPiecesUnitNameDO> list = materialPiecesUnitNameService.getMaterialPiecesUnitNamePage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "件数单位.xls", "数据", MaterialPiecesUnitNameExportVO.class,
                        BeanUtils.toBean(list, MaterialPiecesUnitNameExportVO.class));
    }

}