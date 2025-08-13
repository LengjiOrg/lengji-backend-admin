package cn.iocoder.yudao.module.pss.controller.admin.productionpotdetails;

import cn.hutool.core.collection.CollUtil;
import cn.iocoder.yudao.framework.apilog.core.annotation.ApiAccessLog;
import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.module.pss.controller.admin.productionpotdetails.vo.ProductionPotDetailsRefreshVO;
import cn.iocoder.yudao.module.pss.controller.admin.productionpotdetails.vo.ProductionPotDetailsReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.productionpotdetails.vo.ProductionPotDetailsRespVO;
import cn.iocoder.yudao.module.pss.controller.admin.productionpotdetails.vo.ProductionPotDetailsSaveReqVO;
import cn.iocoder.yudao.module.pss.service.productionpotdetails.ProductionPotDetailsService;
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

import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static cn.iocoder.yudao.framework.apilog.core.enums.OperateTypeEnum.EXPORT;
import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

/**
 * @author Administrator
 */
@Tag(name = "管理后台 - 生产计划凑锅详情")
@RestController
@RequestMapping("/pss/production-pot-details")
@Validated
@Slf4j
public class ProductionPotDetailsController {

    @Resource
    private ProductionPotDetailsService productionPotDetailsService;

    @PostMapping("/create")
    @Operation(summary = "创建生产计划凑锅详情")
    @PreAuthorize("@ss.hasPermission('pss:production-pot-details:create')")
    public CommonResult<Integer> createProductionPotDetails(@Valid @RequestBody ProductionPotDetailsSaveReqVO createReqVO) {
        return success(productionPotDetailsService.createProductionPotDetails(createReqVO));
    }

    @PostMapping("/update")
    @Operation(summary = "更新生产计划凑锅详情")
    @PreAuthorize("@ss.hasPermission('pss:production-pot-details:update')")
    public CommonResult<Boolean> updateProductionPotDetails(@Valid @RequestBody ProductionPotDetailsSaveReqVO updateReqVO) {
        productionPotDetailsService.updateProductionPotDetails(updateReqVO);
        return success(true);
    }

    @GetMapping("/delete")
    @Operation(summary = "删除生产计划凑锅详情")
    @PreAuthorize("@ss.hasPermission('pss:production-pot-details:delete')")
    public CommonResult<Boolean> deleteProductionPotDetails(@RequestParam("id") Integer id) {
        productionPotDetailsService.deleteProductionPotDetails(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得生产计划凑锅详情")
    @PreAuthorize("@ss.hasPermission('pss:production-pot-details:query')")
    public CommonResult<ProductionPotDetailsRespVO> getProductionPotDetails(@RequestParam("id") Integer id) {
        ProductionPotDetailsRespVO productionPotDetails = productionPotDetailsService.getProductionPotDetails(id);
        return success(productionPotDetails);
    }

    @GetMapping("/list")
    @Operation(summary = "获得生产计划凑锅详情列表")
    @PreAuthorize("@ss.hasPermission('pss:production-pot-details:query')")
    public CommonResult<List<ProductionPotDetailsRespVO>> getProductionPotDetailsList(@Valid ProductionPotDetailsReqVO reqVO) {
        List<ProductionPotDetailsRespVO> result = productionPotDetailsService.getProductionPotDetailsList(reqVO);
        return success(result);
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出生产计划凑锅详情 Excel")
    @PreAuthorize("@ss.hasPermission('pss:production-pot-details:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportProductionPotDetailsExcel(@Valid ProductionPotDetailsReqVO reqVO, HttpServletResponse response){
        try {
            log.info("开始导出生产计划凑锅详情 Excel，请求参数：{}", reqVO);

            List<ProductionPotDetailsRespVO> list = productionPotDetailsService.getProductionPotDetailsList(reqVO);

            if (CollUtil.isEmpty(list)) {
                return;
            }

            Map<String, Map<String, Object>> dataMap = new HashMap<>();
            Map<String, Object> dataSheet = new HashMap<>();
            dataSheet.put("rows", CommonUtils.convertToMapListWithSchemaDescription(list));
            dataMap.put("数据", dataSheet);

            String templatePath = "/templates/凑锅计划明细.xlsx";
            String sheetName = "数据";
            Map<String, Integer> headerRowMap = Map.of(sheetName, 0);
            Map<String, Integer> headerRowCountMap = Map.of(sheetName, 2);
            Map<String, Integer> startRowMap = Map.of(sheetName, 2);
            Map<String, Integer> startColMap = Map.of(sheetName, 0);

            ExcelExporter.exportExcelWithDynamicHeaderStartRowAndCol(
                    templatePath,
                    dataMap,
                    headerRowMap,
                    headerRowCountMap,
                    startRowMap,
                    startColMap,
                    "凑锅计划明细.xlsx",
                    response
            );

            log.info("生产计划凑锅详情 Excel 导出完成");

        } catch (Exception e) {
            log.error("导出生产计划凑锅详情 Excel 异常", e);
            try {
                response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "导出失败，请稍后再试");
            } catch (IOException ex) {
                log.error("发送错误响应失败", ex);
            }
        }
    }

    @GetMapping("/refreshConfig")
    @Operation(summary = "刷新参数")
    @PreAuthorize("@ss.hasPermission('pss:production-pot-details:refreshConfig')")
    public CommonResult<List<ProductionPotDetailsRefreshVO>> refreshConfig(ProductionPotDetailsRefreshVO reqVO) {
        List<ProductionPotDetailsRefreshVO> result = productionPotDetailsService.refreshConfig(reqVO);
        return success(result);
    }

}