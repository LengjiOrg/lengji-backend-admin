package cn.iocoder.yudao.module.pss.controller.admin.materialdayend.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * @author Administrator
 */
@Schema(description = "管理后台 - 仓库日盘点记录新增/修改 Request VO")
@Data
public class MaterialDayEndSaveReqVO {

    @Schema(description = "id")
    private Integer id;

    @Schema(description = "物料编码")
    private String materialCode;

    @Schema(description = "仓库编号")
    private String warehouseNo;

    @Schema(description = "当前业务日期")
    private LocalDateTime businessDate;

    @Schema(description = "日盘截止日期")
    private LocalDateTime endDate;

    @Schema(description = "操作秤编号")
    private String scaleCode;

    @Schema(description = "日盘操作时间")
    private LocalDateTime operationTime;

}