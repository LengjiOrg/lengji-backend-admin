package cn.iocoder.yudao.module.erp.dal.dataobject.forecastDailyProductTotal;

import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * ERP 预测模型-每日商品预测总量 DO
 *
 * @author zong peng
 */
@TableName("erp_forecast_daily_product_total")
@KeySequence("erp_forecast_daily_product_total_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ForecastDailyProductTotalDO extends BaseDO {

    /**
     * 每日商品预测量记录编号
     */
    @TableId
    private Long id;
    /**
     * 日期
     */
    private LocalDate forecastDate;
    /**
     * 商品编码
     */
    private String itemCode;
    /**
     * 商品名称
     */
    private String itemName;
    /**
     * 单天商品预测量
     */
    private BigDecimal forecastDailyItemTotal;
    /**
     * 调整系数
     */
    private BigDecimal fixRatio;
    /**
     * 调整量
     */
    private BigDecimal fixValue;

}