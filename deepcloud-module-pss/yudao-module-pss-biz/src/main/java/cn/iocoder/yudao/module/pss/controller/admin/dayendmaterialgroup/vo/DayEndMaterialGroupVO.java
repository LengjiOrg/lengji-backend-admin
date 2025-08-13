package cn.iocoder.yudao.module.pss.controller.admin.dayendmaterialgroup.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author Administrator
 */
@Schema(description = "管理后台 - 日盘点物料分组新增/修改 Request VO")
@Data
public class DayEndMaterialGroupVO {

    @Schema(description = "分组id")
    private String groupId;

    @Schema(description = "仓库编码")
    private String warehouseNo;

    @Schema(description = "物料编码")
    private String materialCode;

}