package cn.iocoder.yudao.module.pss.controller.admin.productsummary;

import cn.iocoder.yudao.framework.apilog.core.annotation.ApiAccessLog;
import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.excel.core.util.ExcelUtils;
import cn.iocoder.yudao.module.pss.controller.admin.productsummary.vo.ProductSummaryPageReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.productsummary.vo.ProductSummaryRespVO;
import cn.iocoder.yudao.module.pss.controller.admin.productsummary.vo.ProductSummarySaveReqVO;
import cn.iocoder.yudao.module.pss.service.productsummary.ProductSummaryService;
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
@Tag(name = "管理后台 - 成品产量汇总")
@RestController
@RequestMapping("/pss/product-summary")
@Validated
public class ProductSummaryController {

    @Resource
    private ProductSummaryService productSummaryService;

    @PostMapping("/create")
    @Operation(summary = "创建成品产量汇总")
    @PreAuthorize("@ss.hasPermission('pss:product-summary:create')")
    public CommonResult<Integer> createProductSummary(@Valid @RequestBody ProductSummarySaveReqVO createReqVO) {
        return success(productSummaryService.createProductSummary(createReqVO));
    }

    @PostMapping("/update")
    @Operation(summary = "更新成品产量汇总")
    @PreAuthorize("@ss.hasPermission('pss:product-summary:update')")
    public CommonResult<Boolean> updateProductSummary(@Valid @RequestBody ProductSummarySaveReqVO updateReqVO) {
        productSummaryService.updateProductSummary(updateReqVO);
        return success(true);
    }

    @GetMapping("/delete")
    @Operation(summary = "删除成品产量汇总")
    @PreAuthorize("@ss.hasPermission('pss:product-summary:delete')")
    public CommonResult<Boolean> deleteProductSummary(@RequestParam("id") Integer id) {
        productSummaryService.deleteProductSummary(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得成品产量汇总")
    @PreAuthorize("@ss.hasPermission('pss:product-summary:query')")
    public CommonResult<ProductSummaryRespVO> getProductSummary(@RequestParam("id") Integer id, String productCode, String productName) {
        ProductSummaryRespVO productSummary = productSummaryService.getProductSummary(id, productCode, productName);
        return success(productSummary);
    }

    @GetMapping("/page")
    @Operation(summary = "获得成品产量汇总分页")
    @PreAuthorize("@ss.hasPermission('pss:product-summary:query')")
    public CommonResult<PageResult<ProductSummaryRespVO>> getProductSummaryPage(@Valid ProductSummaryPageReqVO pageReqVO) {
        PageResult<ProductSummaryRespVO> pageResult = productSummaryService.getProductSummaryPage(pageReqVO);
        return success(pageResult);
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出成品产量汇总 Excel")
    @PreAuthorize("@ss.hasPermission('pss:product-summary:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportProductSummaryExcel(@Valid ProductSummaryPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<ProductSummaryRespVO> list = productSummaryService.getProductSummaryPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "成品产量汇总.xls", "数据", ProductSummaryRespVO.class, list);
    }

}