package cn.iocoder.yudao.module.pss.controller.admin.scaleinformation.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.Date;
import java.util.List;

/**
 * @author Administrator
 */
@Schema(description = "管理后台 - 秤基本信息 Response VO")
@Data
@ExcelIgnoreUnannotated
public class ScaleInformationRespVO {

    @Schema(description = "id")
    private Long id;

    @Schema(description = "秤编码")
    @ExcelProperty("秤编码")
    private String scaleCode;

    @Schema(description = "位置信息")
    @ExcelProperty("位置信息")
    private String description;

    @Schema(description = "仓库编码")
    @ExcelProperty("仓库编码")
    private String warehouseNo;

    @Schema(description = "仓库名称")
    @ExcelProperty("仓库名称")
    private String warehouseName;

    @Schema(description = "日盘物料分组名称列表")
    private String dayEndGroups;

    @Schema(description = "创建人")
    @ExcelProperty("创建人")
    private String creator;

    @Schema(description = "创建时间")
    @ExcelProperty("创建时间")
    private Date createTime;

    @Schema(description = "修改人")
    @ExcelProperty("修改人")
    private String updater;

    @Schema(description = "修改时间")
    @ExcelProperty("修改时间")
    private Date updateTime;

    @Schema(description = "仓库列表")
    private List<WarehouseRespVO> warehouseRespVOList;

}