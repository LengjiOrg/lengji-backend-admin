package cn.iocoder.yudao.module.pss.controller.admin.materialmodel;

import cn.iocoder.yudao.framework.apilog.core.annotation.ApiAccessLog;
import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.excel.core.util.ExcelUtils;
import cn.iocoder.yudao.module.pss.controller.admin.materialmodel.vo.MaterialModelExportVO;
import cn.iocoder.yudao.module.pss.controller.admin.materialmodel.vo.MaterialModelPageReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.materialmodel.vo.MaterialModelRespVO;
import cn.iocoder.yudao.module.pss.controller.admin.materialmodel.vo.MaterialModelSaveReqVO;
import cn.iocoder.yudao.module.pss.dal.dataobject.materialmodel.MaterialModelDO;
import cn.iocoder.yudao.module.pss.service.materialmodel.MaterialModelService;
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
@Tag(name = "管理后台 - 物料型号字典")
@RestController
@RequestMapping("/pss/material-model")
@Validated
public class MaterialModelController {

    @Resource
    private MaterialModelService materialModelService;

    @PostMapping("/create")
    @Operation(summary = "创建物料型号字典")
    @PreAuthorize("@ss.hasPermission('pss:material-model:create')")
    public CommonResult<Integer> createMaterialModel(@Valid @RequestBody MaterialModelSaveReqVO createReqVO) {
        return success(materialModelService.createMaterialModel(createReqVO));
    }

    @PostMapping("/update")
    @Operation(summary = "更新物料型号字典")
    @PreAuthorize("@ss.hasPermission('pss:material-model:update')")
    public CommonResult<Boolean> updateMaterialModel(@Valid @RequestBody MaterialModelSaveReqVO updateReqVO) {
        materialModelService.updateMaterialModel(updateReqVO);
        return success(true);
    }

    @GetMapping("/delete")
    @Operation(summary = "删除物料型号字典")
    @PreAuthorize("@ss.hasPermission('pss:material-model:delete')")
    public CommonResult<Boolean> deleteMaterialModel(@RequestParam("id") Integer id) {
        materialModelService.deleteMaterialModel(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得物料型号字典")
    @PreAuthorize("@ss.hasPermission('pss:material-model:get')")
    public CommonResult<MaterialModelRespVO> getMaterialModel(@RequestParam("id") Integer id) {
        MaterialModelDO materialModel = materialModelService.getMaterialModel(id);
        return success(BeanUtils.toBean(materialModel, MaterialModelRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得物料型号字典分页")
    @PreAuthorize("@ss.hasPermission('pss:material-model:page')")
    public CommonResult<PageResult<MaterialModelRespVO>> getMaterialModelPage(@Valid MaterialModelPageReqVO pageReqVO) {
        PageResult<MaterialModelDO> pageResult = materialModelService.getMaterialModelPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, MaterialModelRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出物料型号字典 Excel")
    @PreAuthorize("@ss.hasPermission('pss:material-model:export-excel')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportMaterialModelExcel(@Valid MaterialModelPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<MaterialModelDO> list = materialModelService.getMaterialModelPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "物料型号字典.xls", "数据", MaterialModelExportVO.class,
                        BeanUtils.toBean(list, MaterialModelExportVO.class));
    }

}