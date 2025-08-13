package cn.iocoder.yudao.module.pss.controller.admin.deliveryplan.vo;

import cn.iocoder.yudao.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import org.springframework.format.annotation.DateTimeFormat;

import static cn.iocoder.yudao.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY;

@Schema(description = "管理后台 - 配送方案分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class DeliveryPlanPageReqVO extends PageParam {


    @Schema(description = "主键id")
    private Integer id;

    @Schema(description = "定制开始日期")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY)
    private String customStartTime;

    @Schema(description = "定制结束日期")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY)
    private String customEndTime;

    @Schema(description = "单据号")
    private String receiptNo;

    @Schema(description = "备注")
    private String notes;

    @Schema(description = "生效状态")
    private Integer state;

    @Schema(description = "制单人")
    private String creator;

}