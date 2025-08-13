package cn.iocoder.yudao.module.pss.controller.admin.distributeninemodifyproduct.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author Administrator
 */
@Schema(description = "管理后台 - 九点配调整商品编码新增/修改 Request VO")
@Data
public class DistributeNineModifyProductSaveReqVO {

    @Schema(description = "id")
    private Integer id;

    @Schema(description = "调整商品编码")
    private String productCode;

}