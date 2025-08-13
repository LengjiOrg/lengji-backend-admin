package cn.iocoder.yudao.module.pss.controller.admin.materialspec;

import cn.iocoder.yudao.framework.apilog.core.annotation.ApiAccessLog;
import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.excel.core.util.ExcelUtils;
import cn.iocoder.yudao.module.pss.controller.admin.materialspec.vo.MaterialSpecExportVO;
import cn.iocoder.yudao.module.pss.controller.admin.materialspec.vo.MaterialSpecPageReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.materialspec.vo.MaterialSpecRespVO;
import cn.iocoder.yudao.module.pss.controller.admin.materialspec.vo.MaterialSpecSaveReqVO;
import cn.iocoder.yudao.module.pss.dal.dataobject.materialspec.MaterialSpecDO;
import cn.iocoder.yudao.module.pss.service.materialspec.MaterialSpecService;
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
@Tag(name = "管理后台 - 物料规格字典")
@RestController
@RequestMapping("/pss/material-spec")
@Validated
public class MaterialSpecController {

    @Resource
    private MaterialSpecService materialSpecService;

    @PostMapping("/create")
    @Operation(summary = "创建物料规格字典")
    @PreAuthorize("@ss.hasPermission('pss:material-spec:create')")
    public CommonResult<Integer> createMaterialSpec(@Valid @RequestBody MaterialSpecSaveReqVO createReqVO) {
        return success(materialSpecService.createMaterialSpec(createReqVO));
    }

    @PostMapping("/update")
    @Operation(summary = "更新物料规格字典")
    @PreAuthorize("@ss.hasPermission('pss:material-spec:update')")
    public CommonResult<Boolean> updateMaterialSpec(@Valid @RequestBody MaterialSpecSaveReqVO updateReqVO) {
        materialSpecService.updateMaterialSpec(updateReqVO);
        return success(true);
    }

    @GetMapping("/delete")
    @Operation(summary = "删除物料规格字典")
    @PreAuthorize("@ss.hasPermission('pss:material-spec:delete')")
    public CommonResult<Boolean> deleteMaterialSpec(@RequestParam("id") Integer id) {
        materialSpecService.deleteMaterialSpec(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得物料规格字典")
    @PreAuthorize("@ss.hasPermission('pss:material-spec:get')")
    public CommonResult<MaterialSpecRespVO> getMaterialSpec(@RequestParam("id") Integer id) {
        MaterialSpecDO materialSpec = materialSpecService.getMaterialSpec(id);
        return success(BeanUtils.toBean(materialSpec, MaterialSpecRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得物料规格字典分页")
    @PreAuthorize("@ss.hasPermission('pss:material-spec:page')")
    public CommonResult<PageResult<MaterialSpecRespVO>> getMaterialSpecPage(@Valid MaterialSpecPageReqVO pageReqVO) {
        PageResult<MaterialSpecDO> pageResult = materialSpecService.getMaterialSpecPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, MaterialSpecRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出物料规格字典 Excel")
    @PreAuthorize("@ss.hasPermission('pss:material-spec:export-excel')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportMaterialSpecExcel(@Valid MaterialSpecPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<MaterialSpecDO> list = materialSpecService.getMaterialSpecPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "物料规格字典.xls", "数据", MaterialSpecExportVO.class,
                        BeanUtils.toBean(list, MaterialSpecExportVO.class));
    }

}