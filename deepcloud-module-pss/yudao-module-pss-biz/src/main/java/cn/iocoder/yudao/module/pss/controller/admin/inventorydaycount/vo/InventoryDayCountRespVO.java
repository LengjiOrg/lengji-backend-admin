package cn.iocoder.yudao.module.pss.controller.admin.inventorydaycount.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.Date;

/**
 * @author Administrator
 */
@Schema(description = "管理后台 - 节点库存盘点明细 Response VO")
@Data
@ExcelIgnoreUnannotated
public class InventoryDayCountRespVO {

    @Schema(description = "id")
    private Long id;

    @Schema(description = "盘点日期")
    @ExcelProperty("盘点日期")
    private String endDate;

    @Schema(description = "单据号")
    @ExcelProperty("单据号")
    private String planNo;

    @Schema(description = "修改标识")
    private Boolean modifyFlag;

    @Schema(description = "修改人")
    @ExcelProperty("修改人")
    private String updater;

    @Schema(description = "创建人")
    @ExcelProperty("创建人")
    private String creator;

    @Schema(description = "修改时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    @ExcelProperty("修改时间")
    private Date updateTime;

    @Schema(description = "创建时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    @ExcelProperty("创建时间")
    private Date createTime;

}