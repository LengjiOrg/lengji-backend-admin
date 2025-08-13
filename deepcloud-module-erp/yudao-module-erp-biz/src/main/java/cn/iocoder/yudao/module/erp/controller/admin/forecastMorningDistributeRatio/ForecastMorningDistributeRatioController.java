package cn.iocoder.yudao.module.erp.controller.admin.forecastMorningDistributeRatio;

import static cn.iocoder.yudao.framework.apilog.core.enums.OperateTypeEnum.EXPORT;
import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

import cn.iocoder.yudao.framework.apilog.core.annotation.ApiAccessLog;
import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.excel.core.util.ExcelUtils;
import cn.iocoder.yudao.module.erp.controller.admin.forecastMorningDistributeRatio.vo.ForecastMorningDistributeRatioPageReqVO;
import cn.iocoder.yudao.module.erp.controller.admin.forecastMorningDistributeRatio.vo.ForecastMorningDistributeRatioRespVO;
import cn.iocoder.yudao.module.erp.controller.admin.forecastMorningDistributeRatio.vo.ForecastMorningDistributeRatioSaveReqVO;
import cn.iocoder.yudao.module.erp.dal.dataobject.forecastMorningDistributeRatio.ForecastMorningDistributeRatioDO;
import cn.iocoder.yudao.module.erp.service.forecastMorningDistributeRatio.ForecastMorningDistributeRatioService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import java.io.IOException;
import java.util.List;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@Tag(name = "管理后台 - ERP 预测模型-早配比例系数关系记录")
@RestController
@RequestMapping("/erp/forecast-morning-distribute-ratio")
@Validated
public class ForecastMorningDistributeRatioController {

    @Resource
    private ForecastMorningDistributeRatioService forecastMorningDistributeRatioService;

    @PostMapping("/create")
    @Operation(summary = "创建ERP 预测模型-早配比例系数关系记录")
    @PreAuthorize("@ss.hasPermission('erp:forecast-morning-distribute-ratio:create')")
    public CommonResult<Long> createForecastMorningDistributeRatio(@Valid @RequestBody ForecastMorningDistributeRatioSaveReqVO createReqVO) {
        return success(forecastMorningDistributeRatioService.createForecastMorningDistributeRatio(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新ERP 预测模型-早配比例系数关系记录")
    @PreAuthorize("@ss.hasPermission('erp:forecast-morning-distribute-ratio:update')")
    public CommonResult<Boolean> updateForecastMorningDistributeRatio(@Valid @RequestBody ForecastMorningDistributeRatioSaveReqVO updateReqVO) {
        forecastMorningDistributeRatioService.updateForecastMorningDistributeRatio(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除ERP 预测模型-早配比例系数关系记录")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('erp:forecast-morning-distribute-ratio:delete')")
    public CommonResult<Boolean> deleteForecastMorningDistributeRatio(@RequestParam("id") Long id) {
        forecastMorningDistributeRatioService.deleteForecastMorningDistributeRatio(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得ERP 预测模型-早配比例系数关系记录")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('erp:forecast-morning-distribute-ratio:query')")
    public CommonResult<ForecastMorningDistributeRatioRespVO> getForecastMorningDistributeRatio(@RequestParam("id") Long id) {
        ForecastMorningDistributeRatioDO forecastMorningDistributeRatio = forecastMorningDistributeRatioService.getForecastMorningDistributeRatio(id);
        return success(BeanUtils.toBean(forecastMorningDistributeRatio, ForecastMorningDistributeRatioRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得ERP 预测模型-早配比例系数关系记录分页")
    @PreAuthorize("@ss.hasPermission('erp:forecast-morning-distribute-ratio:query')")
    public CommonResult<PageResult<ForecastMorningDistributeRatioRespVO>> getForecastMorningDistributeRatioPage(@Valid ForecastMorningDistributeRatioPageReqVO pageReqVO) {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        PageResult<ForecastMorningDistributeRatioDO> pageResult = forecastMorningDistributeRatioService.getForecastMorningDistributeRatioPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, ForecastMorningDistributeRatioRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出ERP 预测模型-早配比例系数关系记录 Excel")
    @PreAuthorize("@ss.hasPermission('erp:forecast-morning-distribute-ratio:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportForecastMorningDistributeRatioExcel(@Valid ForecastMorningDistributeRatioPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<ForecastMorningDistributeRatioDO> list = forecastMorningDistributeRatioService.getForecastMorningDistributeRatioPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "ERP 预测模型-早配比例系数关系记录.xls", "数据", ForecastMorningDistributeRatioRespVO.class,
                        BeanUtils.toBean(list, ForecastMorningDistributeRatioRespVO.class));
    }

}