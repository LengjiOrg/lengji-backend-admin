package cn.iocoder.yudao.module.erp.controller.admin.forecastDailySalePlanProductShopDetail.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import java.math.BigDecimal;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

/**
 * 设备 Excel 导入 VO
 */
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Accessors(chain = false) // 设置 chain = false，避免导入有问题
public class ForecastDailySalePlanProductShopImportExcelVO {

  /**
   * 商品编码
   */
  @ExcelProperty("商品编码")
  private String productCode;
  /**
   * 商品名称
   */
  @ExcelProperty("商品名称")
  private String productName;

  /**
   * 门店编码
   */
  @ExcelProperty("门店编码")
  private String shopCode;
  /**
   * 门店名称
   */
  @ExcelProperty("门店名称")
  private String shopName;
  /**
   * 商品计划量
   */
  @ExcelProperty("商品计划量")
  private BigDecimal productQty;

}
