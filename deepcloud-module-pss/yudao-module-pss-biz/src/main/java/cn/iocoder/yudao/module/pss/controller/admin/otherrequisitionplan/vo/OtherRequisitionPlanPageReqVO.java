package cn.iocoder.yudao.module.pss.controller.admin.otherrequisitionplan.vo;

import cn.iocoder.yudao.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * @author Administrator
 */
@Schema(description = "管理后台 - 出库申请分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class OtherRequisitionPlanPageReqVO extends PageParam {

    @Schema
    private Integer id;

    @Schema(description = "出库申请单号")
    private String requisitionNo;

    @Schema(description = "计划出库日期起")
    private String businessDateStart;

    @Schema(description = "计划出库日期止")
    private String businessDateEnd;

    @Schema(description = "出库类型")
    private String requisitionType;

    @Schema(description = "申请部门")
    private String applicantDepartment;

    @Schema(description = "单据状态")
    private String state;

}