package cn.iocoder.yudao.module.pss.controller.admin.productinfo.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @author cheng
 */
@Schema(description = "管理后台 - 商品信息 Response VO")
@Data
@ExcelIgnoreUnannotated
public class ProductInfoRespVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "21059")
    private Long id;

    @Schema(description = "商品编码", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("商品编码")
    private String productCode;

    @Schema(description = "商品名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "张三")
    @ExcelProperty("商品名称")
    private String productName;

    @Schema(description = "商品类别 1荤菜2素菜3调料", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @ExcelProperty("类别")
    private String productType;

    @Schema(description = "是否下架", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("是否下架")
    private String offShelf;

    @Schema(description = "上新时间")
    @ExcelProperty("上新时间")
    private String productShelfDate;

    @Schema(description = "商品模板编码")
    @ExcelProperty("商品模板编码")
    private String productTempCode;

    @Schema(description = "商品模板名称", example = "芋艿")
    @ExcelProperty("商品模板名称")
    private String productTempName;

    @Schema(description = "单价", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("单价")
    private BigDecimal saleAmount;

    @Schema(description = "不计算销售占比", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("不计算销售占比")
    private String saleProportion;

    @Schema(description = "早配份数取舍系数", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("早配份数取舍系数")
    private String earlyQuantity;

    @Schema(description = "最小可销售量（kg）")
    @ExcelProperty("最小可销售量（kg）")
    private String saleLeastNum;

    @Schema(description = "门店最低分配金额（元）", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("门店最低分配金额（元）")
    private BigDecimal storeLeastAmount;

    @Schema(description = "最小配送金额（元）", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("最小配送金额（元））")
    private BigDecimal deliveryLeastAmount;

    @Schema(description = "成品单个金额（元）", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("成品单个金额（元）")
    private BigDecimal oneProductAmount;

    @Schema(description = "最小配送个数", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("最小配送个数")
    private String deliveryLeastNum;

    @Schema(description = "最小配送重量（kg）", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("最小配送重量（kg）")
    private String deliveryLeastWeight;

    @Schema(description = "空盘单位销量（kg）")
    @ExcelProperty("空盘单位销量（kg）")
    private String emptyDiskWeight;

    @Schema(description = "称重标识", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("称重标识")
    private String weightSign;

    @Schema(description = "计划外早午配商品", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("计划外早午配商品")
    private String planDeliveryProduct;

    @Schema(description = "早晨配", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("早晨配")
    private String earlyDelivery;

    @Schema(description = "午配", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("午配")
    private String noonDelivery;

    @Schema(description = "商品复核", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("商品复核")
    private String productCheck;

    @Schema(description = "月销售计划单品", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("月销售计划单品")
    private String moonSalePlan;

    @Schema(description = "订货申报", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("订货申报")
    private String orderApply;

    @Schema(description = "订货上限（kg）")
    @ExcelProperty("订货上限（kg）")
    private String orderLimit;

    @Schema(description = "销售转化率", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("销售转化率")
    private String saleTransform;

    @Schema(description = "空盘统计 ")
    @ExcelProperty("空盘统计")
    private String emptyStatistics;

    @Schema(description = "按件配送", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("按件配送")
    private String pieceDelivery;

    @Schema(description = "秤排序", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("秤排序")
    private Integer scaleSort;

    @Schema(description = "预测计算分组")
    @ExcelProperty("预测计算分组")
    private String predictedGroup;

    @Schema(description = "预留量（kg）")
    @ExcelProperty("预留量（kg）")
    private BigDecimal reservedQuantity;

    @Schema(description = "创建人", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("创建人")
    private String creator;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("创建时间")
    private String createTime;

    @Schema(description = "更新人", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("更新人")
    private String updater;

    @Schema(description = "更新时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("更新时间")
    private String updateTime;


}