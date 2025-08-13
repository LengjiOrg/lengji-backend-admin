package cn.iocoder.yudao.module.pss.controller.admin.distributeninemodifyproduct.vo;

import cn.iocoder.yudao.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * @author Administrator
 */
@Schema(description = "管理后台 - 九点配调整商品编码分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class DistributeNineModifyProductReqVO extends PageParam {

    @Schema(description = "id")
    private Integer id;

    @Schema(description = "九点配结果单号")
    private String resultNo;

    @Schema(description = "调整商品名")
    private String productName;

}