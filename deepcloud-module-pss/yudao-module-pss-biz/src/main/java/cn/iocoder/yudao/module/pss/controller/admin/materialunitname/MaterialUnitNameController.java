package cn.iocoder.yudao.module.pss.controller.admin.materialunitname;

import cn.iocoder.yudao.framework.apilog.core.annotation.ApiAccessLog;
import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.excel.core.util.ExcelUtils;
import cn.iocoder.yudao.module.pss.controller.admin.materialpiecesunitname.vo.MaterialPiecesUnitNameExportVO;
import cn.iocoder.yudao.module.pss.controller.admin.materialunitname.vo.MaterialUnitNamePageReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.materialunitname.vo.MaterialUnitNameRespVO;
import cn.iocoder.yudao.module.pss.controller.admin.materialunitname.vo.MaterialUnitNameSaveReqVO;
import cn.iocoder.yudao.module.pss.dal.dataobject.materialunitname.MaterialUnitNameDO;
import cn.iocoder.yudao.module.pss.service.materialunitname.MaterialUnitNameService;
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
@Tag(name = "管理后台 - 数量单位")
@RestController
@RequestMapping("/pss/material-unit-name")
@Validated
public class MaterialUnitNameController {

    @Resource
    private MaterialUnitNameService materialUnitNameService;

    @PostMapping("/create")
    @Operation(summary = "创建数量单位")
    @PreAuthorize("@ss.hasPermission('pss:material-unit-name:create')")
    public CommonResult<Integer> createMaterialUnitName(@Valid @RequestBody MaterialUnitNameSaveReqVO createReqVO) {
        return success(materialUnitNameService.createMaterialUnitName(createReqVO));
    }

    @PostMapping("/update")
    @Operation(summary = "更新数量单位")
    @PreAuthorize("@ss.hasPermission('pss:material-unit-name:update')")
    public CommonResult<Boolean> updateMaterialUnitName(@Valid @RequestBody MaterialUnitNameSaveReqVO updateReqVO) {
        materialUnitNameService.updateMaterialUnitName(updateReqVO);
        return success(true);
    }

    @GetMapping("/delete")
    @Operation(summary = "删除数量单位")
    @PreAuthorize("@ss.hasPermission('pss:material-unit-name:delete')")
    public CommonResult<Boolean> deleteMaterialUnitName(@RequestParam("id") Integer id) {
        materialUnitNameService.deleteMaterialUnitName(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得数量单位")
    @PreAuthorize("@ss.hasPermission('pss:material-unit-name:get')")
    public CommonResult<MaterialUnitNameRespVO> getMaterialUnitName(@RequestParam("id") Integer id) {
        MaterialUnitNameDO materialUnitName = materialUnitNameService.getMaterialUnitName(id);
        return success(BeanUtils.toBean(materialUnitName, MaterialUnitNameRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得数量单位分页")
    @PreAuthorize("@ss.hasPermission('pss:material-unit-name:page')")
    public CommonResult<PageResult<MaterialUnitNameRespVO>> getMaterialUnitNamePage(@Valid MaterialUnitNamePageReqVO pageReqVO) {
        PageResult<MaterialUnitNameDO> pageResult = materialUnitNameService.getMaterialUnitNamePage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, MaterialUnitNameRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出数量单位 Excel")
    @PreAuthorize("@ss.hasPermission('pss:material-unit-name:export-excel')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportMaterialUnitNameExcel(@Valid MaterialUnitNamePageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<MaterialUnitNameDO> list = materialUnitNameService.getMaterialUnitNamePage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "数量单位.xls", "数据", MaterialPiecesUnitNameExportVO.class,
                        BeanUtils.toBean(list, MaterialPiecesUnitNameExportVO.class));
    }

}