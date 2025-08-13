package cn.iocoder.yudao.module.pss.controller.admin.distributecheck.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

/**
 * @author Administrator
 */
@Schema(description = "管理后台 - 分拣 Response VO")
@Data
public class DistributeResultDiffReqVO {

    @Schema(description = "配送类型")
    @NotNull(message = "配送类型不能为空")
    private Integer type;

    @Schema(description = "日期")
    @NotNull(message = "日期不能为空")
    private String resultDate;

    @Schema(description = "商品名称/编码")
    private String storeInfo;

    @Schema(description = "门店名称/编码")
    private String productInfo;

}