package cn.iocoder.yudao.module.pss.controller.admin.inboundoutboundrecord.vo;

import cn.iocoder.yudao.framework.common.pojo.PageParam;
import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

@Schema(description = "管理后台 - 出入库明细记录分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class InboundOutboundRecordPageReqVO extends PageParam {
    @Schema(description = "查询类型 1入库 2出库", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "查询类型不可以为空")
    private String queryType;

    @Schema(description = "操作类别")
    private String businessType;

    @Schema(description = "入库日期-开始时间")
    private String storageStartTime;

    @Schema(description = "入库日期-结束时间")
    private String storageEndTime;

    @Schema(description = "秤重时间-开始时间")
    private String weighStartTime;

    @Schema(description = "秤重时间-结束时间")
    private String weighEndTime;

    @Schema(description = "来源单据号")
    private String sourceNo;

    @Schema(description = "物料编码")
    private String materialCode;

    @Schema(description = "物料名称")
    private String materialName;

    @Schema(description = "入库仓库")
    private String warehouse;

    @Schema(description = "仓库编码")
    private String warehouseNo;

    @Schema(description = "物料批次号")
    @ExcelProperty("物料批次号")
    private String batchNum;

    @Schema(description = "供应商名称")
    private String supplierName;

    @Schema(description = "供应商编码")
    private String supplierCode;

    @Schema(description = "品牌")
    private String brand;

    @Schema(description = "型号")
    private String model;

    @Schema(description = "规格")
    private String spec;

    @Schema(description = "产地")
    private String origin;

    @Schema(description = "员工编号")
    private String userNo;

    @Schema(description = "秤编码")
    private String scaleCode;

}