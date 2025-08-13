package cn.iocoder.yudao.module.pss.controller.admin.otherrequisitionplan.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author Administrator
 */
@Schema(description = "管理后台 - 出库申请 Response VO")
@Data
public class OtherRequisitionPlanExportVO {

    @Schema(description = "出库申请单号")
    @ExcelProperty("出库申请单号")
    private String requisitionNo;

    @Schema(description = "计划出库日期")
    @ExcelProperty("计划出库日期")
    private String businessDate;

    @Schema(description = "出库类型")
    @ExcelProperty("出库类型")
    private String requisitionTypeName;

    @Schema(description = "申请部门")
    @ExcelProperty("申请部门")
    private String applicantDepartmentName;

    @Schema(description = "单据状态")
    @ExcelProperty("单据状态")
    private String stateName;

    @Schema(description = "备注")
    @ExcelProperty("备注")
    private String memo;

    @Schema(description = "创建人")
    @ExcelProperty("创建人")
    private String creator;

    @Schema(description = "创建时间")
    @ExcelProperty("创建时间")
    private String createTime;

    @Schema(description = "修改人")
    @ExcelProperty("修改人")
    private String updater;

    @Schema(description = "修改时间")
    @ExcelProperty("修改时间")
    private String updateTime;

}