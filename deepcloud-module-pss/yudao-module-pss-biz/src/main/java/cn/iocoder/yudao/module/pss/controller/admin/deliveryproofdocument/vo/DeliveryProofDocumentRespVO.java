package cn.iocoder.yudao.module.pss.controller.admin.deliveryproofdocument.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author Administrator
 */
@Schema(description = "管理后台 - 到货单证件信息 Response VO")
@Data
@ExcelIgnoreUnannotated
public class DeliveryProofDocumentRespVO {

    @Schema(description = "自增主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "31613")
    private Integer id;

    @Schema(description = "到货单号")
    private String deliveryNo;

    @Schema(description = "采购订单号")
    private String purchaseOrderNo;

    @Schema(description = "物料批次号")
    private String batchNum;

    @Schema(description = "批次序号")
    private Integer batchIndex;

    @Schema(description = "附件信息")
    private String proofAttachment;

    @Schema(description = "单据状态")
    private String status;

    @Schema(description = "单据状态")
    private String statusName;

    @Schema(description = "工作流编号")
    private String processInstanceId;

    @Schema(description = "历史工作流编号")
    private String originProcessInstanceId;

    @Schema(description = "工作流状态")
    private Integer auditStatus;

    @Schema(description = "工作流状态")
    private String auditStatusName;

    @Schema(description = "供应商id")
    private Long supplierId;

    @Schema(description = "供应商编码")
    private String supplierCode;

    @Schema(description = "供应商名称")
    private String supplierName;

    @Schema(description = "生产商id")
    private Long manufacturerId;

    @Schema(description = "生产商编码")
    private String manufacturerCode;

    @Schema(description = "生产商名称")
    private String manufacturerName;

    @Schema(description = "物料编码")
    private String materialCode;

    @Schema(description = "物料名称")
    private String materialName;

    @Schema(description = "鲜品/冻品")
    private String freshType;

    @Schema(description = "鲜品/冻品")
    private String freshTypeName;

    @Schema(description = "类别")
    private String originType;

    @Schema(description = "类别")
    private String originTypeName;

    @Schema(description = "品牌")
    private String brand;

    @Schema(description = "规格")
    private String spec;

    @Schema(description = "型号")
    private String model;

    @Schema(description = "产地")
    private String origin;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "创建时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private String createTime;

    @Schema(description = "修改时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private String updateTime;

    @Schema(description = "版本")
    private Integer version;

    @Schema(description = "审核按钮状态")
    private Boolean auditButtonFlag;

    @Schema(description = "提交按钮状态")
    private Boolean submitButtonFlag;

}