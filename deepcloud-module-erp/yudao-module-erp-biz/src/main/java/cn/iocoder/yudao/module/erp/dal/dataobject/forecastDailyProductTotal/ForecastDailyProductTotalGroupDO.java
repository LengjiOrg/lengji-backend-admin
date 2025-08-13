package cn.iocoder.yudao.module.erp.dal.dataobject.forecastDailyProductTotal;

import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.math.BigDecimal;
import java.time.LocalDate;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.ToString;

/**
 * ERP 预测模型-每日商品预测总量 - 分组计算结果 DO
 *
 * @author zong peng
 */
@TableName("erp_forecast_daily_product_total_group")
@KeySequence("erp_forecast_daily_product_total_group_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ForecastDailyProductTotalGroupDO extends BaseDO {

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