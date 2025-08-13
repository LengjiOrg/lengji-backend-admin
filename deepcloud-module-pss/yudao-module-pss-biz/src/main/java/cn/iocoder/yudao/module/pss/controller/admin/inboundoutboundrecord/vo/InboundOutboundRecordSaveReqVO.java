package cn.iocoder.yudao.module.pss.controller.admin.inboundoutboundrecord.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Schema(description = "管理后台 - 出入库明细记录新增/修改 Request VO")
@Data
public class InboundOutboundRecordSaveReqVO {

    @Schema(description = "id", requiredMode = Schema.RequiredMode.REQUIRED, example = "30473")
    private Long id;

    @Schema(description = "物料编码", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "物料编码不能为空")
    private String materialCode;

    @Schema(description = "物料批次号", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "物料批次号不能为空")
    private String batchNum;

    @Schema(description = "仓库编号", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "仓库编号不能为空")
    private String warehouseNo;

    @Schema(description = "出入库数量", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "出入库数量不能为空")
    private BigDecimal quantity;

    @Schema(description = "出入库件数", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "出入库件数不能为空")
    private BigDecimal piecesQty;

    @Schema(description = "业务类别", requiredMode = Schema.RequiredMode.REQUIRED, example = "2")
    @NotEmpty(message = "业务类别不能为空")
    private String businessType;

    @Schema(description = "来源单据号")
    private String sourceNo;

    @Schema(description = "业务描述", example = "你说的对")
    private String description;

    @Schema(description = "业务发生时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "业务发生时间不能为空")
    private LocalDateTime operationTime;

    @Schema(description = "版本号", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "版本号不能为空")
    private Integer version;

}