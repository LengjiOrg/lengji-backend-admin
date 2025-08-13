package cn.iocoder.yudao.module.pss.controller.admin.deliveryplandetail.vo.req;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

import java.util.List;


/**
 * @author cheng
 */
@Schema(description = "管理后台 - 批量创建/更新配送线路方案 Request VO")
@Data
public class DelieryPlanDetailSaveListReqVO {

    @Schema(description = "配送计划主键")
    private Integer deliveryPlanId;

    @Schema(description = "制定日期", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "制定日期不能为空")
    private String customTime;

    @Schema(description = "备注")
    private String notes;

    @Schema(description = "晨配")
    private List<DeliveryPlanDetailSaveReqVO> morningSaveList;

    @Schema(description = "早配")
    private List<DeliveryPlanDetailSaveReqVO> earlySaveList;

    @Schema(description = "午配")
    private List<DeliveryPlanDetailSaveReqVO> noonSaveList;

    @Schema(description = "九点配")
    private List<DeliveryPlanDetailSaveReqVO> nineSaveList;

}
