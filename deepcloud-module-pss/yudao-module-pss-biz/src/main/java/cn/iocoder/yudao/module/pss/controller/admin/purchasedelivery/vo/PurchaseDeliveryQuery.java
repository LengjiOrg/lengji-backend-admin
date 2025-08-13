package cn.iocoder.yudao.module.pss.controller.admin.purchasedelivery.vo;

import cn.iocoder.yudao.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 到货单
 *
 * @author Administrator
 * @date 2025-05-19 11:44:56
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class PurchaseDeliveryQuery extends PageParam {

    @Schema(description = "id")
    private Long id;

    @Schema(description = "计划到货日期起")
    private String arrivalDateStart;

    @Schema(description = "计划到货日期止")
    private String arrivalDateEnd;

    @Schema(description = "实际到货日期起")
    private String deliveryDateStart;

    @Schema(description = "实际到货日期止")
    private String deliveryDateEnd;

    @Schema(description = "到货单号")
    private String deliveryNo;

    @Schema(description = "单据状态")
    private String state;

    @Schema(description = "入库完结状态")
    private String storeStatus;

    @Schema(description = "采购订单号")
    private String purchaseOrderNo;

    @Schema(description = "供应商编码")
    private String supplierCode;

    @Schema(description = "供应商名称")
    private String supplierName;

    @Schema(description = "物料编码")
    private String materialCode;

    @Schema(description = "物料名称")
    private String materialName;

    @Schema(description = "物料批次号")
    private String batchNum;

    @Schema(description = "批次序号")
    private Integer batchIndex;

    @Schema(description = "鲜/冻品")
    private String freshType;

    @Schema(description = "类别")
    private String originType;

    @Schema(description = "生产商编号")
    private String manufacturerCode;

    @Schema(description = "生产商名称")
    private String manufacturerName;

    @Schema(description = "品牌")
    private String brand;

    @Schema(description = "型号")
    private String model;

    @Schema(description = "规格")
    private String spec;

    @Schema(description = "产地")
    private String origin;

    @Schema(description = "仓库编号")
    private String warehouseNo;

    @Schema(description = "入库仓库")
    private String warehouseName;

    @Schema(description = "审批状态")
    private String auditStatus;

    @Schema(description = "工作流编号")
    private String processInstanceId;

}
