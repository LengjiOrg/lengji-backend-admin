package cn.iocoder.yudao.module.pss.controller.admin.weightdetails.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;

/**
 * @author Administrator
 */
@Schema(description = "管理后台 - 称重明细 Response VO")
@Data
public class WeightDetailsRespVO {

    @Schema(description = "Id")
    private Integer id;

    @Schema(description = "来源单据号")
    private String sourceNo;

    @Schema(description = "净重量")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "0.00")
    private BigDecimal netWeight;

    @Schema(description = "件数")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "0.00")
    private BigDecimal piecesQty;

    @Schema(description = "推车皮重")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "0.00")
    private BigDecimal tareTrolley;

    @Schema(description = "包装皮重")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "0.00")
    private BigDecimal tarePackage;

    @Schema(description = "称重时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date scaleTime;

    @Schema(description = "操作员编号")
    private String operatorId;

    @Schema(description = "操作员名称")
    private String operatorName;

    @Schema(description = "秤台编码")
    @ExcelProperty("秤台编码")
    private String scaleCode;

    @Schema(description = "创建时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date createTime;

    @Schema(description = "版本号")
    private Integer version;

}