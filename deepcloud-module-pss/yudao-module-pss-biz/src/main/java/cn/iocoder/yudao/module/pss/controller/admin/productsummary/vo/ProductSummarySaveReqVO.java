package cn.iocoder.yudao.module.pss.controller.admin.productsummary.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author Administrator
 */
@Schema(description = "管理后台 - 成品产量汇总新增/修改 Request VO")
@Data
public class ProductSummarySaveReqVO {

    @Schema(description = "id")
    private Integer id;

    @Schema(description = "生产日期")
    private String productionDate;

}