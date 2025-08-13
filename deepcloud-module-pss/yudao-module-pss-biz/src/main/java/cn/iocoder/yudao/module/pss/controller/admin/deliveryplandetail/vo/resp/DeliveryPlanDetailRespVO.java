package cn.iocoder.yudao.module.pss.controller.admin.deliveryplandetail.vo.resp;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;

@Schema(description = "管理后台 - 配送方案详情 Response VO")
@Data
public class DeliveryPlanDetailRespVO {

    @Schema(description = "制定日期", requiredMode = Schema.RequiredMode.REQUIRED)
    private String customTime;

    @Schema(description = "备注")
    private String notes;

    @Schema(description = "晨配")
    private List<DeliveryPlanDetailInfoRespVO> morningSaveList;

    @Schema(description = "早配")
    private List<DeliveryPlanDetailInfoRespVO> earlySaveList;

    @Schema(description = "午配")
    private List<DeliveryPlanDetailInfoRespVO> noonSaveList;

    @Schema(description = "九点配")
    private List<DeliveryPlanDetailInfoRespVO> nineSaveList;

}