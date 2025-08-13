package cn.iocoder.yudao.module.pss.controller.admin.distributeline.vo;

import cn.iocoder.yudao.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * @author Administrator
 */
@Schema(description = "管理后台 - 配送线路分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class DistributeLinePageReqVO extends PageParam {

    @Schema(description = "id")
    private Integer id;

    @Schema(description = "配送类别:1晨配;2早配;3午配;4九点配", example = "1")
    private Integer type;

    @Schema(description = "分栋路线")
    private Integer branchLine;

    @Schema(description = "门店编码")
    private String storeCode;

    @Schema(description = "门店名称")
    private String storeName;

    @Schema(description = "配送序号")
    private Integer deliveryNo;

    @Schema(description = "发车序号")
    private Integer departSort;

    @Schema(description = "物流车信息")
    private String logisticsVehicleInfo;

    @Schema(description = "数据来源,1:配送线路方案,2:配送线路")
    private String sourceFlag;

}