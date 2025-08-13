package cn.iocoder.yudao.module.pss.controller.admin.warehouse;

import cn.iocoder.yudao.framework.apilog.core.annotation.ApiAccessLog;
import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.excel.core.util.ExcelUtils;
import cn.iocoder.yudao.module.pss.controller.admin.warehouse.vo.WarehouseExportVO;
import cn.iocoder.yudao.module.pss.controller.admin.warehouse.vo.WarehousePageReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.warehouse.vo.WarehouseRespVO;
import cn.iocoder.yudao.module.pss.controller.admin.warehouse.vo.WarehouseSaveReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.warehousetransfer.vo.ScaleWarehouseRespVO;
import cn.iocoder.yudao.module.pss.dal.dataobject.warehouse.WarehouseDO;
import cn.iocoder.yudao.module.pss.service.warehouse.WarehouseService;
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
@Tag(name = "管理后台 - 基础仓库信息")
@RestController
@RequestMapping("/pss/warehouse")
@Validated
public class WarehouseController {

    @Resource
    private WarehouseService warehouseService;

    @PostMapping("/create")
    @Operation(summary = "创建基础仓库信息")
    @PreAuthorize("@ss.hasPermission('pss:warehouse:create')")
    public CommonResult<Integer> createWarehouse(@Valid @RequestBody WarehouseSaveReqVO createReqVO) {
        return success(warehouseService.createWarehouse(createReqVO));
    }

    @PostMapping("/update")
    @Operation(summary = "更新基础仓库信息")
    @PreAuthorize("@ss.hasPermission('pss:warehouse:update')")
    public CommonResult<Boolean> updateWarehouse(@Valid @RequestBody WarehouseSaveReqVO updateReqVO) {
        warehouseService.updateWarehouse(updateReqVO);
        return success(true);
    }

    @GetMapping("/delete")
    @Operation(summary = "删除基础仓库信息")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('pss:warehouse:delete')")
    public CommonResult<Boolean> deleteWarehouse(@RequestParam("id") Integer id) {
        warehouseService.deleteWarehouse(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得基础仓库信息")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('pss:warehouse:get')")
    public CommonResult<WarehouseRespVO> getWarehouse(@RequestParam("id") Integer id) {
        WarehouseDO warehouse = warehouseService.getWarehouse(id);
        return success(BeanUtils.toBean(warehouse, WarehouseRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得基础仓库信息分页")
    @PreAuthorize("@ss.hasPermission('pss:warehouse:page')")
    public CommonResult<PageResult<WarehouseRespVO>> getWarehousePage(@Valid WarehousePageReqVO pageReqVO) {
        PageResult<WarehouseDO> pageResult = warehouseService.getWarehousePage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, WarehouseRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出基础仓库信息 Excel")
    @PreAuthorize("@ss.hasPermission('pss:warehouse:export-excel')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportWarehouseExcel(@Valid WarehousePageReqVO pageReqVO, HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<WarehouseDO> list = warehouseService.getWarehousePage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "基础仓库信息.xls", "数据", WarehouseExportVO.class, BeanUtils.toBean(list, WarehouseExportVO.class));
    }

    @GetMapping("/getByScaleCode")
    @Operation(summary = "根据秤编号获得仓库信息")
    @PreAuthorize("@ss.hasRole('scale')")
    public CommonResult<Map<String, Object>> getByScaleCode(@RequestParam("scaleCode") String scaleCode) {
        List<ScaleWarehouseRespVO> warehouseRespVOList = warehouseService.getByScaleCode(scaleCode);
        Map<String, Object> result = new HashMap<>(8);
        result.put("scaleCode", scaleCode);
        result.put("dataList", warehouseRespVOList);
        return success(result);
    }

}