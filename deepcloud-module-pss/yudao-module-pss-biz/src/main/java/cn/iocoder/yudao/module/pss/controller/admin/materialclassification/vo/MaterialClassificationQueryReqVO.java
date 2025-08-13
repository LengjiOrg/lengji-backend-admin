package cn.iocoder.yudao.module.pss.controller.admin.materialclassification.vo;

import cn.iocoder.yudao.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * @author Administrator
 */
@Schema(description = "管理后台 - 物料分类信息 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class MaterialClassificationQueryReqVO extends PageParam {

    @Schema(description = "id")
    private Integer id;

    @Schema(description = "物料分类编码")
    private String code;

    @Schema(description = "物料分类名称")
    private String name;

}