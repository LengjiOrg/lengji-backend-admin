package cn.iocoder.yudao.module.pss.controller.admin.productionrequisitionplan.vo;

import cn.iocoder.yudao.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * @author Administrator
 */
@Schema(description = "管理后台 - 原材料领用计划分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class ProductionRequisitionPlanPageReqVO extends PageParam {

    @Schema(description = "id")
    private Integer id;

    @Schema(description = "领用计划单号")
    private String requisitionNo;

    @Schema(description = "今日日期起")
    private String curDateStart;

    @Schema(description = "今日日期止")
    private String curDateEnd;

    @Schema(description = "领料日期起")
    private String requisitionDateStart;

    @Schema(description = "领料日期止")
    private String requisitionDateEnd;

    @Schema(description = "生产日期起")
    private String productionDateStart;

    @Schema(description = "生产日期止")
    private String productionDateEnd;

    @Schema(description = "提交状态")
    private String state;

}