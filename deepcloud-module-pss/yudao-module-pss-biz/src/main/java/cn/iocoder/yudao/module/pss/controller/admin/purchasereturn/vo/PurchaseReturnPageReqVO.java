package cn.iocoder.yudao.module.pss.controller.admin.purchasereturn.vo;

import cn.iocoder.yudao.framework.common.pojo.PageParam;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * @author Administrator
 */
@Schema(description = "管理后台 - 采购退货单分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@JsonIgnoreProperties(ignoreUnknown = true)
public class PurchaseReturnPageReqVO extends PageParam {

    @Schema(description = "id")
    private Long id;

    @Schema(description = "退货日期起")
    private String returnDateStart;

    @Schema(description = "退货日期止")
    private String returnDateEnd;

    @Schema(description = "退货单号")
    private String returnNo;

    @Schema(description = "退货完结状态")
    private String state;

    @Schema(description = "采购订单号")
    private String orderNo;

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

    @Schema(description = "生产商编号")
    private String manufacturerCode;

    @Schema(description = "生产商名称")
    private String manufacturerName;

    @Schema(description = "鲜/冻品")
    private String freshType;

    @Schema(description = "类别")
    private String originType;

    @Schema(description = "品牌")
    private String brand;

    @Schema(description = "型号")
    private String model;

    @Schema(description = "规格")
    private String spec;

    @Schema(description = "产地")
    private String origin;

    @Schema(description = "到货日期起")
    private String deliveryDateStart;

    @Schema(description = "到货日期止")
    private String deliveryDateEnd;

    @Schema(description = "入库仓库")
    private String warehouseName;

    @Schema(description = "仓库编号")
    private String warehouseNo;

    @Schema(description = "入库完结状态")
    private String storeStatus;

}