package cn.iocoder.yudao.module.pss.controller.admin.productscale.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author Administrator
 */
@Schema(description = "管理后台 - 成品单个称重新增/修改 Request VO")
@Data
public class ProductScaleSaveReqVO {

    @Schema(description = "日期")
    private String scaleDate;

    @Schema(description = "提交状态")
    private String state;

}