package cn.iocoder.yudao.module.pss.controller.admin.deliveryproofdocument.vo;

import cn.iocoder.yudao.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * @author Administrator
 */
@Schema(description = "管理后台 - 到货单证件信息分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class DeliveryProofDocumentPageReqVO extends PageParam {

    @Schema(description = "证件信息id")
    private Integer id;

    @Schema(description = "到货单号")
    private String deliveryNo;

    @Schema(description = "采购订单号")
    private String purchaseOrderNo;

    @Schema(description = "证件录入状态")
    private Integer status;

    @Schema(description = "工作流状态")
    private Integer auditStatus;

    @Schema(description = "供应商编号")
    private String supplierCode;

    @Schema(description = "供应商名称")
    private String supplierName;

    @Schema(description = "物料编号")
    private String materialCode;

    @Schema(description = "物料名称")
    private String materialName;

    @Schema(description = "物料批次号")
    private String batchNum;

    @Schema(description = "鲜/冻品")
    private String freshType;

    @Schema(description = "类别")
    private String originType;

    @Schema(description = "生产商编号")
    private String manufacturerCode;

    @Schema(description = "生产商名称")
    private String manufacturerName;

    @Schema(description = " 品牌")
    private String brand;

    @Schema(description = " 型号")
    private String model;

    @Schema(description = " 规格")
    private String spec;

    @Schema(description = " 产地")
    private String origin;

}