package cn.iocoder.yudao.module.pss.controller.admin.otherrequisitionplan.vo;

import cn.iocoder.yudao.module.pss.controller.admin.otherrequisitionplandetail.vo.OtherRequisitionPlanDetailSaveReqVO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;

/**
 * @author Administrator
 */
@Schema(description = "管理后台 - 出库申请新增/修改 Request VO")
@Data
public class OtherRequisitionPlanSaveReqVO {

    @Schema(description = "Id")
    private Integer id;

    @Schema(description = "出库申请单号")
    private String requisitionNo;

    @Schema(description = "计划出库日期")
    private String businessDate;

    @Schema(description = "申请部门")
    private String applicantDepartment;

    @Schema(description = "出库类型")
    private String requisitionType;

    @Schema(description = "备注")
    private String memo;

    @Schema(description = "单据状态")
    private String state;

    @Schema(description = "申请详细信息")
    private List<OtherRequisitionPlanDetailSaveReqVO> detailsList;

}