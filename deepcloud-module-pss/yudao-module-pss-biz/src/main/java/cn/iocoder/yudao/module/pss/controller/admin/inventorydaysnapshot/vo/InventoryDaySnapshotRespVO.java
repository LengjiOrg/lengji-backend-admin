package cn.iocoder.yudao.module.pss.controller.admin.inventorydaysnapshot.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;

/**
 * @author Administrator
 */
@Schema(description = "管理后台 - 物料日盘库存量快照明细 Response VO")
@Data
@ExcelIgnoreUnannotated
public class InventoryDaySnapshotRespVO {

    @Schema(description = "仓库编号")
    private String warehouseNo;

    @Schema(description = "仓库名称")
    private String warehouseName;

    @Schema(description = "日盘截止日期")
    private String endDate;

    @Schema(description = "日盘操作时间")
    private String operationTime;

    @Schema(description = "操作员")
    private String operationUser;

    @Schema(description = "操作秤编号")
    private String scaleCode;

    @Schema(description = "库存明细")
    private List<InventoryDaySnapshotRespInfoVO> inventoryDaySnapshotInfoList;

}