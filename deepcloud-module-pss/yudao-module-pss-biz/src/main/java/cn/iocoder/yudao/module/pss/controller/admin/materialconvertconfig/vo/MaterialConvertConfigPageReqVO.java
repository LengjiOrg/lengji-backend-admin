package cn.iocoder.yudao.module.pss.controller.admin.materialconvertconfig.vo;

import cn.iocoder.yudao.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * @author Administrator
 */
@Schema(description = "管理后台 - 原料转换参数分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class MaterialConvertConfigPageReqVO extends PageParam {

    @Schema(description = "id")
    private Integer id;

    @Schema(description = "成品_物料编码/物料名称")
    private String finalMaterialInfo;

    @Schema(description = "半成品_物料编码/物料名称")
    private String semiMaterialInfo;

    @Schema(description = "原料_物料编码/物料名称")
    private String rawMaterialInfo;

    @Schema(description = "原料_物料编码/物料名称")
    private String semiWarehouseInfo;

    @Schema(description = "原料_物料编码/物料名称")
    private String rawWarehouseInfo;

}