package cn.iocoder.yudao.module.pss.controller.admin.materialdayend.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author Administrator
 */
@Schema(description = "管理后台 - 仓库日盘点记录 Response VO")
@Data
@ExcelIgnoreUnannotated
public class MaterialDayEndRespVO {

    @Schema(description = "盘点分组")
    @ExcelProperty("盘点分组")
    private String groupName;

    @Schema(description = "仓库名称")
    @ExcelProperty("仓库名称")
    private String warehouseName;

    @Schema(description = "仓库编号")
    @ExcelProperty("仓库编号")
    private String warehouseNo;

    @Schema(description = "日盘日期")
    @ExcelProperty("日盘日期")
    private String endDate;

    @Schema(description = "盘点时间")
    @ExcelProperty("盘点时间")
    private String operationTime;

    @Schema(description = "操作员")
    @ExcelProperty("操作员")
    private String operationUser;

    @Schema(description = "操作秤编号")
    @ExcelProperty("操作秤编号")
    private String scaleCode;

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