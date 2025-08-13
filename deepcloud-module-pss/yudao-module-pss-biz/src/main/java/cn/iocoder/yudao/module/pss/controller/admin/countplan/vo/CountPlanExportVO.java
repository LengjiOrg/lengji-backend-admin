package cn.iocoder.yudao.module.pss.controller.admin.countplan.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author Administrator
 */
@Schema(description = "管理后台 - 盘点计划 Response VO")
@Data
public class CountPlanExportVO {

    @Schema(description = "工单编号")
    @ExcelProperty("工单编号")
    private String planNo;

    @Schema(description = "盘点日期")
    @ExcelProperty("盘点日期")
    private String planDate;

    @Schema(description = "盘点仓库")
    @ExcelProperty("盘点仓库")
    private String warehouseNames;

    @Schema(description = "启动盘点时间")
    @ExcelProperty("启动盘点时间")
    private String countStartTime;

    @Schema(description = "盘点状态")
    @ExcelProperty("盘点状态")
    private String stateName;

    @Schema(description = "审核状态")
    @ExcelProperty("审核状态")
    private String auditStatusName;

    @Schema(description = "备注")
    @ExcelProperty("备注")
    private String description;

    @Schema(description = "修改人")
    @ExcelProperty("修改人")
    private String updater;

    @Schema(description = "创建人")
    @ExcelProperty("创建人")
    private String creator;

    @Schema(description = "修改时间")
    @ExcelProperty("修改时间")
    private String updateTime;

    @Schema(description = "创建时间")
    @ExcelProperty("创建时间")
    private String createTime;

}