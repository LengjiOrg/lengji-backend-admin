package cn.iocoder.yudao.module.pss.controller.admin.materialbatchinfo.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author Administrator
 */
@Schema(description = "管理后台 - 物料批次记录 Response VO")
@Data
public class MaterialBatchInfoExportVO {

    @Schema(description = "物料编码")
    @ExcelProperty("物料编码")
    private String materialCode;

    @Schema(description = "物料名称")
    @ExcelProperty("物料名称")
    private String materialName;

    @Schema(description = "物料批次号")
    @ExcelProperty("物料批次号")
    private String batchNum;

    @Schema(description = "物料批次序号")
    @ExcelProperty("物料批次序号")
    private Integer batchIndex;

    @Schema(description = "是否失效")
    @ExcelProperty("是否失效")
    private String isActiveName;

}