package cn.iocoder.yudao.module.pss.controller.admin.inventory.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.ToString;

import java.util.List;

/**
 * @author Administrator
 */
@Schema(description = "管理后台 - 物料库存 Request VO")
@Data
@ToString(callSuper = true)
public class InventoryReqVO {

    @Schema(description = "id")
    private Integer id;

    @Schema(description = "物料分类编码")
    private String classification;

    @Schema(description = "物料分类编码")
    private List<String> classificationList;

    @Schema(description = "物料编码")
    private String materialCode;

    @Schema(description = "物料名称")
    private String materialName;

    @Schema(description = "仓库编码")
    private String warehouseNo;

    @Schema(description = "仓库编码")
    private List<String> warehouseNoList;

    @Schema(description = "仓库名称")
    private String warehouseName;

    @Schema(description = "物料批次号")
    private String batchNum;

    @Schema(description = "物料批次号")
    private List<String> batchNumList;

    @Schema(description = "采购订单号")
    private String purchaseOrderNo;

    @Schema(description = "到货单号")
    private String deliveryNo;

    @Schema(description = "供应商编码")
    private String supplierCode;

    @Schema(description = "供应商名称")
    private String supplierName;

    @Schema(description = "生产商编码")
    private String manufacturerCode;

    @Schema(description = "生产商名称")
    private String manufacturerName;

    @Schema(description = "品牌")
    private String brand;

    @Schema(description = "规格")
    private String spec;

    @Schema(description = "型号")
    private String model;

    @Schema(description = "产地")
    private String origin;

}