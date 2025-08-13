package cn.iocoder.yudao.module.pss.controller.admin.material.vo;

import cn.iocoder.yudao.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.util.List;

/**
 * @author Administrator
 */
@Schema(description = "管理后台 - 物料基础信息分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class MaterialPageReqVO extends PageParam {

    @Schema(description = "id")
    private Integer id;

    @Schema(description = "物料编码")
    private String code;

    @Schema(description = "物料名称")
    private String name;

    @Schema(description = "物料简称")
    private String alias;

    @Schema(description = "数量单位")
    private String unitName;

    @Schema(description = "件数单位")
    private String piecesUnitName;

    @Schema(description = "启用批次管理")
    private Boolean batchEnable;

    @Schema(description = "是否必须称重")
    private Boolean scaleRequired;

    @Schema(description = "所属采购类型")
    private String procurementType;

    @Schema(description = "鲜/冻品")
    private String freshType;

    @Schema(description = "类别")
    private String originType;

    @Schema(description = "是否猪产品类")
    private Boolean pigProduct;

    @Schema(description = "是否分页")
    private Boolean pageFlag = Boolean.TRUE;

    @Schema(description = "物料分类编码")
    private String classification;

    @Schema(description = "物料分类编码")
    private List<String> classificationList;

}