package cn.iocoder.yudao.module.pss.controller.admin.productscale.vo;

import cn.iocoder.yudao.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * @author Administrator
 */
@Schema(description = "管理后台 - 成品单个称重分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class ProductScalePageReqVO extends PageParam {

    @Schema(description = "id")
    private Integer id;

    @Schema(description = "称重单号")
    private String scaleNo;

    @Schema(description = "日期起")
    private String scaleDateStart;

    @Schema(description = "日期止")
    private String scaleDateEnd;

    @Schema(description = "提交状态")
    private String state;

}