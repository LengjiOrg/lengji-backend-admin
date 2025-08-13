package cn.iocoder.yudao.module.pss.controller.admin.distributeline.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author Administrator
 */
@Schema(description = "管理后台 - 配送线路 Response VO")
@Data
@ExcelIgnoreUnannotated
public class DistributeLineRespVO {

    @Schema(description = "id")
    private Integer id;

    @Schema(description = "配送类别:1晨配;2早配;3午配;4九点配")
    private Integer type;

    @Schema(description = "配送类别:1晨配;2早配;3午配;4九点配")
    @ExcelProperty("配送类别")
    private String typeName;

    @Schema(description = "分栋路线")
    @ExcelProperty("分栋路线")
    private Integer branchLine;

    @Schema(description = "门店编码")
    @ExcelProperty("门店编码")
    private String storeCode;

    @Schema(description = "门店名称")
    @ExcelProperty("门店名称")
    private String storeName;

    @Schema(description = "配送序号")
    @ExcelProperty("配送序号")
    private Integer deliveryNo;

    @Schema(description = "发车序号")
    @ExcelProperty("发车序号")
    private Integer departSort;

    @Schema(description = "物流车信息")
    @ExcelProperty("物流车信息")
    private String logisticsVehicleInfo;

    @Schema(description = "修改人")
    @ExcelProperty("修改人")
    private String updater;

    @Schema(description = "创建人")
    @ExcelProperty("创建人")
    private String creator;

    @Schema(description = "修改时间")
    @ExcelProperty("修改时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private String updateTime;

    @Schema(description = "创建时间")
    @ExcelProperty("创建时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private String createTime;

    @Schema(description = "数据来源,1:配送线路方案,2:配送线路")
    private String sourceFlag;

}