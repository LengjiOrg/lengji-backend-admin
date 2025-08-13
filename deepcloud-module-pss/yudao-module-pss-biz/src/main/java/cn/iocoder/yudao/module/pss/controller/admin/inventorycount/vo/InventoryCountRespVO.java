package cn.iocoder.yudao.module.pss.controller.admin.inventorycount.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author Administrator
 */
@Schema(description = "管理后台 - 仓库盘点任务 Response VO")
@Data
@ExcelIgnoreUnannotated
public class InventoryCountRespVO {

    @Schema(description = "id", requiredMode = Schema.RequiredMode.REQUIRED, example = "11646")
    @ExcelProperty("id")
    private Long id;

    @Schema(description = "任务编号")
    @ExcelProperty("任务编号")
    private String taskNo;

    @Schema(description = "计划单号", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("计划单号")
    private String planNo;

    @Schema(description = "仓库编码", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("仓库编码")
    private String warehouseNo;

    @Schema(description = "任务状态", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("任务状态")
    private String state;

}