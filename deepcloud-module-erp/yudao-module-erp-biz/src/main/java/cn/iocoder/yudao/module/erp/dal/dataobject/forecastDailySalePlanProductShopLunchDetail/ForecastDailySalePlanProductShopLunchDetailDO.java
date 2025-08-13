package cn.iocoder.yudao.module.erp.dal.dataobject.forecastDailySalePlanProductShopLunchDetail;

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
 * ERP 预测模型-每日各商品各门店午配计划记录 DO
 *
 * @author zong peng
 */
@TableName("erp_forecast_daily_sale_plan_product_shop_lunch_detail")
@KeySequence("erp_forecast_daily_sale_plan_product_shop_lunch_detail_seq")
// 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ForecastDailySalePlanProductShopLunchDetailDO extends BaseDO {

  /**
   * 每日各商品各门店午配计划记录编号
   */
  @TableId
  private Long id;
  /**
   * 每日午配计划主表id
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
   * 门店编码
   */
  private String shopCode;
  /**
   * 门店名称
   */
  private String shopName;
  private BigDecimal fullDayAmount;


  private BigDecimal itemMinimumDistribute;

  private BigDecimal actualAmountAt11;

  private BigDecimal actualMorningDistribute;

  private BigDecimal avgPercentAt11;
  private BigDecimal avgPercentAfter14;
  private BigDecimal planAmountAt11;
  private BigDecimal planAmountAfter11;
  private BigDecimal zoomAmountAfter11;
  private BigDecimal zoomFullDayAmount;
  private BigDecimal lunchDistributeAmount;
  private BigDecimal lunchDistributeUpper;
  private BigDecimal lunchDistributeZoom;
  private BigDecimal itemPcsValue;
  private int itemPcsCount;


  /**
   * 午配计划量
   */
  private BigDecimal lunchPlan;
  /**
   * 调整系数
   */
  private BigDecimal fixRatio;
  /**
   * 调整量
   */
  private BigDecimal fixValue;
  /**
   * 午配确认计划量
   */
  private BigDecimal lunchConfirmPlan;

  public boolean logicOther(BigDecimal modulus) {
    return modulus.compareTo(BigDecimal.ZERO) > 0;
  }


}