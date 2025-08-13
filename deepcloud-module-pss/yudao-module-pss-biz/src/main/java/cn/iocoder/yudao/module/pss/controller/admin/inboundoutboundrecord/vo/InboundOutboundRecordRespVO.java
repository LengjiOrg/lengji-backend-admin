package cn.iocoder.yudao.module.pss.controller.admin.inboundoutboundrecord.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @author Administrator
 */
@Schema(description = "管理后台 - 出入库明细记录 Response VO")
@Data
@ExcelIgnoreUnannotated
public class InboundOutboundRecordRespVO {


    @Schema(description = "操作类别")
    @ExcelProperty("操作类别")
    private String businessType;
    /**
     * 取到货单创建时间
     */
    @Schema(description = "入库日期")
    @ExcelProperty("入库日期")
    private String storageTime;

    @Schema(description = "称重时间")
    @ExcelProperty("称重时间")
    private String weighTime;

    @Schema(description = "来源单据号")
    @ExcelProperty("来源单据号")
    private String sourceNo;

    @Schema(description = "物料编码")
    @ExcelProperty("物料编码")
    private String materialCode;

    @Schema(description = "物料名称")
    @ExcelProperty("物料名称")
    private String materialName;

    @Schema(description = "入库仓库")
    @ExcelProperty("入库仓库")
    private String warehouse;

    @Schema(description = "仓库编码")
    @ExcelProperty("仓库编码")
    private String warehouseNo;

    @Schema(description = "入库数量")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "0.00")
    @ExcelProperty("入库数量")
    private BigDecimal quantity;

    @Schema(description = "数量单位")
    @ExcelProperty("数量单位")
    private String unitName;

    @Schema(description = "入库件数")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "0.00")
    @ExcelProperty("入库件数")
    private BigDecimal piecesQty;

    @Schema(description = "件数单位")
    @ExcelProperty("件数单位")
    private String piecesUnitName;

    @Schema(description = "物料批次号")
    @ExcelProperty("物料批次号")
    private String batchNum;

    @Schema(description = "供应商名称")
    @ExcelProperty("供应商名称")
    private String supplierName;

    @Schema(description = "供应商编码")
    @ExcelProperty("供应商编码")
    private String supplierCode;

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

    @Schema(description = "员工编号")
    @ExcelProperty("员工编号")
    private String userNo;

    @Schema(description = "秤编码")
    @ExcelProperty("秤编码")
    private String scaleCode;

    @Schema(description = "创建人")
    @ExcelProperty("创建人")
    private String creator;

    @Schema(description = "创建时间")
    @ExcelProperty("创建时间")
    private String createTime;

    @Schema(description = "修改人")
    @ExcelProperty("修改人")
    private String updater;

    @Schema(description = "修改时间")
    @ExcelProperty("修改时间")
    private String updateTime;


}