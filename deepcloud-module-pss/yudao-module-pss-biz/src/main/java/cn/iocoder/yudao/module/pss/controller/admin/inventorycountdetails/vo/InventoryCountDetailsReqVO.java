package cn.iocoder.yudao.module.pss.controller.admin.inventorycountdetails.vo;

import cn.iocoder.yudao.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.util.List;

/**
 * @author Administrator
 */
@Schema(description = "管理后台 - 仓库盘点物料明细 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class InventoryCountDetailsReqVO extends PageParam {

    @Schema(description = "id")
    private Long id;

    @Schema(description = "工单编号")
    private String planNo;

    @Schema(description = "仓库编码")
    private String warehouseNo;

    @Schema(description = "仓库名称")
    private String warehouseName;

    @Schema(description = "仓库盘点状态")
    private String state;

    @Schema(description = "物料编码")
    private String materialCode;

    @Schema(description = "物料名称")
    private String materialName;

    @Schema(description = "物料批次号")
    private String batchNum;

    @Schema(description = "供应商")
    private String supplierName;

    @Schema(description = "品牌")
    private String brand;

    @Schema(description = "型号")
    private String model;

    @Schema(description = "规格")
    private String spec;

    @Schema(description = "产地")
    private String origin;

    @Schema(description = "是否实盘")
    private Boolean isCount;

    @Schema(description = "盘点任务编号")
    private List<String> taskNoList;

}