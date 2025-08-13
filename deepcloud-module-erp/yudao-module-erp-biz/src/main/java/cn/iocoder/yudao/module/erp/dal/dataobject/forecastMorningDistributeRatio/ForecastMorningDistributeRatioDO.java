package cn.iocoder.yudao.module.erp.dal.dataobject.forecastMorningDistributeRatio;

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
 * ERP 预测模型-早配比例系数关系记录 DO
 *
 * @author zong peng
 */
@TableName("erp_forecast_morning_distribute_ratio")
@KeySequence("erp_forecast_morning_distribute_ratio_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ForecastMorningDistributeRatioDO extends BaseDO {

    /**
     * 早配比例系数关系记录编号
     */
    @TableId
    private Long id;
    /**
     * 销售占比
     */
    private BigDecimal salesPercent;
    /**
     * 早配比例
     */
    private BigDecimal morningDistributeRatio;

}