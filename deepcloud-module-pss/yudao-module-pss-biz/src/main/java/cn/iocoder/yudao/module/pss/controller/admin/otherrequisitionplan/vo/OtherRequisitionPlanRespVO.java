package cn.iocoder.yudao.module.pss.controller.admin.otherrequisitionplan.vo;

import cn.iocoder.yudao.module.pss.controller.admin.inboundoutboundrecord.vo.InboundOutboundRecordRespVO;
import cn.iocoder.yudao.module.pss.controller.admin.otherrequisitionplandetail.vo.OtherRequisitionPlanDetailRespVO;
import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;

/**
 * @author Administrator
 */
@Schema(description = "管理后台 - 出库申请 Response VO")
@Data
@ExcelIgnoreUnannotated
public class OtherRequisitionPlanRespVO {

    @Schema(description = "Id")
    private Integer id;

    @Schema(description = "出库申请单号")
    private String requisitionNo;

    @Schema(description = "计划出库日期")
    private String businessDate;

    @Schema(description = "出库类型")
    private String requisitionType;

    @Schema(description = "出库类型")
    private String requisitionTypeName;

    @Schema(description = "申请部门")
    private String applicantDepartment;

    @Schema(description = "申请部门")
    private String applicantDepartmentName;

    @Schema(description = "单据状态")
    private String state;

    @Schema(description = "单据状态")
    private String stateName;

    @Schema(description = "备注")
    private String memo;

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "创建时间")
    private String createTime;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改时间")
    private String updateTime;

    @Schema(description = "出库申请详情")
    private List<OtherRequisitionPlanDetailRespVO> detailsList;

    @Schema(description = "出入库记录")
    private List<InboundOutboundRecordRespVO> recordsList;

}