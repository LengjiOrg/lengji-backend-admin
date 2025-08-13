package cn.iocoder.yudao.module.pss.controller.admin.productinfo;

import cn.iocoder.yudao.framework.apilog.core.annotation.ApiAccessLog;
import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.excel.core.util.ExcelUtils;
import cn.iocoder.yudao.module.pss.controller.admin.productinfo.vo.ProductInfoGetRespVO;
import cn.iocoder.yudao.module.pss.controller.admin.productinfo.vo.ProductInfoPageReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.productinfo.vo.ProductInfoRespVO;
import cn.iocoder.yudao.module.pss.controller.admin.productinfo.vo.ProductInfoSaveReqVO;
import cn.iocoder.yudao.module.pss.service.productinfo.ProductInfoService;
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
import java.util.List;

import static cn.iocoder.yudao.framework.apilog.core.enums.OperateTypeEnum.EXPORT;
import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

/**
 * @author cheng
 */
@Tag(name = "管理后台 - 商品信息")
@RestController
@RequestMapping("/pss/product-info")
@Validated
public class ProductInfoController {

    @Resource
    private ProductInfoService productInfoService;

    @PostMapping("/create")
    @Operation(summary = "创建商品信息")
    @PreAuthorize("@ss.hasPermission('pss:product-info:create')")
    public CommonResult<Long> createProductInfo(@Valid @RequestBody ProductInfoSaveReqVO createReqVO) {
        return success(productInfoService.createProductInfo(createReqVO));
    }

    @PostMapping("/update")
    @Operation(summary = "更新商品信息")
    @PreAuthorize("@ss.hasPermission('pss:product-info:update')")
    public CommonResult<Boolean> updateProductInfo(@Valid @RequestBody ProductInfoSaveReqVO updateReqVO) {
        productInfoService.updateProductInfo(updateReqVO);
        return success(true);
    }

    @GetMapping("/delete")
    @Operation(summary = "删除商品信息")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('pss:product-info:delete')")
    public CommonResult<Boolean> deleteProductInfo(@RequestParam("id") Long id) {
        productInfoService.deleteProductInfo(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得商品信息")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('pss:product-info:query')")
    public CommonResult<ProductInfoGetRespVO> getProductInfo(@RequestParam("id") Long id) {
        return success(productInfoService.getProductInfo(id));
    }

    @GetMapping("/page")
    @Operation(summary = "获得商品信息分页")
    @PreAuthorize("@ss.hasPermission('pss:product-info:query')")
    public CommonResult<PageResult<ProductInfoRespVO>> getProductInfoPage(@Valid ProductInfoPageReqVO pageReqVO) {
        PageResult<ProductInfoRespVO> pageResult = productInfoService.getProductInfoPage(pageReqVO);
        return success(pageResult);
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出商品信息 Excel")
    @PreAuthorize("@ss.hasPermission('pss:product-info:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportProductInfoExcel(@Valid ProductInfoPageReqVO pageReqVO,
                                       HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<ProductInfoRespVO> list = productInfoService.getProductInfoPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "商品信息.xls", "数据", ProductInfoRespVO.class,
                list);
    }

}