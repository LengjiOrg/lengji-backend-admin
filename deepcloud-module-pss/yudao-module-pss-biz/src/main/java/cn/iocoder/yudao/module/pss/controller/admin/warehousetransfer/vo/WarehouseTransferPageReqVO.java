package cn.iocoder.yudao.module.pss.controller.admin.warehousetransfer.vo;

import cn.iocoder.yudao.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * @author Administrator
 */
@Schema(description = "管理后台 - 调拨计划单分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class WarehouseTransferPageReqVO extends PageParam {

    @Schema(description = "id")
    private Integer id;

    @Schema(description = "调拨单号")
    private String transferNo;

    @Schema(description = "调拨日期起")
    private String transferDateStart;

    @Schema(description = "调拨日期止")
    private String transferDateEnd;

    @Schema(description = "调拨状态")
    private String state;

    @Schema(description = "物料编码")
    private String materialCode;

    @Schema(description = "物料名称")
    private String materialName;

    @Schema(description = "物料批次号")
    private String batchNum;

    @Schema(description = "供应商名称")
    private String supplierName;

    @Schema(description = "供应商编码")
    private String supplierCode;

    @Schema(description = "生产商名称")
    private String manufacturerName;

    @Schema(description = "生产商编码")
    private String manufacturerCode;

    @Schema(description = "品牌")
    private String brand;

    @Schema(description = "型号")
    private String model;

    @Schema(description = "规格")
    private String spec;

    @Schema(description = "产地")
    private String origin;

    @Schema(description = "调拨出库仓库")
    private String warehouseFromName;

    @Schema(description = "调拨出库仓库编码")
    private String warehouseFrom;

    @Schema(description = "调拨入库仓库")
    private String warehouseToName;

    @Schema(description = "调拨入库仓库编码")
    private String warehouseTo;

}