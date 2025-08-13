package cn.iocoder.yudao.module.pss.controller.admin.productionpotdetails.vo;

import cn.iocoder.yudao.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * @author Administrator
 */
@Schema(description = "管理后台 - 生产计划凑锅详情分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class ProductionPotDetailsReqVO extends PageParam {

    @Schema(description = "id")
    private Integer id;

    @Schema(description = "生产计划单号")
    private String productionNo;

}