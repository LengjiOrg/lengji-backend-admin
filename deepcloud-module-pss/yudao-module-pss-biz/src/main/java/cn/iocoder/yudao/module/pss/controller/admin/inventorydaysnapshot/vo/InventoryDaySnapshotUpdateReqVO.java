package cn.iocoder.yudao.module.pss.controller.admin.inventorydaysnapshot.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;


/**
 * @author Administrator
 */
@Schema(description = "管理后台 - 物料日盘库存量快照明细分页 Request VO")
@Data
public class InventoryDaySnapshotUpdateReqVO {

    @Schema(description = "单据编号")
    private String planNo;

    @Schema(description = "实盘集合")
    private List<InventoryDaySnapshotUpdateVO> updateVOList;

}