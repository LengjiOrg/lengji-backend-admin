package cn.iocoder.yudao.module.pss.controller.admin.deliveryproofdocument;

import cn.iocoder.yudao.framework.apilog.core.annotation.ApiAccessLog;
import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.excel.core.util.ExcelUtils;
import cn.iocoder.yudao.module.pss.controller.admin.deliveryproofdocument.vo.DeliveryProofDocumentExportVO;
import cn.iocoder.yudao.module.pss.controller.admin.deliveryproofdocument.vo.DeliveryProofDocumentPageReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.deliveryproofdocument.vo.DeliveryProofDocumentRespVO;
import cn.iocoder.yudao.module.pss.controller.admin.deliveryproofdocument.vo.DeliveryProofDocumentSaveReqVO;
import cn.iocoder.yudao.module.pss.service.deliveryproofdocument.DeliveryProofDocumentService;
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
@Tag(name = "管理后台 - 到货单证件信息")
@RestController
@RequestMapping("/pss/delivery-proof-document")
@Validated
public class DeliveryProofDocumentController {

    @Resource
    private DeliveryProofDocumentService deliveryProofDocumentService;

    @PostMapping("/create")
    @Operation(summary = "创建到货单证件信息")
    @PreAuthorize("@ss.hasPermission('pss:delivery-proof-document:create')")
    public CommonResult<Integer> createDeliveryProofDocument(@Valid @RequestBody DeliveryProofDocumentSaveReqVO createReqVO) {
        return success(deliveryProofDocumentService.createDeliveryProofDocument(createReqVO));
    }

    @PostMapping("submit")
    @Operation(summary = "提交到货单证件信息")
    @PreAuthorize("@ss.hasPermission('pss:delivery-proof-document:submit')")
    public CommonResult<Boolean> submit(@RequestParam("id") Integer id) {
        deliveryProofDocumentService.submit(id);
        return success(true);
    }

    @PutMapping("/update")
    @Operation(summary = "更新到货单证件信息")
    @PreAuthorize("@ss.hasPermission('pss:delivery-proof-document:update')")
    public CommonResult<Boolean> updateDeliveryProofDocument(@Valid @RequestBody DeliveryProofDocumentSaveReqVO updateReqVO) {
        deliveryProofDocumentService.updateDeliveryProofDocument(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除到货单证件信息")
    @PreAuthorize("@ss.hasPermission('pss:delivery-proof-document:delete')")
    public CommonResult<Boolean> deleteDeliveryProofDocument(@RequestParam("id") Integer id) {
        deliveryProofDocumentService.deleteDeliveryProofDocument(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得到货单证件信息")
    @PreAuthorize("@ss.hasPermission('pss:delivery-proof-document:get')")
    public CommonResult<DeliveryProofDocumentRespVO> getDeliveryProofDocument(@RequestParam("id") Integer id) {
        DeliveryProofDocumentRespVO deliveryProofDocument = deliveryProofDocumentService.getDeliveryProofDocument(id);
        return success(deliveryProofDocument);
    }

    @GetMapping("/page")
    @Operation(summary = "获得到货单证件信息分页")
    @PreAuthorize("@ss.hasPermission('pss:delivery-proof-document:page')")
    public CommonResult<PageResult<DeliveryProofDocumentRespVO>> getDeliveryProofDocumentPage(@Valid DeliveryProofDocumentPageReqVO pageReqVO) {
        PageResult<DeliveryProofDocumentRespVO> pageResult = deliveryProofDocumentService.selectPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, DeliveryProofDocumentRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出到货单证件信息 Excel")
    @PreAuthorize("@ss.hasPermission('pss:delivery-proof-document:export-excel')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportDeliveryProofDocumentExcel(@Valid DeliveryProofDocumentPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        List<DeliveryProofDocumentRespVO> list = deliveryProofDocumentService.selectWithoutPage(pageReqVO);
        // 导出 Excel
        ExcelUtils.write(response, "到货单证件信息.xls", "数据", DeliveryProofDocumentExportVO.class,
                        BeanUtils.toBean(list, DeliveryProofDocumentExportVO.class));
    }

}