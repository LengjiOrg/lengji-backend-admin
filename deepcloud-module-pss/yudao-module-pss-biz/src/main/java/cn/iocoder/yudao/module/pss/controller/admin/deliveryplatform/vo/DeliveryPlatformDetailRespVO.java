package cn.iocoder.yudao.module.pss.controller.admin.deliveryplatform.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author Administrator
 */
@Schema(description = "管理后台 - 物流车月台时间 Response VO")
@Data
public class DeliveryPlatformDetailRespVO {

    @Schema(description = "门店名称")
    private String storeName;

    @Schema(description = "序号")
    private Integer sort;


}
