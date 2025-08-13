package cn.iocoder.yudao.module.pss.controller.admin.productscale;

import cn.iocoder.yudao.framework.apilog.core.annotation.ApiAccessLog;
import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.excel.core.util.ExcelUtils;
import cn.iocoder.yudao.module.pss.controller.admin.productscale.vo.ProductScalePageReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.productscale.vo.ProductScaleRespVO;
import cn.iocoder.yudao.module.pss.service.material.MaterialService;
import cn.iocoder.yudao.module.pss.service.productscale.ProductScaleService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;
import java.util.List;

import static cn.iocoder.yudao.framework.apilog.core.enums.OperateTypeEnum.EXPORT;
import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

/**
 * @author Administrator
 */
@Tag(name = "管理后台 - 成品单个称重")
@RestController
@RequestMapping("/pss/product-scale")
@Validated
public class ProductScaleController {

    @Resource
    private ProductScaleService productScaleService;

    @Resource
    private MaterialService materialService;

    @GetMapping("/delete")
    @Operation(summary = "删除成品单个称重")
    @PreAuthorize("@ss.hasPermission('pss:product-scale:delete')")
    public CommonResult<Boolean> deleteProductScale(@RequestParam("id") Integer id) {
        productScaleService.deleteProductScale(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得成品单个称重")
    @PreAuthorize("@ss.hasPermission('pss:product-scale:query')")
    public CommonResult<ProductScaleRespVO> getProductScale(@RequestParam("id") Integer id, String productCode, String productName) {
        ProductScaleRespVO productScale = productScaleService.getProductScale(id, productCode, productName);
        return success(productScale);
    }

    @GetMapping("/page")
    @Operation(summary = "获得成品单个称重分页")
    @PreAuthorize("@ss.hasPermission('pss:product-scale:query')")
    public CommonResult<PageResult<ProductScaleRespVO>> getProductScalePage(@Valid ProductScalePageReqVO pageReqVO) {
        PageResult<ProductScaleRespVO> pageResult = productScaleService.getProductScalePage(pageReqVO);
        return success(pageResult);
    }

    @GetMapping("/submit")
    @Operation(summary = "提交成品单个称重")
    @PreAuthorize("@ss.hasPermission('pss:product-scale:submit')")
    public CommonResult<Boolean> submitProductScale(@RequestParam("id") Integer id) {
        productScaleService.submitProductScale(id);
        return success(true);
    }

    @GetMapping("/recall")
    @Operation(summary = "撤销成品单个称重")
    @PreAuthorize("@ss.hasPermission('pss:product-scale:recall')")
    public CommonResult<Boolean> recallProductScale(@RequestParam("id") Integer id) {
        productScaleService.recallProductScale(id);
        return success(true);
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出成品单个称重 Excel")
    @PreAuthorize("@ss.hasPermission('pss:product-scale:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportProductScaleExcel(@Valid ProductScalePageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<ProductScaleRespVO> list = productScaleService.getProductScalePage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "成品单个称重.xls", "数据", ProductScaleRespVO.class, list);
    }

}