package cn.iocoder.yudao.module.pss.controller.admin.materialbrand.vo;

import cn.iocoder.yudao.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * @author Administrator
 */
@Schema(description = "管理后台 - 品牌字典分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class MaterialBrandPageReqVO extends PageParam {

    @Schema(description = "id")
    private Integer id;

    @Schema(description = "品牌名称")
    private String brand;

}