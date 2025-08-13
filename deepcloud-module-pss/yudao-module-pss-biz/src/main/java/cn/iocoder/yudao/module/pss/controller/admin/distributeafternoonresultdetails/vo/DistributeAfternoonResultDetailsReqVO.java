package cn.iocoder.yudao.module.pss.controller.admin.distributeafternoonresultdetails.vo;

import cn.iocoder.yudao.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * @author Administrator
 */
@Schema(description = "管理后台 - 午配结果明细分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class DistributeAfternoonResultDetailsReqVO extends PageParam {

    @Schema(description = "id")
    private Integer id;

    @Schema(description = "午配结果单号")
    private String resultNo;

    @Schema(description = "午配日期")
    private String resultDate;

    @Schema(description = "分区")
    private String area;

    @Schema(description = "门店编码")
    private String storeCode;

    @Schema(description = "门店名称")
    private String storeName;

    @Schema(description = "商品编码")
    private String productCode;

    @Schema(description = "商品名称")
    private String productName;

    @Schema(description = "分拣")
    private Boolean isSort;

    @Schema(description = "下发门店")
    private Boolean isDistribute;

}