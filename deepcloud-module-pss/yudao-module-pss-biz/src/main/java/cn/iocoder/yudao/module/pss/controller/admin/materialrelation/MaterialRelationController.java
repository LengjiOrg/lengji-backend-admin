package cn.iocoder.yudao.module.pss.controller.admin.materialrelation;

import cn.iocoder.yudao.framework.apilog.core.annotation.ApiAccessLog;
import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.excel.core.util.ExcelUtils;
import cn.iocoder.yudao.module.pss.controller.admin.materialrelation.vo.MaterialRelationPageReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.materialrelation.vo.MaterialRelationRespVO;
import cn.iocoder.yudao.module.pss.controller.admin.materialrelation.vo.MaterialRelationSaveReqVO;
import cn.iocoder.yudao.module.pss.dal.dataobject.materialrelation.MaterialRelationDO;
import cn.iocoder.yudao.module.pss.service.materialrelation.MaterialRelationService;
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
@Tag(name = "管理后台 - 物料属性关联关系")
@RestController
@RequestMapping("/pss/material-relation")
@Validated
public class MaterialRelationController {

    @Resource
    private MaterialRelationService materialRelationService;

    @PostMapping("/create")
    @Operation(summary = "创建物料属性关联关系")
    @PreAuthorize("@ss.hasPermission('pss:material-relation:create')")
    public CommonResult<Integer> createMaterialRelation(@Valid @RequestBody MaterialRelationSaveReqVO createReqVO) {
        return success(materialRelationService.createMaterialRelation(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新物料属性关联关系")
    @PreAuthorize("@ss.hasPermission('pss:material-relation:update')")
    public CommonResult<Boolean> updateMaterialRelation(@Valid @RequestBody MaterialRelationSaveReqVO updateReqVO) {
        materialRelationService.updateMaterialRelation(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除物料属性关联关系")
    @PreAuthorize("@ss.hasPermission('pss:material-relation:delete')")
    public CommonResult<Boolean> deleteMaterialRelation(@RequestParam("id") Integer id) {
        materialRelationService.deleteMaterialRelation(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得物料属性关联关系")
    @PreAuthorize("@ss.hasPermission('pss:material-relation:get')")
    public CommonResult<MaterialRelationRespVO> getMaterialRelation(@RequestParam("id") Integer id) {
        MaterialRelationDO materialRelation = materialRelationService.getMaterialRelation(id);
        return success(BeanUtils.toBean(materialRelation, MaterialRelationRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得物料属性关联关系分页")
    @PreAuthorize("@ss.hasPermission('pss:material-relation:page')")
    public CommonResult<PageResult<MaterialRelationRespVO>> getMaterialRelationPage(@Valid MaterialRelationPageReqVO pageReqVO) {
        PageResult<MaterialRelationDO> pageResult = materialRelationService.getMaterialRelationPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, MaterialRelationRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出物料属性关联关系 Excel")
    @PreAuthorize("@ss.hasPermission('pss:material-relation:export-excel')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportMaterialRelationExcel(@Valid MaterialRelationPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<MaterialRelationDO> list = materialRelationService.getMaterialRelationPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "物料属性关联关系.xls", "数据", MaterialRelationRespVO.class,
                        BeanUtils.toBean(list, MaterialRelationRespVO.class));
    }

}