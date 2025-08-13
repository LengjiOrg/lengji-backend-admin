package cn.iocoder.yudao.module.pss.controller.admin.otherrequisitionplan.vo;

import cn.iocoder.yudao.module.pss.controller.admin.weightdetails.vo.WeightDetailsScaleVO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

/**
 * 其他需求计划称重详情 VO
 *
 * @author temol
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class OtherRequisitionScaleVO {
    @Schema(description = "申请单号")
    private String requisitionNo;

    @Schema(description = "申请日期", requiredMode = Schema.RequiredMode.REQUIRED)
    private LocalDate businessDate;

    @Schema(description = "领用类型", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    private String requisitionType;

    @Schema(description = "领用部门", requiredMode = Schema.RequiredMode.REQUIRED)
    private String applicantDepartment;

    @Schema(description = "物料编码", requiredMode = Schema.RequiredMode.REQUIRED)
    private String materialCode;

    @Schema(description = "物料名称", requiredMode = Schema.RequiredMode.REQUIRED)
    private String materialName;

    @Schema(description = "计划领用数量", requiredMode = Schema.RequiredMode.REQUIRED)
    private BigDecimal plannedQty;

    @Schema(description = "计划领用件数", requiredMode = Schema.RequiredMode.REQUIRED)
    private BigDecimal plannedPiecesQty;

    @Schema(description = "已称重明细")
    private List<WeightDetailsScaleVO> weightList;
}
