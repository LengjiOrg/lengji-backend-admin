package cn.iocoder.yudao.module.pss.controller.admin.materialspec.vo;

import cn.iocoder.yudao.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * @author Administrator
 */
@Schema(description = "管理后台 - 物料规格字典分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class MaterialSpecPageReqVO extends PageParam {

    @Schema(description = "id")
    private Integer id;

    @Schema(description = "规格名称")
    private String spec;

}