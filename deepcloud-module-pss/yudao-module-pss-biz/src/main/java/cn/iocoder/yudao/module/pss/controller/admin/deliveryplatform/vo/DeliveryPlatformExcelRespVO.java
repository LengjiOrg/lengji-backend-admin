package cn.iocoder.yudao.module.pss.controller.admin.deliveryplatform.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;

/**
 *
 */
@Schema(description = "管理后台 - 物流车月台时间 Response VO")
@Data
public class DeliveryPlatformExcelRespVO {

    @Schema(description = "晨配车辆到月台时间表")
    private List<DeliveryPlatformRespVO> morningInfoList;

    @Schema(description = "早配车辆到月台时间表")
    private List<DeliveryPlatformRespVO> earlyInfoList;

    @Schema(description = "午配车辆到月台时间表")
    private List<DeliveryPlatformRespVO> noonInfoList;
}
