package cn.iocoder.yudao.module.pss.controller.admin.distributeline.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author Administrator
 */
@Schema(description = "管理后台 - 配送线路新增/修改 Request VO")
@Data
public class DistributeLineSaveReqVO {

    @Schema(description = "id")
    private Integer id;

    @Schema(description = "配送类别:1晨配;2早配;3午配;4九点配")
    private Integer type;

    @Schema(description = "分栋路线")
    private Integer branchLine;

    @Schema(description = "门店编码")
    private String storeCode;

    @Schema(description = "配送序号")
    private Integer deliveryNo;

    @Schema(description = "发车序号")
    private Integer departSort;

    @Schema(description = "物流车信息")
    private String logisticsVehicleInfo;

}