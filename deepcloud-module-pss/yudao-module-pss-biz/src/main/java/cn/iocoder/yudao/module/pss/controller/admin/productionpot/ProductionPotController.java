package cn.iocoder.yudao.module.pss.controller.admin.productionpot;

import cn.iocoder.yudao.framework.apilog.core.annotation.ApiAccessLog;
import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.excel.core.util.ExcelUtils;
import cn.iocoder.yudao.module.pss.controller.admin.productionpot.vo.ProductionPotExportVO;
import cn.iocoder.yudao.module.pss.controller.admin.productionpot.vo.ProductionPotPageReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.productionpot.vo.ProductionPotRespVO;
import cn.iocoder.yudao.module.pss.controller.admin.productionpot.vo.ProductionPotSaveReqVO;
import cn.iocoder.yudao.module.pss.service.productionpot.ProductionPotService;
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
@Tag(name = "管理后台 - 生产计划凑锅")
@RestController
@RequestMapping("/pss/production-pot")
@Validated
public class ProductionPotController {

    @Resource
    private ProductionPotService productionPotService;

    @PostMapping("/create")
    @Operation(summary = "创建生产计划凑锅")
    @PreAuthorize("@ss.hasPermission('pss:production-pot:create')")
    public CommonResult<Integer> createProductionPot(@Valid @RequestBody ProductionPotSaveReqVO createReqVO) {
        return success(productionPotService.createProductionPot(createReqVO));
    }

    @PostMapping("/update")
    @Operation(summary = "更新生产计划凑锅")
    @PreAuthorize("@ss.hasPermission('pss:production-pot:update')")
    public CommonResult<Boolean> updateProductionPot(@Valid @RequestBody ProductionPotSaveReqVO updateReqVO) {
        productionPotService.updateProductionPot(updateReqVO);
        return success(true);
    }

    @GetMapping("/delete")
    @Operation(summary = "删除生产计划凑锅")
    @PreAuthorize("@ss.hasPermission('pss:production-pot:delete')")
    public CommonResult<Boolean> deleteProductionPot(@RequestParam("id") Integer id) {
        productionPotService.deleteProductionPot(id);
        return success(true);
    }

    @GetMapping("/submit")
    @Operation(summary = "提交生产计划凑锅")
    @PreAuthorize("@ss.hasPermission('pss:production-pot:submit')")
    public CommonResult<Boolean> submitProductionPot(@RequestParam("id") Integer id) {
        productionPotService.submitProductionPot(id);
        return success(true);
    }

    @GetMapping("/recall")
    @Operation(summary = "撤销生产计划凑锅")
    @PreAuthorize("@ss.hasPermission('pss:production-pot:recall')")
    public CommonResult<Boolean> recallProductionPot(@RequestParam("id") Integer id) {
        productionPotService.recallProductionPot(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得生产计划凑锅")
    @PreAuthorize("@ss.hasPermission('pss:production-pot:query')")
    public CommonResult<ProductionPotRespVO> getProductionPot(@RequestParam("id") Integer id) {
        ProductionPotRespVO productionPot = productionPotService.getProductionPot(id);
        return success(productionPot);
    }

    @GetMapping("/page")
    @Operation(summary = "获得生产计划凑锅分页")
    @PreAuthorize("@ss.hasPermission('pss:production-pot:query')")
    public CommonResult<PageResult<ProductionPotRespVO>> getProductionPotPage(@Valid ProductionPotPageReqVO pageReqVO) {
        PageResult<ProductionPotRespVO> pageResult = productionPotService.getProductionPotPage(pageReqVO);
        return success(pageResult);
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出生产计划凑锅 Excel")
    @PreAuthorize("@ss.hasPermission('pss:production-pot:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportProductionPotExcel(@Valid ProductionPotPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<ProductionPotRespVO> list = productionPotService.getProductionPotPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "生产计划凑锅.xls", "数据", ProductionPotExportVO.class,
                        BeanUtils.toBean(list, ProductionPotExportVO.class));
    }

}