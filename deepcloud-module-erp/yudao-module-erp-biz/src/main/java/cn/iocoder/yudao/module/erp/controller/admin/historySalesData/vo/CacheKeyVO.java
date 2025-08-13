package cn.iocoder.yudao.module.erp.controller.admin.historySalesData.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import java.util.Objects;
import lombok.Data;
import lombok.ToString;

/**
 * @author zong peng
 * @since 2025-07-11
 */
@Schema(description = "管理后台 - ERP 预测模型 - 空盘修正 - 门店商品星期组合键 VO")
@Data
@ToString(callSuper = true)
public class CacheKeyVO {
  private String shopCode;
  private String itemCode;
  private int dayGroup;

  public CacheKeyVO(String shopCode, String itemCode, int dayGroup) {
    this.shopCode = shopCode;
    this.itemCode = itemCode;
    this.dayGroup = dayGroup;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    CacheKeyVO cacheKey = (CacheKeyVO) o;
    return dayGroup == cacheKey.dayGroup &&
        Objects.equals(shopCode, cacheKey.shopCode) &&
        Objects.equals(itemCode, cacheKey.itemCode);
  }

  @Override
  public int hashCode() {
    return Objects.hash(shopCode, itemCode, dayGroup);
  }
}
