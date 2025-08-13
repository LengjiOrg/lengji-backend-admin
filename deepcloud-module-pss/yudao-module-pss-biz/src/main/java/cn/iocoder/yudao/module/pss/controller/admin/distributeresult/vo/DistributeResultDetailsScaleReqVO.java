package cn.iocoder.yudao.module.pss.controller.admin.distributeresult.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.List;

/**
 * @author Administrator
 */
@Schema(description = "管理后台 - 分拣 Request VO")
@Data
public class DistributeResultDetailsScaleReqVO {

    @Schema(description = "线路")
    @NotNull(message = "线路不能为空")
    private List<Integer> branchLineList;

    @Schema(description = "配送类型")
    @NotNull(message = "配送类型不能为空")
    private Integer type;

    @Schema(description = "日期")
    @NotNull(message = "日期不能为空")
    private String resultDate;

    @Schema(description = "门店编码")
    private List<String> storeCodeList;

    @Schema(description = "商品编码")
    @NotNull(message = "商品编码不能为空")
    private String productCode;

    @Schema(description = "商品编码")
    private List<String> productCodeList;

    @Schema(description = "分拣集合")
    private List<DistributeResultDetailsScaleReqVO> distributeList;

}