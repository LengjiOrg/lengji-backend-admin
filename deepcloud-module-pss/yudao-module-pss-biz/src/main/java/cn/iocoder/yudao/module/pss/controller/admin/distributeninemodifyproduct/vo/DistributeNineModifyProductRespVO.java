package cn.iocoder.yudao.module.pss.controller.admin.distributeninemodifyproduct.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author Administrator
 */
@Schema(description = "管理后台 - 九点配调整商品编码 Response VO")
@Data
public class DistributeNineModifyProductRespVO {

    @Schema(description = "批量调整商品")
    private String productCode;

    @Schema(description = "批量调整商品")
    private String productName;

}