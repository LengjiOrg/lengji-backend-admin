package cn.iocoder.yudao.module.pss.dal.dataobject.productinfo;

import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

import java.math.BigDecimal;

/**
 * 商品信息 DO
 *
 * @author 超级管理员
 */
@TableName("pss_product_info")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProductInfoDO extends BaseDO {

    /**
     * 主键
     */
    @TableId
    private Long id;
    /**
     * 商品编码
     */
    private String productCode;
    /**
     * 商品名称
     */
    private String productName;
    /**
     * 商品类别 1荤菜2素菜3调料
     */
    private Integer productType;
    /**
     * 上新时间
     */
    private String productShelfDate;
    /**
     * 商品模板编码
     */
    private String productTempCode;
    /**
     * 单价
     */
    private BigDecimal saleAmount;
    /**
     * 是否下架
     */
    private Boolean offShelf;
    /**
     * 不计算销售占比
     */
    private Boolean saleProportion;
    /**
     * 早配份数取舍系数
     */
    private String earlyQuantity;
    /**
     * 最小可销售量（kg）
     */
    private String saleLeastNum;
    /**
     * 门店最低分配金额（元）
     */
    private BigDecimal storeLeastAmount;
    /**
     * 最小配送金额（元）
     */
    private BigDecimal deliveryLeastAmount;
    /**
     * 成品单个金额（元）
     */
    private BigDecimal oneProductAmount;
    /**
     * 最小配送个数
     */
    private String deliveryLeastNum;
    /**
     * 最小配送重量（kg）
     */
    private String deliveryLeastWeight;
    /**
     * 空盘单位销量（kg）
     */
    private String emptyDiskWeight;
    /**
     * 称重标识
     */
    private Boolean weightSign;
    /**
     * 计划外早午配商品
     */
    private Boolean planDeliveryProduct;
    /**
     * 早晨配
     */
    private Boolean earlyDelivery;
    /**
     * 午配
     */
    private Boolean noonDelivery;
    /**
     * 商品复核
     */
    private Boolean productCheck;
    /**
     * 月销售计划单品
     */
    private Boolean moonSalePlan;
    /**
     * 订货申报
     */
    private Boolean orderApply;
    /**
     * 订货上限（kg）
     */
    private String orderLimit;
    /**
     * 销售转化率
     */
    private String saleTransform;
    /**
     * 空盘统计
     */
    private Boolean emptyStatistics;
    /**
     * 按件配送
     */
    private Boolean pieceDelivery;
    /**
     * 秤排序
     */
    private Integer scaleSort;
    /**
     * 预测计算分组
     */
    private String predictedGroup;
    /**
     * 预留量（kg）
     */
    private BigDecimal reservedQuantity;
    /**
     * 版本号
     */
    private Integer version;

}