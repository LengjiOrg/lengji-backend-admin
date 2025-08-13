package cn.iocoder.yudao.module.erp.dal.dataobject.forecastInfluence;

import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * ERP 预测模型-环境影响量 DO
 *
 * @author zong peng
 */
@TableName("erp_forecast_influence")
@KeySequence("erp_forecast_influence_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ForecastInfluenceDO extends BaseDO {

    /**
     * 环境影响量记录编号
     */
    @TableId
    private Long id;
    /**
     * 日期
     */
    private LocalDate influenceDate;
    /**
     * 气温
     */
    private BigDecimal temp;
    /**
     * 降雨
     */
    private BigDecimal rain;
    /**
     * 影响量
     */
    private BigDecimal influenceRate;

}