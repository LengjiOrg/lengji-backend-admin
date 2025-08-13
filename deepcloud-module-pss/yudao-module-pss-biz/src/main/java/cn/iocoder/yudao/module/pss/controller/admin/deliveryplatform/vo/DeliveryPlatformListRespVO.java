package cn.iocoder.yudao.module.pss.controller.admin.deliveryplatform.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;

/**
 * @author cheng
 */
@Schema(description = "管理后台 - 物流车月台时间 Response VO")
@Data
public class DeliveryPlatformListRespVO {

    @Schema(description = "月台时间表主键")
    private Integer id;

    @Schema(description = "晨配车辆到月台时间表")
    private DeliveryPlatformInfoRespVO morningInfoList;

    @Schema(description = "早配车辆到月台时间表")
    private DeliveryPlatformInfoRespVO earlyInfoList;

    @Schema(description = "午配车辆到月台时间表")
    private DeliveryPlatformInfoRespVO noonInfoList;

}
