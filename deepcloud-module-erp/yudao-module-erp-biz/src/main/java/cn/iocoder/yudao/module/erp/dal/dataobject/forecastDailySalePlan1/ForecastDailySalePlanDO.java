package cn.iocoder.yudao.module.erp.dal.dataobject.forecastDailySalePlan1;

import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.time.LocalDate;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.ToString;

/**
 * ERP 预测模型-每日销售计划记录 DO
 *
 * @author zong peng
 */
@TableName("erp_forecast_daily_sale_plan")
@KeySequence("erp_forecast_daily_sale_plan_seq")
// 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ForecastDailySalePlanDO extends BaseDO {

  /**
   * 每日销售计划记录编号
   */
  @TableId
  private Long id;

  /**
   * 销售计划日期
   */
  private LocalDate date;

  /**
   * 门店商品拆分历史参考日期-1
   */
  private LocalDate shopItemHisDate1;
  /**
   * 门店商品拆分历史参考日期-2
   */
  private LocalDate shopItemHisDate2;
  /**
   * 门店商品拆分历史参考日期-3
   */
  private LocalDate shopItemHisDate3;

  /**
   * 门店商品早配历史参考日期-1
   */
  private LocalDate shopItemMorningDisDate1;
  /**
   * 门店商品早配历史参考日期-2
   */
  private LocalDate shopItemMorningDisDate2;
  /**
   * 门店商品早配历史参考日期-3
   */
  private LocalDate shopItemMorningDisDate3;

}