package cn.iocoder.yudao.module.pss.controller.admin.warehouse.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author Administrator
 */
@Schema(description = "管理后台 - 基础仓库信息新增/修改 Request VO")
@Data
public class WarehouseSaveReqVO {

    @Schema(description = "自增主键")
    private Integer id;

    @Schema(description = "仓库编码")
    private String warehouseNo;

    @Schema(description = "仓库名称")
    private String name;

    @Schema(description = "备注")
    private String description;

}