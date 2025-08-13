package cn.iocoder.yudao.module.pss.controller.admin.distributecheck.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author Administrator
 */
@Schema(description = "管理后台 - 分拣与复核差异分页 Request VO")
@Data
public class DistributeCheckReqVO{

    @Schema(description = "日期")
    private String resultDate;

    @Schema(description = "配送类别:1晨配;2早配;3午配;4九点配")
    private Integer type;

    @Schema(description = "门店编码")
    private String storeCode;

    @Schema(description = "门店名称")
    private String storeName;

}