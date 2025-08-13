package cn.iocoder.yudao.module.pss.controller.admin.countplan.vo;

import cn.iocoder.yudao.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * @author Administrator
 */
@Schema(description = "管理后台 - 盘点计划分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class CountPlanPageReqVO extends PageParam {

    @Schema(description = "id")
    private Long id;

    @Schema(description = "工单编号")
    private String planNo;

    @Schema(description = "盘点日期起")
    private String planDateStart;

    @Schema(description = "盘点日期止")
    private String planDateEnd;

    @Schema(description = "盘点仓库")
    private String warehouseNo;

    @Schema(description = "启动盘点时间起")
    private String countStartTimeStart;

    @Schema(description = "启动盘点时间止")
    private String countStartTimeEnd;

    @Schema(description = "盘点状态")
    private String state;

    @Schema(description = "审核状态")
    private Integer auditStatus;

    @Schema(description = "备注")
    private String description;

}