package cn.iocoder.yudao.module.pss.controller.admin.productsummary.vo;

import cn.iocoder.yudao.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * @author Administrator
 */
@Schema(description = "管理后台 - 成品产量汇总分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class ProductSummaryPageReqVO extends PageParam {

    @Schema(description = "id")
    private Integer id;

    @Schema(description = "生产日期起")
    private String productionDateStart;

    @Schema(description = "生产日期止")
    private String productionDateEnd;

}