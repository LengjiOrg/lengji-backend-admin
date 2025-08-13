package cn.iocoder.yudao.module.pss.controller.admin.deliveryplatform;

import cn.iocoder.yudao.framework.apilog.core.annotation.ApiAccessLog;
import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.excel.core.util.ExcelUtils;
import cn.iocoder.yudao.module.pss.controller.admin.deliveryplatform.vo.DeliveryPlatformExcelRespVO;
import cn.iocoder.yudao.module.pss.controller.admin.deliveryplatform.vo.DeliveryPlatformListRespVO;
import cn.iocoder.yudao.module.pss.controller.admin.deliveryplatform.vo.DeliveryPlatformRespVO;
import cn.iocoder.yudao.module.pss.controller.admin.deliveryplatform.vo.DeliveryPlatformSaveReqVO;
import cn.iocoder.yudao.module.pss.service.deliveryplatform.DeliveryPlatformService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;

import static cn.iocoder.yudao.framework.apilog.core.enums.OperateTypeEnum.EXPORT;
import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

@Tag(name = "管理后台 - 物流车月台时间")
@RestController
@RequestMapping("/pss/delivery-platform")
@Validated
public class DeliveryPlatformController {

    @Resource
    private DeliveryPlatformService deliveryPlatformService;

    @PostMapping("/update")
    @Operation(summary = "更新物流车月台时间")
    @PreAuthorize("@ss.hasPermission('pss:delivery-platform:update')")
    public CommonResult<Boolean> updateDeliveryPlatform(@Valid @RequestBody DeliveryPlatformSaveReqVO updateReqVO) {
        deliveryPlatformService.updateDeliveryPlatform(updateReqVO);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得物流车月台时间表")
    @PreAuthorize("@ss.hasPermission('pss:delivery-platform:query')")
    public CommonResult<DeliveryPlatformListRespVO> getDeliveryPlatform() {
        DeliveryPlatformListRespVO result = deliveryPlatformService.getDeliveryPlatform();
        return success(result);
    }


    @GetMapping("/export-excel")
    @Operation(summary = "导出物流车月台时间 Excel")
    @PreAuthorize("@ss.hasPermission('pss:delivery-platform:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportDeliveryPlatformExcel(HttpServletResponse response) {

        DeliveryPlatformListRespVO result = deliveryPlatformService.getDeliveryPlatform();

        deliveryPlatformService.exprotDeliveryPlatForm(result,  response) ;

    }

}