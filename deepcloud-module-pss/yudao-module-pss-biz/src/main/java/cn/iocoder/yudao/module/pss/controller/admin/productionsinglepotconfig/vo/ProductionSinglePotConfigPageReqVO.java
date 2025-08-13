package cn.iocoder.yudao.module.pss.controller.admin.productionsinglepotconfig.vo;

import cn.iocoder.yudao.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.util.List;

/**
 * @author Administrator
 */
@Schema(description = "管理后台 - 生产计划单锅参数分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class ProductionSinglePotConfigPageReqVO extends PageParam {

    @Schema(description = "id")
    private Integer id;

    @Schema(description = "商品编码")
    private String materialCode;

    @Schema(description = "商品名称")
    private String materialName;

    @Schema(description = "是否加载库存")
    private Boolean loadStock = Boolean.FALSE;

    @Schema(description = "商品编码集合")
    private List<String> materialCodeList;

}