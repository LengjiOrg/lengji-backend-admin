package cn.iocoder.yudao.module.pss.controller.admin.materialorigin;

import cn.iocoder.yudao.framework.apilog.core.annotation.ApiAccessLog;
import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.excel.core.util.ExcelUtils;
import cn.iocoder.yudao.module.pss.controller.admin.materialorigin.vo.MaterialOriginExportVO;
import cn.iocoder.yudao.module.pss.controller.admin.materialorigin.vo.MaterialOriginPageReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.materialorigin.vo.MaterialOriginRespVO;
import cn.iocoder.yudao.module.pss.controller.admin.materialorigin.vo.MaterialOriginSaveReqVO;
import cn.iocoder.yudao.module.pss.dal.dataobject.materialorigin.MaterialOriginDO;
import cn.iocoder.yudao.module.pss.service.materialorigin.MaterialOriginService;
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
@Tag(name = "管理后台 - 物料产地字典")
@RestController
@RequestMapping("/pss/material-origin")
@Validated
public class MaterialOriginController {

    @Resource
    private MaterialOriginService materialOriginService;

    @PostMapping("/create")
    @Operation(summary = "创建物料产地字典")
    @PreAuthorize("@ss.hasPermission('pss:material-origin:create')")
    public CommonResult<Integer> createMaterialOrigin(@Valid @RequestBody MaterialOriginSaveReqVO createReqVO) {
        return success(materialOriginService.createMaterialOrigin(createReqVO));
    }

    @PostMapping("/update")
    @Operation(summary = "更新物料产地字典")
    @PreAuthorize("@ss.hasPermission('pss:material-origin:update')")
    public CommonResult<Boolean> updateMaterialOrigin(@Valid @RequestBody MaterialOriginSaveReqVO updateReqVO) {
        materialOriginService.updateMaterialOrigin(updateReqVO);
        return success(true);
    }

    @GetMapping("/delete")
    @Operation(summary = "删除物料产地字典")
    @PreAuthorize("@ss.hasPermission('pss:material-origin:delete')")
    public CommonResult<Boolean> deleteMaterialOrigin(@RequestParam("id") Integer id) {
        materialOriginService.deleteMaterialOrigin(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得物料产地字典")
    @PreAuthorize("@ss.hasPermission('pss:material-origin:get')")
    public CommonResult<MaterialOriginRespVO> getMaterialOrigin(@RequestParam("id") Integer id) {
        MaterialOriginDO materialOrigin = materialOriginService.getMaterialOrigin(id);
        return success(BeanUtils.toBean(materialOrigin, MaterialOriginRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得物料产地字典分页")
    @PreAuthorize("@ss.hasPermission('pss:material-origin:page')")
    public CommonResult<PageResult<MaterialOriginRespVO>> getMaterialOriginPage(@Valid MaterialOriginPageReqVO pageReqVO) {
        PageResult<MaterialOriginDO> pageResult = materialOriginService.getMaterialOriginPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, MaterialOriginRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出物料产地字典 Excel")
    @PreAuthorize("@ss.hasPermission('pss:material-origin:export-excel')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportMaterialOriginExcel(@Valid MaterialOriginPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<MaterialOriginDO> list = materialOriginService.getMaterialOriginPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "物料产地字典.xls", "数据", MaterialOriginExportVO.class,
                        BeanUtils.toBean(list, MaterialOriginExportVO.class));
    }

}