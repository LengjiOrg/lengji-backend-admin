package cn.iocoder.yudao.module.pss.controller.admin.deliveryplan.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.Date;

/**
 * @author Administrator
 */
@Schema(description = "管理后台 - 配送方案 Response VO")
@Data
@ExcelIgnoreUnannotated
public class DeliveryPlanRespVO {

    @Schema(description = "id")
    private Integer id;

    @Schema(description = "制定日期")
    @ExcelProperty("制定日期")
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private String customTime;

    @Schema(description = "制单人")
    @ExcelProperty("制单人")
    private String documentMaker;

    @Schema(description = "单据号")
    @ExcelProperty("单据号")
    private String receiptNo;

    @Schema(description = "备注")
    @ExcelProperty("备注")
    private String notes;

    @Schema(description = "生效状态")
    @ExcelProperty("生效状态")
    private String state;

    @Schema(description = "生效状态")
    private Integer stateNo;

    @Schema(description = "修改人")
    @ExcelProperty("修改人")
    private String updater;

    @Schema(description = "创建人")
    @ExcelProperty("创建人")
    private String creator;

    @Schema(description = "修改时间")
    @ExcelProperty("修改时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date updateTime;

    @Schema(description = "创建时间")
    @ExcelProperty("创建时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date createTime;

}