package cn.iocoder.yudao.module.pss.controller.admin.deliveryplandetail.vo.req;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author Administrator
 */
@Schema(description = "管理后台 - 配送方案详情新增/修改 Request VO")
@Data
public class DeliveryPlanDetailSaveReqVO {

    @Schema(description = "类型1晨配2早配3午配4九点配")
    private Integer type;

    @Schema(description = "门店编码")
    private String storeCode;

    @Schema(description = "门店名称")
    private String storeName;

    @Schema(description = "发车序号")
    private Integer departSort;

    @Schema(description = "物流车信息")
    private String logisticsVehicleInfo;

    @Schema(description = "分拣路线")
    private Integer branchLine;

    @Schema(description = "配送序号")
    private Integer deliveryNo;

}