package cn.iocoder.yudao.module.pss.controller.admin.weightdetails.vo;

import cn.iocoder.yudao.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import org.joda.time.DateTime;
import org.springframework.format.annotation.DateTimeFormat;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import static cn.iocoder.yudao.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

/**
 * @author Administrator
 */
@Schema(description = "管理后台 - 称重明细分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class WeightDetailsPageReqVO extends PageParam {

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

    @Schema(description = "版本号")
    private Integer version;

    @Schema(description = "来源单据号")
    private String sourceNo;

    @Schema(description = "净重量")
    private BigDecimal netWeight;

    @Schema(description = "件数")
    private BigDecimal piecesQty;

    @Schema(description = "推车皮重")
    private BigDecimal tareTrolley;

    @Schema(description = "包装皮重")
    private BigDecimal tarePackage;

    @Schema(description = "秤台编码")
    private String scaleCode;

    @Schema(description = "称重时间")
    private DateTime scaleTime;

    @Schema(description = "操作员编号", example = "10986")
    private String operatorId;

    @Schema(description = "操作员编号", example = "10986")
    private Boolean pageFlag = Boolean.TRUE;

}