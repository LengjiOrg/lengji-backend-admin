package cn.iocoder.yudao.module.pss.controller.admin.materialmodel.vo;

import cn.iocoder.yudao.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * @author Administrator
 */
@Schema(description = "管理后台 - 物料型号字典分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class MaterialModelPageReqVO extends PageParam {

    @Schema(description = "id")
    private Integer id;

    @Schema(description = "型号名称")
    private String model;

    @Schema(description = "排序")
    private String sort;

    @Schema(description = "备注")
    private String description;

}