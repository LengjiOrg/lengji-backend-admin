package cn.iocoder.yudao.module.pss.controller.admin.logisticsvehicle;

import org.springframework.web.bind.annotation.*;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.security.access.prepost.PreAuthorize;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.Operation;

import jakarta.validation.constraints.*;
import jakarta.validation.*;
import jakarta.servlet.http.*;
import java.util.*;
import java.io.IOException;

import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

import cn.iocoder.yudao.framework.excel.core.util.ExcelUtils;

import cn.iocoder.yudao.framework.apilog.core.annotation.ApiAccessLog;
import static cn.iocoder.yudao.framework.apilog.core.enums.OperateTypeEnum.*;

import cn.iocoder.yudao.module.pss.controller.admin.logisticsvehicle.vo.*;
import cn.iocoder.yudao.module.pss.dal.dataobject.logisticsvehicle.LogisticsVehicleDO;
import cn.iocoder.yudao.module.pss.service.logisticsvehicle.LogisticsVehicleService;

@Tag(name = "管理后台 - 物流车信息")
@RestController
@RequestMapping("/pss/logistics-vehicle")
@Validated
public class LogisticsVehicleController {

    @Resource
    private LogisticsVehicleService logisticsVehicleService;

    @PostMapping("/create")
    @Operation(summary = "创建物流车信息")
    @PreAuthorize("@ss.hasPermission('pss:logistics-vehicle:create')")
    public CommonResult<Integer> createLogisticsVehicle(@Valid @RequestBody LogisticsVehicleSaveReqVO createReqVO) {
        return success(logisticsVehicleService.createLogisticsVehicle(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新物流车信息")
    @PreAuthorize("@ss.hasPermission('pss:logistics-vehicle:update')")
    public CommonResult<Boolean> updateLogisticsVehicle(@Valid @RequestBody LogisticsVehicleSaveReqVO updateReqVO) {
        logisticsVehicleService.updateLogisticsVehicle(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除物流车信息")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('pss:logistics-vehicle:delete')")
    public CommonResult<Boolean> deleteLogisticsVehicle(@RequestParam("id") Integer id) {
        logisticsVehicleService.deleteLogisticsVehicle(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得物流车信息")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('pss:logistics-vehicle:query')")
    public CommonResult<LogisticsVehicleRespVO> getLogisticsVehicle(@RequestParam("id") Integer id) {
        LogisticsVehicleDO logisticsVehicle = logisticsVehicleService.getLogisticsVehicle(id);
        return success(BeanUtils.toBean(logisticsVehicle, LogisticsVehicleRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得物流车信息分页")
    @PreAuthorize("@ss.hasPermission('pss:logistics-vehicle:query')")
    public CommonResult<PageResult<LogisticsVehicleRespVO>> getLogisticsVehiclePage(@Valid LogisticsVehiclePageReqVO pageReqVO) {
        if(pageReqVO.getChoosePage() != null && !pageReqVO.getChoosePage()) {
            pageReqVO.setPageSize(-1);
        }
        PageResult<LogisticsVehicleDO> pageResult = logisticsVehicleService.getLogisticsVehiclePage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, LogisticsVehicleRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出物流车信息 Excel")
    @PreAuthorize("@ss.hasPermission('pss:logistics-vehicle:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportLogisticsVehicleExcel(@Valid LogisticsVehiclePageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<LogisticsVehicleDO> list = logisticsVehicleService.getLogisticsVehiclePage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "物流车信息.xls", "数据", LogisticsVehicleRespVO.class,
                        BeanUtils.toBean(list, LogisticsVehicleRespVO.class));
    }

}