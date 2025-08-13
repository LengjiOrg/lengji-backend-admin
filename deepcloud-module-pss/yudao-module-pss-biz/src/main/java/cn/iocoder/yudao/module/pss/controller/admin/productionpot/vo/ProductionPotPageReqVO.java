package cn.iocoder.yudao.module.pss.controller.admin.productionpot.vo;

import cn.iocoder.yudao.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * @author Administrator
 */
@Schema(description = "管理后台 - 生产计划凑锅分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class ProductionPotPageReqVO extends PageParam {

    @Schema(description = "id")
    private Integer id;

    @Schema(description = "生产日期起")
    private String productionDateStart;

    @Schema(description = "生产日期止")
    private String productionDateEnd;

    @Schema(description = "今日日期起")
    private String curDateStart;

    @Schema(description = "今日日期止")
    private String curDateEnd;

    @Schema(description = "提交状态")
    private String state;

}