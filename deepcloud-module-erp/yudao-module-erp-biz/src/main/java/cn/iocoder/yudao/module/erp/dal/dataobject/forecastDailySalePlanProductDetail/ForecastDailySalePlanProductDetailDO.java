package cn.iocoder.yudao.module.erp.dal.dataobject.forecastDailySalePlanProductDetail;

import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.math.BigDecimal;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.ToString;

/**
 * ERP 预测模型-每日各商品销售总量计划记录 DO
 *
 * @author zong peng
 */
@TableName("erp_forecast_daily_sale_plan_product_detail")
@KeySequence("erp_forecast_daily_sale_plan_product_detail_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ForecastDailySalePlanProductDetailDO extends BaseDO {

    /**
     * 每日各商品销售总量计划记录编号
     */
    @TableId
    private Long id;
    /**
     * 每日销售计划主表id
     */
    private Long planId;
    /**
     * 商品编码
     */
    private String productCode;
    /**
     * 商品名称
     */
    private String productName;
    /**
     * 单天商品原始预测计划量
     */
    private BigDecimal productForecastPlan;
    /**
     * 调整系数
     */
    private BigDecimal fixRatio;
    /**
     * 调整量
     */
    private BigDecimal fixValue;
    /**
     * 单天商品确认计划量
     */
    private BigDecimal productConfirmPlan;

}