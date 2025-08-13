package cn.iocoder.yudao.module.pss.controller.admin.productionrequisitionplan.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;

/**
 * @author Administrator
 */
@Schema(description = "管理后台 - 原材料领用计划 Response VO")
@Data
@ExcelIgnoreUnannotated
public class ProductionRequisitionPlanExportVO {

    @Schema(description = "今日日期")
    @ExcelProperty("今日日期")
    private String curDate;

    @Schema(description = "生产日期")
    @ExcelProperty("生产日期")
    private String productionDate;

    @Schema(description = "领料日期")
    @ExcelProperty("领料日期")
    private String requisitionDate;

    @Schema(description = "整锅凑锅系数")
    @ExcelProperty("整锅凑锅系数")
    private BigDecimal fullPotCoefficient;

    @Schema(description = "半锅凑锅系数")
    @ExcelProperty("半锅凑锅系数")
    private BigDecimal halfPotCoefficient;

    @Schema(description = "放大量凑锅系数")
    @ExcelProperty("放大量凑锅系数")
    private BigDecimal magnificationPotCoefficient;

    @Schema(description = "提交状态")
    @ExcelProperty("提交状态")
    private String stateName;

    @Schema(description = "修改人")
    @ExcelProperty("修改人")
    private String updater;

    @Schema(description = "创建人")
    @ExcelProperty("创建人")
    private String creator;

    @Schema(description = "修改时间")
    @ExcelProperty("修改时间")
    private Date updateTime;

    @Schema(description = "创建时间")
    @ExcelProperty("创建时间")
    private Date createTime;

}