package cn.iocoder.yudao.module.pss.controller.admin.productsummarydetails;

import cn.hutool.core.collection.CollUtil;
import cn.iocoder.yudao.framework.apilog.core.annotation.ApiAccessLog;
import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.module.pss.controller.admin.productsummary.vo.ProductSummaryRespVO;
import cn.iocoder.yudao.module.pss.controller.admin.productsummarydetails.vo.ProductSummaryDetailsReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.productsummarydetails.vo.ProductSummaryDetailsRespVO;
import cn.iocoder.yudao.module.pss.controller.admin.productsummarydetails.vo.ProductSummaryDetailsSaveReqVO;
import cn.iocoder.yudao.module.pss.dal.dataobject.productsummarydetails.ProductSummaryDetailsDO;
import cn.iocoder.yudao.module.pss.service.productsummary.ProductSummaryService;
import cn.iocoder.yudao.module.pss.service.productsummarydetails.ProductSummaryDetailsService;
import cn.iocoder.yudao.module.pss.utils.CommonUtils;
import cn.iocoder.yudao.module.pss.utils.ExcelExporter;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static cn.iocoder.yudao.framework.apilog.core.enums.OperateTypeEnum.EXPORT;
import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;
import static cn.iocoder.yudao.module.pss.constants.ErrorCodeConstants.DISTRIBUTE_RESULT_EXPORT_FAILED;

/**
 * @author Administrator
 */
@Tag(name = "管理后台 - 成品产量汇总明细")
@RestController
@RequestMapping("/pss/product-summary-details")
@Validated
@Slf4j
public class ProductSummaryDetailsController {

    @Resource
    private ProductSummaryDetailsService productSummaryDetailsService;

    @Resource
    private ProductSummaryService productSummaryService;

    @PostMapping("/create")
    @Operation(summary = "创建成品产量汇总明细")
    @PreAuthorize("@ss.hasPermission('pss:product-summary-details:create')")
    public CommonResult<Integer> createProductSummaryDetails(@Valid @RequestBody ProductSummaryDetailsSaveReqVO createReqVO) {
        return success(productSummaryDetailsService.createProductSummaryDetails(createReqVO));
    }

    @PostMapping("/update")
    @Operation(summary = "更新成品产量汇总明细")
    @PreAuthorize("@ss.hasPermission('pss:product-summary-details:update')")
    public CommonResult<Boolean> updateProductSummaryDetails(@Valid @RequestBody ProductSummaryDetailsSaveReqVO updateReqVO) {
        productSummaryDetailsService.updateProductSummaryDetails(updateReqVO);
        return success(true);
    }

    @GetMapping("/delete")
    @Operation(summary = "删除成品产量汇总明细")
    @PreAuthorize("@ss.hasPermission('pss:product-summary-details:delete')")
    public CommonResult<Boolean> deleteProductSummaryDetails(@RequestParam("id") Integer id) {
        productSummaryDetailsService.deleteProductSummaryDetails(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得成品产量汇总明细")
    @PreAuthorize("@ss.hasPermission('pss:product-summary-details:query')")
    public CommonResult<ProductSummaryDetailsRespVO> getProductSummaryDetails(@RequestParam("id") Integer id) {
        ProductSummaryDetailsDO productSummaryDetails = productSummaryDetailsService.getProductSummaryDetails(id);
        return success(BeanUtils.toBean(productSummaryDetails, ProductSummaryDetailsRespVO.class));
    }

    @GetMapping("/list")
    @Operation(summary = "获得成品产量汇总明细列表")
    @PreAuthorize("@ss.hasPermission('pss:product-summary-details:query')")
    public CommonResult<List<ProductSummaryDetailsRespVO>> getProductSummaryDetailsList(@Valid ProductSummaryDetailsReqVO reqVO) {
        List<ProductSummaryDetailsRespVO> result = productSummaryDetailsService.getProductSummaryDetailsList(reqVO);
        return success(result);
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出成品产量汇总明细 Excel")
    @PreAuthorize("@ss.hasPermission('pss:product-summary-details:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportProductSummaryDetailsExcel(@Valid ProductSummaryDetailsReqVO reqVO, HttpServletResponse response) {
        try {
            log.info("开始导出成品产量汇总明细 Excel，请求参数：{}", reqVO);
            ProductSummaryRespVO productSummary = productSummaryService.getProductSummary(reqVO.getId(), reqVO.getProductCode(), reqVO.getProductName());
            if (CollUtil.isEmpty(productSummary.getDetails())){
                return;
            }
            Map<String, Map<String, Object>> dataMap = new HashMap<>();
            Map<String, Object> dataSheet = new HashMap<>();
            dataSheet.put("productionDate", productSummary.getProductionDate());
            dataSheet.put("rows", CommonUtils.convertToMapListWithSchemaDescription(productSummary.getDetails()));
            dataMap.put("成品产量汇总", dataSheet);

            String templatePath = "/templates/成品产量汇总.xlsx";
            Map<String, Integer> headerRowMap = new HashMap<>();
            headerRowMap.put("成品产量汇总", 2);

            Map<String, Integer> headerRowCountMap = new HashMap<>();
            headerRowCountMap.put("成品产量汇总", 1);

            Map<String, Integer> startRowMap = new HashMap<>();
            startRowMap.put("成品产量汇总", 3);

            Map<String, Integer> startColMap = new HashMap<>();
            startColMap.put("成品产量汇总", 0);

            ExcelExporter.exportExcelWithStartRowAndCol(
                    templatePath,
                    dataMap,
                    headerRowMap,
                    headerRowCountMap,
                    startRowMap,
                    startColMap,
                    "成品产量汇总",
                    "成品产量汇总.xlsx",
                    response
            );
            log.info("成品产量汇总 Excel 导出完成");
        } catch (Exception e) {
            log.error("导出成品产量汇总 Excel 异常", e);
            throw exception(DISTRIBUTE_RESULT_EXPORT_FAILED);
        }
    }

}