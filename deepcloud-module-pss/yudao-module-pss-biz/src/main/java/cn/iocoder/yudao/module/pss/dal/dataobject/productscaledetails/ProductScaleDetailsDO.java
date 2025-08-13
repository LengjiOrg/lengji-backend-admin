package cn.iocoder.yudao.module.pss.dal.dataobject.productscaledetails;

import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

import java.math.BigDecimal;

/**
 * 成品单个称重明细 DO
 *
 * @author 超级管理员
 */
@TableName("pss_product_scale_details")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProductScaleDetailsDO extends BaseDO {

    /**
     * id
     */
    @TableId
    private Integer id;
    /**
     * 称重单号
     */
    private String scaleNo;
    /**
     * 商品编码
     */
    private String productCode;
    /**
     * 数量
     */
    private BigDecimal quantity;
    /**
     * 个数
     */
    private BigDecimal piecesQty;
    /**
     * 成品单个金额
     */
    private BigDecimal oneProductAmount;
    /**
     * 昨日单个金额
     */
    private BigDecimal originOneProductAmount;
    /**
     * 金额差额
     */
    private BigDecimal amountDiff;
    /**
     * 数量差额
     */
    private BigDecimal quantityDiff;
    /**
     * 版本号
     */
    private Integer version;

}