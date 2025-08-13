package cn.iocoder.yudao.module.pss.controller.admin.supplier;

import cn.iocoder.yudao.framework.apilog.core.annotation.ApiAccessLog;
import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.excel.core.util.ExcelUtils;
import cn.iocoder.yudao.module.pss.controller.admin.supplier.vo.*;
import cn.iocoder.yudao.module.pss.service.supplier.SupplierService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.util.List;

import static cn.iocoder.yudao.framework.apilog.core.enums.OperateTypeEnum.EXPORT;
import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

/**
 * @author Administrator
 * @date 2025/5/19 11:11
 */
@Tag(name = "管理后台 - 供应商管理")
@RestController
@RequestMapping("/pss/supplier")
@Validated
public class SupplierController {

    @Autowired
    private SupplierService supplierService;

    @PostMapping("create")
    @Operation(summary = "新建")
    @PreAuthorize("@ss.hasPermission('pss:supplier:create')")
    public CommonResult<Long> create(@Valid @RequestBody SupplierAddBO supplierAddBO) {
        return success(supplierService.create(supplierAddBO));
    }

    @PostMapping("update")
    @Operation(summary = "编辑")
    @PreAuthorize("@ss.hasPermission('pss:supplier:update')")
    public CommonResult<Boolean> update(@Valid @RequestBody SupplierUpdateBO supplierUpdateBO) {
        supplierService.update(supplierUpdateBO);
        return success(true);
    }

    @PostMapping("delete")
    @Operation(summary = "删除")
    @PreAuthorize("@ss.hasPermission('pss:supplier:delete')")
    public CommonResult<Boolean> delete(@RequestParam("id") Long id) {
        supplierService.delete(id);
        return success(true);
    }

    @GetMapping("getDetails")
    @Operation(summary = "详情")
    @PreAuthorize("@ss.hasPermission('pss:supplier:getDetails')")
    public CommonResult<SupplierVO> getDetails(@RequestParam("id") Long id) {
        SupplierVO supplierVO = supplierService.getDetails(id);
        return success(supplierVO);
    }

    @GetMapping("page")
    @Operation(summary = "分页查询")
    @PreAuthorize("@ss.hasPermission('pss:supplier:page')")
    public CommonResult<PageResult<SupplierDetailsVO>> selectPage(SupplierQuery supplierQuery) {
        return success(supplierService.selectPage(supplierQuery));
    }

    @GetMapping("list")
    @Operation(summary = "查询供应商列表")
    @PreAuthorize("@ss.hasPermission('pss:supplier:list')")
    public CommonResult<List<SupplierVO>> selectList(SupplierAddBO reqBo) {
        return success(supplierService.selectList(reqBo));
    }

    @GetMapping("export-excel")
    @Operation(summary = "导出Excel")
    @PreAuthorize("@ss.hasPermission('pss:supplier:export-excel')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportExcel(SupplierQuery supplierQuery,
                                   HttpServletResponse response) throws IOException {
        List<SupplierDetailsVO> supplierVOList = supplierService.selectWithoutPage(supplierQuery);
        // 导出 Excel
        ExcelUtils.write(response, "供应商.xls", "数据", SupplierExportVO.class,
                BeanUtils.toBean(supplierVOList, SupplierExportVO.class));
    }

}
