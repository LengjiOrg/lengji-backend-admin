package cn.iocoder.yudao.module.pss.controller.admin.productinfo.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * @author Administrator
 */
@Schema(description = "管理后台 - 商品信息新增/修改 Request VO")
@Data
public class ProductInfoSaveReqVO {

    @Schema(description = "id")
    private Long id;

    @Schema(description = "商品编码")
    private String productCode;

    @Schema(description = "商品名称")
    private String productName;

    @Schema(description = "商品类别 1荤菜2素菜3调料")
    private Integer productType;

    @Schema(description = "上新时间")
    private LocalDate productShelfDate;

    @Schema(description = "商品模板编码")
    private String productTempCode;

    @Schema(description = "单价")
    private BigDecimal saleAmount;

    @Schema(description = "是否下架")
    private Boolean offShelf;

    @Schema(description = "不计算销售占比")
    private Boolean saleProportion;

    @Schema(description = "早配份数取舍系数")
    private String earlyQuantity;

    @Schema(description = "最小可销售量（kg）")
    private String saleLeastNum;

    @Schema(description = "门店最低分配金额（元）")
    private BigDecimal storeLeastAmount;

    @Schema(description = "最小配送金额（元）")
    private BigDecimal deliveryLeastAmount;

    @Schema(description = "成品单个金额（元）")
    private BigDecimal oneProductAmount;

    @Schema(description = "最小配送个数")
    private String deliveryLeastNum;

    @Schema(description = "最小配送重量（kg）")
    private String deliveryLeastWeight;

    @Schema(description = "空盘单位销量（kg）")
    private String emptyDiskWeight;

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

    @Schema(description = "订货上限（kg）")
    private String orderLimit;

    @Schema(description = "销售转化率")
    private String saleTransform;

    @Schema(description = "空盘统计 ")
    private Boolean emptyStatistics;

    @Schema(description = "按件配送")
    private Boolean pieceDelivery;

    @Schema(description = "秤排序")
    private Integer scaleSort;

    @Schema(description = "预测计算分组")
    private String predictedGroup;

    @Schema(description = "预留量（kg）")
    private BigDecimal reservedQuantity;

}