package cn.iocoder.yudao.module.pss.controller.admin.materialbatchinfo;

import cn.iocoder.yudao.framework.apilog.core.annotation.ApiAccessLog;
import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.excel.core.util.ExcelUtils;
import cn.iocoder.yudao.module.pss.controller.admin.materialbatchinfo.vo.MaterialBatchInfoExportVO;
import cn.iocoder.yudao.module.pss.controller.admin.materialbatchinfo.vo.MaterialBatchInfoPageReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.materialbatchinfo.vo.MaterialBatchInfoRespVO;
import cn.iocoder.yudao.module.pss.controller.admin.materialbatchinfo.vo.MaterialBatchInfoSaveReqVO;
import cn.iocoder.yudao.module.pss.dal.dataobject.materialbatchinfo.MaterialBatchInfoDO;
import cn.iocoder.yudao.module.pss.service.materialbatchinfo.MaterialBatchInfoService;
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
@Tag(name = "管理后台 - 物料批次记录")
@RestController
@RequestMapping("/pss/material-batch-info")
@Validated
public class MaterialBatchInfoController {

    @Resource
    private MaterialBatchInfoService materialBatchInfoService;

    @PostMapping("/create")
    @Operation(summary = "创建物料批次记录")
    @PreAuthorize("@ss.hasPermission('pss:material-batch-info:create')")
    public CommonResult<Long> createMaterialBatchInfo(@Valid @RequestBody MaterialBatchInfoSaveReqVO createReqVO) {
        return success(materialBatchInfoService.createMaterialBatchInfo(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新物料批次记录")
    @PreAuthorize("@ss.hasPermission('pss:material-batch-info:update')")
    public CommonResult<Boolean> updateMaterialBatchInfo(@Valid @RequestBody MaterialBatchInfoSaveReqVO updateReqVO) {
        materialBatchInfoService.updateMaterialBatchInfo(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除物料批次记录")
    @PreAuthorize("@ss.hasPermission('pss:material-batch-info:delete')")
    public CommonResult<Boolean> deleteMaterialBatchInfo(@RequestParam("id") Long id) {
        materialBatchInfoService.deleteMaterialBatchInfo(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得物料批次记录")
    @PreAuthorize("@ss.hasPermission('pss:material-batch-info:get')")
    public CommonResult<MaterialBatchInfoRespVO> getMaterialBatchInfo(@RequestParam("id") Long id) {
        MaterialBatchInfoDO materialBatchInfo = materialBatchInfoService.getMaterialBatchInfo(id);
        return success(BeanUtils.toBean(materialBatchInfo, MaterialBatchInfoRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得物料批次记录分页")
    @PreAuthorize("@ss.hasPermission('pss:material-batch-info:page')")
    public CommonResult<PageResult<MaterialBatchInfoRespVO>> getMaterialBatchInfoPage(@Valid MaterialBatchInfoPageReqVO pageReqVO) {
        PageResult<MaterialBatchInfoRespVO> pageResult = materialBatchInfoService.getMaterialBatchInfoPage(pageReqVO);
        return success(pageResult);
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出物料批次记录 Excel")
    @PreAuthorize("@ss.hasPermission('pss:material-batch-info:export-excel')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportMaterialBatchInfoExcel(@Valid MaterialBatchInfoPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<MaterialBatchInfoRespVO> list = materialBatchInfoService.getMaterialBatchInfoPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "物料批次记录.xls", "数据", MaterialBatchInfoExportVO.class, BeanUtils.toBean(list, MaterialBatchInfoExportVO.class));
    }

}