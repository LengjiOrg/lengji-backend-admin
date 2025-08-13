package cn.iocoder.yudao.module.pss.controller.admin.productscaledetails;

import cn.hutool.core.collection.CollUtil;
import cn.iocoder.yudao.framework.apilog.core.annotation.ApiAccessLog;
import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.module.pss.controller.admin.productinfo.vo.ProductRespVO;
import cn.iocoder.yudao.module.pss.controller.admin.productscale.vo.ProductScaleRespVO;
import cn.iocoder.yudao.module.pss.controller.admin.productscaledetails.vo.ProductScaleDetailsReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.productscaledetails.vo.ProductScaleDetailsRespVO;
import cn.iocoder.yudao.module.pss.controller.admin.productscaledetails.vo.ProductScaleDetailsSaveReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.productscaledetails.vo.ProductScaleReqVO;
import cn.iocoder.yudao.module.pss.service.productscale.ProductScaleService;
import cn.iocoder.yudao.module.pss.service.productscaledetails.ProductScaleDetailsService;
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
import static cn.iocoder.yudao.framework.apilog.core.enums.OperateTypeEnum.GET;
import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;
import static cn.iocoder.yudao.module.pss.constants.ErrorCodeConstants.DISTRIBUTE_RESULT_EXPORT_FAILED;

/**
 * @author Administrator
 */
@Tag(name = "管理后台 - 成品单个称重明细")
@RestController
@RequestMapping("/pss/product-scale-details")
@Validated
@Slf4j
public class ProductScaleDetailsController {

    @Resource
    private ProductScaleDetailsService productScaleDetailsService;

    @Resource
    private ProductScaleService productScaleService;

    @PostMapping("/update")
    @Operation(summary = "更新成品单个称重明细")
    @PreAuthorize("@ss.hasPermission('pss:product-scale-details:update')")
    public CommonResult<Boolean> updateProductScaleDetails(@Valid @RequestBody ProductScaleDetailsSaveReqVO updateReqVO) {
        productScaleDetailsService.updateProductScaleDetails(updateReqVO);
        return success(true);
    }

    @GetMapping("/list")
    @Operation(summary = "获得成品单个称重明细列表")
    @PreAuthorize("@ss.hasPermission('pss:product-scale-details:query')")
    public CommonResult<List<ProductScaleDetailsRespVO>> getProductScaleDetailsList(@Valid ProductScaleDetailsReqVO reqVO) {
        List<ProductScaleDetailsRespVO> pageResult = productScaleDetailsService.getProductScaleDetailsList(reqVO);
        return success(pageResult);
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出成品单个称重明细 Excel")
    @PreAuthorize("@ss.hasPermission('pss:product-scale-details:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportProductScaleDetailsExcel(@Valid ProductScaleDetailsReqVO reqVO, HttpServletResponse response) {
        try {
            log.info("开始导出成品单个称重明细 Excel，请求参数：{}", reqVO);
            ProductScaleRespVO productScale = productScaleService.getProductScale(reqVO.getId(), reqVO.getProductCode(), reqVO.getProductName());
            if (CollUtil.isEmpty(productScale.getDetails())){
                return;
            }
            Map<String, Map<String, Object>> dataMap = new HashMap<>();
            Map<String, Object> dataSheet = new HashMap<>();
            dataSheet.put("scaleDate", productScale.getScaleDate());
            dataSheet.put("rows", CommonUtils.convertToMapListWithSchemaDescription(productScale.getDetails()));
            dataMap.put("成品单个称重", dataSheet);

            String templatePath = "/templates/成品单个称重.xlsx";
            Map<String, Integer> headerRowMap = new HashMap<>();
            headerRowMap.put("成品单个称重", 2);

            Map<String, Integer> headerRowCountMap = new HashMap<>();
            headerRowCountMap.put("成品单个称重", 1);

            Map<String, Integer> startRowMap = new HashMap<>();
            startRowMap.put("成品单个称重", 3);

            Map<String, Integer> startColMap = new HashMap<>();
            startColMap.put("成品单个称重", 0);

            ExcelExporter.exportExcelWithStartRowAndCol(
                    templatePath,
                    dataMap,
                    headerRowMap,
                    headerRowCountMap,
                    startRowMap,
                    startColMap,
                    "成品单个称重",
                    "成品单个称重.xlsx",
                    response
            );
            log.info("成品单个称重 Excel 导出完成");
        } catch (Exception e) {
            log.error("导出成品单个称重 Excel 异常", e);
            throw exception(DISTRIBUTE_RESULT_EXPORT_FAILED);
        }
    }

    @GetMapping("/queryScaleProductList")
    @Operation(summary = "查询成品单个称重商品列表")
    @PreAuthorize("@ss.hasRole('scale')")
    @ApiAccessLog(operateType = GET)
    public CommonResult<List<ProductRespVO>> queryScaleProductList() {
        List<ProductRespVO> result = productScaleDetailsService.queryScaleProductList();
        return success(result);
    }

    @PostMapping("/submitScaleResult")
    @Operation(summary = "提交成品单个称重结果")
    @PreAuthorize("@ss.hasRole('scale')")
    @ApiAccessLog(operateType = GET)
    public CommonResult<Boolean> submitScaleResult(@Valid @RequestBody ProductScaleReqVO reqVO) {
        productScaleDetailsService.submitScaleResult(reqVO);
        return success(true);
    }

}