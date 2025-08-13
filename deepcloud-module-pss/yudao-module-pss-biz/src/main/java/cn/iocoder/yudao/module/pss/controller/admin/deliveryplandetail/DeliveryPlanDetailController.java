package cn.iocoder.yudao.module.pss.controller.admin.deliveryplandetail;

import cn.iocoder.yudao.framework.apilog.core.annotation.ApiAccessLog;
import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.excel.core.util.ExcelUtils;
import cn.iocoder.yudao.module.pss.controller.admin.deliveryplandetail.vo.req.DelieryPlanDetailSaveListReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.deliveryplandetail.vo.req.DeliveryPlanDetailPageReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.deliveryplandetail.vo.resp.DeliveryPlanDetailInfoRespVO;
import cn.iocoder.yudao.module.pss.controller.admin.deliveryplandetail.vo.resp.DeliveryPlanDetailRespVO;
import cn.iocoder.yudao.module.pss.service.deliveryplandetail.DeliveryPlanDetailService;
import cn.iocoder.yudao.module.pss.utils.ExcelExporter;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.List;

import static cn.iocoder.yudao.framework.apilog.core.enums.OperateTypeEnum.EXPORT;
import static cn.iocoder.yudao.framework.apilog.core.enums.OperateTypeEnum.IMPORT;
import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

/**
 * @author cheng
 */
@Tag(name = "管理后台 - 配送方案详情")
@RestController
@RequestMapping("/pss/delivery-plan-detail")
@Validated
public class DeliveryPlanDetailController {

    @Resource
    private DeliveryPlanDetailService deliveryPlanDetailService;


    @PostMapping("/createOrUpdate")
    @Operation(summary = "批量创建更新配送方案详情")
    @PreAuthorize("@ss.hasPermission('pss:delivery-plan-detail:create')")
    public CommonResult<Integer> createOrUpdateDeliveryPlanDetail(@Valid @RequestBody DelieryPlanDetailSaveListReqVO createReqVO) {
        return success(deliveryPlanDetailService.createDeliveryPlanDetail(createReqVO));
    }

    @GetMapping("/page")
    @Operation(summary = "获得配送方案详情分页")
    @PreAuthorize("@ss.hasPermission('pss:delivery-plan-detail:query')")
    public CommonResult<DeliveryPlanDetailRespVO> getDeliveryPlanDetailPage(@Valid DeliveryPlanDetailPageReqVO pageReqVO) {
        // 配送方案无需分页
        DeliveryPlanDetailRespVO deliveryPlanDetailPage = deliveryPlanDetailService.getDeliveryPlanDetailPage(pageReqVO);
        return success(deliveryPlanDetailPage);
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出配送方案详情 Excel")
    @PreAuthorize("@ss.hasPermission('pss:delivery-plan-detail:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportDeliveryPlanDetailExcel(@Valid DeliveryPlanDetailPageReqVO pageReqVO, HttpServletResponse response) {
        DeliveryPlanDetailRespVO deliveryPlanDetailPage = deliveryPlanDetailService.getDeliveryPlanDetailPage(pageReqVO);
        LinkedHashMap<String, List<DeliveryPlanDetailInfoRespVO>> result = deliveryPlanDetailService.transDeliveryListToMap(deliveryPlanDetailPage);
        ExcelUtils.multipleWrite(response, "配送方案模板.xls", DeliveryPlanDetailInfoRespVO.class,
                result);
    }

    @GetMapping("/temp-export-excel")
    @Operation(summary = "模板导出配送方案详情 Excel")
    @PreAuthorize("@ss.hasPermission('pss:delivery-plan-detail:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void tempExportDeliveryPlanDetailExcel(HttpServletResponse response) throws IOException {
        // 模板文件路径
        String templatePath = "/templates/线路方案模板.xlsx";
        ExcelExporter.exportExcelTemplate(templatePath, "线路方案模板.xlsx", response);
    }

    @PostMapping("/import-excel")
    @Operation(summary = "导入配送方案详情 Excel")
    @PreAuthorize("@ss.hasPermission('pss:delivery-plan-detail:export')")
    @ApiAccessLog(operateType = IMPORT)
    public CommonResult<DeliveryPlanDetailRespVO> importDeliveryPlanDetailExcel(@RequestParam("file") MultipartFile file) {
        DeliveryPlanDetailRespVO deliveryPlanDetailResp = deliveryPlanDetailService.importDeliveryPlanDetailExcel(file);
        return success(deliveryPlanDetailResp);
    }


}