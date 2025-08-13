package cn.iocoder.yudao.module.pss.controller.admin.inventorycount.vo;

import cn.iocoder.yudao.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * @author Administrator
 */
@Schema(description = "管理后台 - 仓库盘点任务分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class InventoryCountPageReqVO extends PageParam {

    @Schema(description = "任务编号")
    private String taskNo;

    @Schema(description = "计划单号")
    private String planNo;

    @Schema(description = "仓库编码")
    private String warehouseNo;

    @Schema(description = "任务状态")
    private String state;

}