package cn.iocoder.yudao.module.pss.controller.admin.dayendmaterialgroup.vo;

import cn.iocoder.yudao.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * @author Administrator
 */
@Schema(description = "管理后台 - 日盘点物料分组分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class DayEndMaterialGroupPageReqVO extends PageParam {

    @Schema(description = "id")
    private Integer id;

    @Schema(description = "分组id")
    private Integer groupId;

    @Schema(description = "仓库编号")
    private String warehouseNo;

    @Schema(description = "仓库名称")
    private String warehouseName;

    @Schema(description = "物料编码")
    private String materialCode;

    @Schema(description = "物料名称")
    private String materialName;

}