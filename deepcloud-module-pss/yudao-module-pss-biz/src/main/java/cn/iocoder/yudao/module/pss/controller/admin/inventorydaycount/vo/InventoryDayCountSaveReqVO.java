package cn.iocoder.yudao.module.pss.controller.admin.inventorydaycount.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author Administrator
 */
@Schema(description = "管理后台 - 节点库存盘点明细新增/修改 Request VO")
@Data
public class InventoryDayCountSaveReqVO {

    @Schema(description = "id")
    private Integer id;

    @Schema(description = "盘点日期")
    private String endDate;

    @Schema(description = "单据号")
    private String planNo;

}