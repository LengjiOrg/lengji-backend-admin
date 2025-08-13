package cn.iocoder.yudao.module.erp.controller.admin.forecastTemplateStore;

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

import cn.iocoder.yudao.module.erp.controller.admin.forecastTemplateStore.vo.*;
import cn.iocoder.yudao.module.erp.dal.dataobject.forecastTemplateStore.ForecastTemplateStoreDO;
import cn.iocoder.yudao.module.erp.service.forecastTemplateStore.ForecastTemplateStoreService;

@Tag(name = "管理后台 - ERP 预测模型-模板门店配置")
@RestController
@RequestMapping("/erp/forecast-template-store")
@Validated
public class ForecastTemplateStoreController {

    @Resource
    private ForecastTemplateStoreService forecastTemplateStoreService;

    @PostMapping("/create")
    @Operation(summary = "创建ERP 预测模型-模板门店配置")
    @PreAuthorize("@ss.hasPermission('erp:forecast-template-store:create')")
    public CommonResult<Long> createForecastTemplateStore(@Valid @RequestBody ForecastTemplateStoreSaveReqVO createReqVO) {
        return success(forecastTemplateStoreService.createForecastTemplateStore(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新ERP 预测模型-模板门店配置")
    @PreAuthorize("@ss.hasPermission('erp:forecast-template-store:update')")
    public CommonResult<Boolean> updateForecastTemplateStore(@Valid @RequestBody ForecastTemplateStoreSaveReqVO updateReqVO) {
        forecastTemplateStoreService.updateForecastTemplateStore(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除ERP 预测模型-模板门店配置")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('erp:forecast-template-store:delete')")
    public CommonResult<Boolean> deleteForecastTemplateStore(@RequestParam("id") Long id) {
        forecastTemplateStoreService.deleteForecastTemplateStore(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得ERP 预测模型-模板门店配置")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('erp:forecast-template-store:query')")
    public CommonResult<ForecastTemplateStoreRespVO> getForecastTemplateStore(@RequestParam("id") Long id) {
        ForecastTemplateStoreDO forecastTemplateStore = forecastTemplateStoreService.getForecastTemplateStore(id);
        return success(BeanUtils.toBean(forecastTemplateStore, ForecastTemplateStoreRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得ERP 预测模型-模板门店配置分页")
    @PreAuthorize("@ss.hasPermission('erp:forecast-template-store:query')")
    public CommonResult<PageResult<ForecastTemplateStoreRespVO>> getForecastTemplateStorePage(@Valid ForecastTemplateStorePageReqVO pageReqVO) {
        PageResult<ForecastTemplateStoreDO> pageResult = forecastTemplateStoreService.getForecastTemplateStorePage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, ForecastTemplateStoreRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出ERP 预测模型-模板门店配置 Excel")
    @PreAuthorize("@ss.hasPermission('erp:forecast-template-store:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportForecastTemplateStoreExcel(@Valid ForecastTemplateStorePageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<ForecastTemplateStoreDO> list = forecastTemplateStoreService.getForecastTemplateStorePage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "ERP 预测模型-模板门店配置.xls", "数据", ForecastTemplateStoreRespVO.class,
                        BeanUtils.toBean(list, ForecastTemplateStoreRespVO.class));
    }

}