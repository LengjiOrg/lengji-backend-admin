package cn.iocoder.yudao.module.pss.controller.admin.productionsinglepotconfig;

import cn.iocoder.yudao.framework.apilog.core.annotation.ApiAccessLog;
import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.excel.core.util.ExcelUtils;
import cn.iocoder.yudao.module.pss.controller.admin.productionsinglepotconfig.vo.ProductionSinglePotConfigExportVO;
import cn.iocoder.yudao.module.pss.controller.admin.productionsinglepotconfig.vo.ProductionSinglePotConfigPageReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.productionsinglepotconfig.vo.ProductionSinglePotConfigRespVO;
import cn.iocoder.yudao.module.pss.controller.admin.productionsinglepotconfig.vo.ProductionSinglePotConfigSaveReqVO;
import cn.iocoder.yudao.module.pss.service.productionsinglepotconfig.ProductionSinglePotConfigService;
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
@Tag(name = "管理后台 - 生产计划单锅参数")
@RestController
@RequestMapping("/pss/production-single-pot-config")
@Validated
public class ProductionSinglePotConfigController {

    @Resource
    private ProductionSinglePotConfigService productionSinglePotConfigService;

    @PostMapping("/create")
    @Operation(summary = "创建生产计划单锅参数")
    @PreAuthorize("@ss.hasPermission('pss:production-single-pot-config:create')")
    public CommonResult<Integer> createProductionSinglePotConfig(@Valid @RequestBody ProductionSinglePotConfigSaveReqVO createReqVO) {
        return success(productionSinglePotConfigService.createProductionSinglePotConfig(createReqVO));
    }

    @PostMapping("/update")
    @Operation(summary = "更新生产计划单锅参数")
    @PreAuthorize("@ss.hasPermission('pss:production-single-pot-config:update')")
    public CommonResult<Boolean> updateProductionSinglePotConfig(@Valid @RequestBody ProductionSinglePotConfigSaveReqVO updateReqVO) {
        productionSinglePotConfigService.updateProductionSinglePotConfig(updateReqVO);
        return success(true);
    }

    @GetMapping("/delete")
    @Operation(summary = "删除生产计划单锅参数")
    @PreAuthorize("@ss.hasPermission('pss:production-single-pot-config:delete')")
    public CommonResult<Boolean> deleteProductionSinglePotConfig(@RequestParam("id") Integer id) {
        productionSinglePotConfigService.deleteProductionSinglePotConfig(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得生产计划单锅参数")
    @PreAuthorize("@ss.hasPermission('pss:production-single-pot-config:query')")
    public CommonResult<ProductionSinglePotConfigRespVO> getProductionSinglePotConfig(@RequestParam("id") Integer id) {
        ProductionSinglePotConfigRespVO productionSinglePotConfig = productionSinglePotConfigService.getProductionSinglePotConfig(id);
        return success(productionSinglePotConfig);
    }

    @GetMapping("/page")
    @Operation(summary = "获得生产计划单锅参数分页")
    @PreAuthorize("@ss.hasPermission('pss:production-single-pot-config:query')")
    public CommonResult<PageResult<ProductionSinglePotConfigRespVO>> getProductionSinglePotConfigPage(@Valid ProductionSinglePotConfigPageReqVO pageReqVO) {
        PageResult<ProductionSinglePotConfigRespVO> pageResult = productionSinglePotConfigService.getProductionSinglePotConfigPage(pageReqVO);
        return success(pageResult);
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出生产计划单锅参数 Excel")
    @PreAuthorize("@ss.hasPermission('pss:production-single-pot-config:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportProductionSinglePotConfigExcel(@Valid ProductionSinglePotConfigPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<ProductionSinglePotConfigRespVO> list = productionSinglePotConfigService.getProductionSinglePotConfigPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "生产计划单锅参数.xls", "数据", ProductionSinglePotConfigExportVO.class,
                        BeanUtils.toBean(list, ProductionSinglePotConfigExportVO.class));
    }

}