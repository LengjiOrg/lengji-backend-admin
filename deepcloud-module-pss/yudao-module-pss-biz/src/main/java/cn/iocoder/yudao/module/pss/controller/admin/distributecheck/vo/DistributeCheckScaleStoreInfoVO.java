package cn.iocoder.yudao.module.pss.controller.admin.distributecheck.vo;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

/**
 * @author Administrator
 */
@Schema(description = "管理后台 - 分拣 Request VO")
@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class DistributeCheckScaleStoreInfoVO {

    @Schema(description = "配送类型")
    private Integer type;

    @Schema(description = "门店编码")
    private String storeCode;

    @Schema(description = "门店名称")
    private String storeName;

    @Schema(description = "线路")
    private Integer branchLine;

    @Schema(description = "配送序号")
    private Integer deliveryNo;

    @Schema(description = "总重量")
    private BigDecimal totalWeight;

    @Schema(description = "称重明细")
    private List<DistributeCheckScaleWeightVO> weightVOList;

}