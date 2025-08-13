package cn.iocoder.yudao.module.pss.api.productinfo.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * @author cheng
 */
@Schema(description = "RPC 服务 - 商品的数据 Response DTO")
@Data
public class ProductInfoDto {

    /**
     * 主键
     */
    @Schema(description = "主键")
    private Long id;
    /**
     * 商品编码
     */
    @Schema(description = "商品编码")
    private String productCode;
    /**
     * 商品名称
     */
    @Schema(description = "商品名称")
    private String productName;
    /**
     * 商品类别 1荤菜2素菜3调料
     */
    @Schema(description = " 商品类别 1荤菜2素菜3调料")
    private Integer productType;
    /**
     * 上新时间
     */
    @Schema(description = "上新时间")
    private LocalDate productShelfDate;
    /**
     * 商品模板编码
     */
    @Schema(description = "商品模板编码")
    private String productTempCode;
    /**
     * 单价
     */
    @Schema(description = "单价")
    private BigDecimal saleAmount;
    /**
     * 是否下架
     */
    @Schema(description = "是否下架")
    private Boolean offShelf;
    /**
     * 不计算销售占比
     */
    @Schema(description = "不计算销售占比")
    private Boolean saleProportion;
    /**
     * 早配份数取舍系数
     */
    @Schema(description = "早配份数取舍系数")
    private BigDecimal earlyQuantity;
    /**
     * 最小可销售量（kg）
     */
    @Schema(description = "最小可销售量（kg）")
    private BigDecimal saleLeastNum;
    /**
     * 门店最低分配金额（元）
     */
    @Schema(description = "门店最低分配金额（元）")
    private BigDecimal storeLeastAmount;
    /**
     * 最小配送金额（元）
     */
    @Schema(description = "最小配送金额（元）")
    private BigDecimal deliveryLeastAmount;
    /**
     * 成品单个金额（元）
     */
    @Schema(description = "成品单个金额（元）")
    private BigDecimal oneProductAmount;
    /**
     * 最小配送个数
     */
    @Schema(description = "最小配送个数")
    private BigDecimal deliveryLeastNum;
    /**
     * 最小配送重量（kg）
     */
    @Schema(description = "最小配送重量（kg）")
    private BigDecimal deliveryLeastWeight;
    /**
     * 空盘单位销量（kg）
     */
    @Schema(description = "空盘单位销量（kg）")
    private BigDecimal emptyDiskWeight;
    /**
     * 称重标识
     */
    @Schema(description = "称重标识")
    private Boolean weightSign;
    /**
     * 计划外早午配商品
     */
    @Schema(description = "计划外早午配商品")
    private Boolean planDeliveryProduct;
    /**
     * 早晨配
     */
    @Schema(description = "早晨配")
    private Boolean earlyDelivery;
    /**
     * 午配
     */
    @Schema(description = "午配")
    private Boolean noonDelivery;
    /**
     * 商品复核
     */
    @Schema(description = "商品复核")
    private Boolean productCheck;
    /**
     * 月销售计划单品
     */
    @Schema(description = "月销售计划单品")
    private Boolean moonSalePlan;
    /**
     * 订货申报
     */
    @Schema(description = "订货申报")
    private Boolean orderApply;
    /**
     * 订货上限 (kg)
     */
    @Schema(description = "订货上限(kg)")
    private BigDecimal orderLimit;
    /**
     * 销售转化率
     */
    @Schema(description = "销售转化率")
    private BigDecimal saleTransform;
    /**
     * 空盘统计
     */
    @Schema(description = "空盘统计")
    private Boolean emptyStatistics;
    /**
     * 按件配送
     */
    @Schema(description = "按件配送")
    private Boolean pieceDelivery;
    /**
     * 秤排序
     */
    @Schema(description = "秤排序")
    private Integer scaleSort;
    /**
     * 预测计算分组
     */
    @Schema(description = "预测计算分组")
    private String predictedGroup;
    /**
     * 版本号
     */
    @Schema(description = "版本号")
    private Integer version;
    /**
     * 创建时间
     */
    @Schema(description = "创建时间")
    private LocalDateTime createTime;
    /**
     * 最后更新时间
     */
    @Schema(description = "最后更新时间")
    private LocalDateTime updateTime;
    /**
     * 创建者，目前使用 SysUser 的 id 编号
     * <p>
     * 使用 String 类型的原因是，未来可能会存在非数值的情况，留好拓展性。
     */
    @Schema(description = "创建者")
    private String creator;
    /**
     * 更新者，目前使用 SysUser 的 id 编号
     * <p>
     * 使用 String 类型的原因是，未来可能会存在非数值的情况，留好拓展性。
     */
    @Schema(description = "更新者")
    private String updater;

}

