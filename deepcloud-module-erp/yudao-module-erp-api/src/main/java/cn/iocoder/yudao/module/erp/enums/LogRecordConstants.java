package cn.iocoder.yudao.module.erp.enums;

/**
 * ERP 操作日志枚举 目的：统一管理，也减少 Service 里各种“复杂”字符串
 *
 * @author 芋道源码
 */
public interface LogRecordConstants {

  String ERP_FORECAST_TYPE = "预测模型";
  String ERP_FORECAST_EDIT_DAILY_SALE_TYPE = "编辑每日销售计划";
  String ERP_FORECAST_EDIT_DAILY_PRODUCT_SUCCESS = "编辑【{{#planDate}}】销售计划 - 商品总量计划";
  String ERP_FORECAST_EDIT_DAILY_PRODUCT_SHOP_SUCCESS = "编辑【{{#planDate}}】销售计划 - 门店商品总量计划";
  String ERP_FORECAST_EDIT_DAILY_MORNING_DISTRIBUTE_SUCCESS = "编辑【{{#planDate}}】销售计划 - 门店商品早配计划";

}
