package cn.iocoder.yudao.module.pss.controller.admin.purchasereturn.vo;

import cn.iocoder.yudao.module.pss.dal.dataobject.weightdetails.WeightDetailsDO;
import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

/**
 * @author Administrator
 */
@Schema(description = "管理后台 - 采购退货单 Response VO")
@Data
@ExcelIgnoreUnannotated
public class PurchaseReturnRespVO {

    @Schema(description = "自增主键")
    private Integer id;

    @Schema(description = "退货日期")
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private String returnDate;

    @Schema(description = "退货单号")
    private String returnNo;

    @Schema(description = "退货完结状态")
    private String state;

    @Schema(description = "退货完结状态")
    private String stateName;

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

    @Schema(description = "鲜/冻品")
    private String freshTypeName;

    @Schema(description = "类别")
    private String originType;

    @Schema(description = "类别")
    private String originTypeName;

    @Schema(description = " 品牌")
    private String brand;

    @Schema(description = " 型号")
    private String model;

    @Schema(description = " 规格")
    private String spec;

    @Schema(description = " 产地")
    private String origin;

    @Schema(description = "到货日期")
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private String deliveryDate;

    @Schema(description = "入库仓库")
    private String warehouseName;

    @Schema(description = "仓库编码")
    private String warehouseNo;

    @Schema(description = "入库完结状态")
    private String storeStatus;

    @Schema(description = "入库完结状态")
    private String storeStatusName;

    @Schema(description = "采购计划数量")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "0.00")
    private BigDecimal orderQuantity;

    @Schema(description = "数量单位")
    private String unitName;

    @Schema(description = "采购计划件数")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "0.00")
    private BigDecimal orderPiecesQty;

    @Schema(description = "件数单位")
    private String piecesUnitName;

    @Schema(description = "入库数量")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "0.00")
    private BigDecimal deliveryQty;

    @Schema(description = "入库件数")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "0.00")
    private BigDecimal deliveryPiecesQty;

    @Schema(description = "库存数量")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "0.00")
    private BigDecimal inventoryQty;

    @Schema(description = "库存件数")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "0.00")
    private BigDecimal inventoryPiecesQty;

    @Schema(description = "计划退货量")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "0.00")
    private BigDecimal quantity;

    @Schema(description = "计划退货件数")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "0.00")
    private BigDecimal piecesQty;

    @Schema(description = "实退数量")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "0.00")
    private BigDecimal actualQty;

    @Schema(description = "实退件数")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "0.00")
    private BigDecimal actualPiecesQty;

    @Schema(description = "备注")
    private String memo;

    @Schema(description = "制单人")
    private String printer;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "修改时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private String updateTime;

    @Schema(description = "创建时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private String createTime;

    @Schema(description = "称重明细")
    private List<WeightDetailsDO> weightDetailsDOList;

}