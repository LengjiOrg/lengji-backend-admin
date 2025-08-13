package cn.iocoder.yudao.module.pss.controller.admin.materialrelation.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author Administrator
 */
@Schema(description = "管理后台 - 物料属性关联关系 Response VO")
@Data
@ExcelIgnoreUnannotated
public class MaterialRelationRespVO {

    @Schema(description = "id")
    @ExcelProperty("id")
    private Integer id;

    @Schema(description = "物料编码")
    @ExcelProperty("物料编码")
    private String materialCode;

    @Schema(description = "品牌名称")
    @ExcelProperty("品牌名称")
    private String brand;

    @Schema(description = "型号名称")
    @ExcelProperty("型号名称")
    private String model;

    @Schema(description = "规格名称")
    @ExcelProperty("规格名称")
    private String spec;

    @Schema(description = "产地名称")
    @ExcelProperty("产地名称")
    private String origin;

}