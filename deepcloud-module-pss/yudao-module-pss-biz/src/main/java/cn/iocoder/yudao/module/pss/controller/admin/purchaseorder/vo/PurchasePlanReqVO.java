package cn.iocoder.yudao.module.pss.controller.admin.purchaseorder.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 主料采购计划 Request
 *
 * @author Administrator
 * @date 2025-08-05 11:44:56
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class PurchasePlanReqVO {

    @Schema(description = "开始日期")
    private String beginDate;

    @Schema(description = "结束日期")
    private String endDate;

    @Schema(description = "物料编码")
    private String materialCode;

    @Schema(description = "物料名称")
    private String materialName;

}
