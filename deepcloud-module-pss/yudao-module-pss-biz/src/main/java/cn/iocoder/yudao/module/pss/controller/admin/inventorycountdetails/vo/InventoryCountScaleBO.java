package cn.iocoder.yudao.module.pss.controller.admin.inventorycountdetails.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;

/**
 * @author Administrator
 */
@Schema(description = "管理后台 - 仓库盘点物料明细 Response VO")
@Data
public class InventoryCountScaleBO {

    @Schema(description = "仓库编号")
    private String warehouseNo;

    @Schema(description = "仓库盘点任务编号")
    private String taskNo;

    @Schema(description = "盘点完毕")
    private Boolean completed;

    @Schema(description = "物料编码")
    private List<InventoryCountDetailsScaleVO> materialList;

}