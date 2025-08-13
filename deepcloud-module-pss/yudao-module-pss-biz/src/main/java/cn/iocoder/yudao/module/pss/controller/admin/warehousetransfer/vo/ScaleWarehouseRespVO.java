package cn.iocoder.yudao.module.pss.controller.admin.warehousetransfer.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author Administrator
 */
@Schema(description = "管理后台 - 仓库信息 Response VO")
@Data
public class ScaleWarehouseRespVO {

    @Schema(description = "仓库编号")
    private String warehouseNo;

    @Schema(description = "仓库名称")
    private String warehouseName;

    @Schema(description = "描述信息")
    private String description;

    @Schema(description = "仓库类别")
    private String warehouseType;

}