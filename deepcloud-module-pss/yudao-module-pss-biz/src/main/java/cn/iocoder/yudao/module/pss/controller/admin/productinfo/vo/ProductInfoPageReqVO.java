package cn.iocoder.yudao.module.pss.controller.admin.productinfo.vo;

import cn.iocoder.yudao.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * @author cheng
 */
@Schema(description = "管理后台 - 商品信息分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class ProductInfoPageReqVO extends PageParam {

    @Schema(description = "商品编码")
    private String productCode;

    @Schema(description = "商品名称", example = "张三")
    private String productName;

    @Schema(description = "商品类别 1荤菜2素菜3调料", example = "1")
    private Integer productType;

    @Schema(description = "是否下架")
    private Boolean offShelf;

    @Schema(description = "不计算销售占比")
    private Boolean saleProportion;

    @Schema(description = "称重标识")
    private Boolean weightSign;

    @Schema(description = "计划外早午配商品")
    private Boolean planDeliveryProduct;

    @Schema(description = "早晨配")
    private Boolean earlyDelivery;

    @Schema(description = "午配")
    private Boolean noonDelivery;

    @Schema(description = "商品复核")
    private Boolean productCheck;

    @Schema(description = "月销售计划单品")
    private Boolean moonSalePlan;

    @Schema(description = "订货申报")
    private Boolean orderApply;

    @Schema(description = "空盘统计 ")
    private Boolean emptyStatistics;

    @Schema(description = "按件配送")
    private Boolean pieceDelivery;

    @Schema(description = "是否分页")
    private Boolean pageFlag = true;

}