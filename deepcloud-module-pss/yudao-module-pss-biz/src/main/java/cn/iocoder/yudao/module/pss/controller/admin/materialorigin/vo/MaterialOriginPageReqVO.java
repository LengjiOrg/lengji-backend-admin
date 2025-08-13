package cn.iocoder.yudao.module.pss.controller.admin.materialorigin.vo;

import cn.iocoder.yudao.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * @author Administrator
 */
@Schema(description = "管理后台 - 物料产地字典分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class MaterialOriginPageReqVO extends PageParam {

    @Schema(description = "id")
    private Integer id;

    @Schema(description = "产地名称")
    private String origin;

    @Schema(description = "排序")
    private String sort;

    @Schema(description = "备注")
    private String description;

}