package cn.iocoder.yudao.module.pss.controller.admin.deliveryproofdocument.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author Administrator
 */
@Schema(description = "管理后台 - 原材料证件信息 Response VO")
@Data
public class DeliveryProofDocumentExportVO {

    @Schema(description = "到货单号")
    @ExcelProperty("到货单号")
    private String deliveryNo;

    @Schema(description = "采购订单号")
    @ExcelProperty("采购订单号")
    private String purchaseOrderNo;

    @Schema(description = "证件录入状态")
    @ExcelProperty("证件录入状态")
    private String statusName;

    @Schema(description = "审核状态")
    @ExcelProperty("审核状态")
    private String auditStatusName;

    @Schema(description = "供应商编码")
    @ExcelProperty("供应商编码")
    private String supplierCode;

    @Schema(description = "供应商名称")
    @ExcelProperty("供应商名称")
    private String supplierName;

    @Schema(description = "物料编码")
    @ExcelProperty("物料编码")
    private String materialCode;

    @Schema(description = "物料名称")
    @ExcelProperty("物料名称")
    private String materialName;

    @Schema(description = "物料批次号")
    @ExcelProperty("物料批次号")
    private String batchNum;

    @Schema(description = "鲜/冻品")
    @ExcelProperty("鲜/冻品")
    private String freshTypeName;

    @Schema(description = "类别")
    @ExcelProperty("类别")
    private String originTypeName;

    @Schema(description = "生产商编码")
    @ExcelProperty("生产商编码")
    private String manufacturerCode;

    @Schema(description = "生产商名称")
    @ExcelProperty("生产商名称")
    private String manufacturerName;

    @Schema(description = "品牌")
    @ExcelProperty("品牌")
    private String brand;

    @Schema(description = "型号")
    @ExcelProperty("型号")
    private String model;

    @Schema(description = "规格")
    @ExcelProperty("规格")
    private String spec;

    @Schema(description = "产地")
    @ExcelProperty("产地")
    private String origin;

    @Schema(description = "修改人")
    @ExcelProperty("修改人")
    private String updater;

    @Schema(description = "创建人")
    @ExcelProperty("创建人")
    private String creator;

    @Schema(description = "修改时间")
    @ExcelProperty("修改时间")
    private String updateTime;

    @Schema(description = "创建时间")
    @ExcelProperty("创建时间")
    private String createTime;

}