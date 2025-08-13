package cn.iocoder.yudao.module.erp.controller.admin.forecastSales.vo.staticSales;

import static cn.iocoder.yudao.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY;

import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;
import io.swagger.v3.oas.annotations.media.Schema;
import java.math.BigDecimal;
import java.time.LocalDate;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

@Schema(description = "销售预测 - 历史数据 门店-商品 销售情况 Request VO")
@Data
@JsonInclude(value = JsonInclude.Include.NON_NULL)
public class ErpForecastHisShopItemRespVO {

  @Schema(description = "销售日期", requiredMode = Schema.RequiredMode.REQUIRED)
  @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY)
  @JsonFormat(pattern = FORMAT_YEAR_MONTH_DAY)
  private LocalDate saleDate;

  @Schema(description = "销售星期", requiredMode = Schema.RequiredMode.REQUIRED)
  private String saleWeekDay;

  @Schema(description = "门店编码", example = "313001")
  private String shopCode;

  @Schema(description = "门店名称", example = "民意市场店")
  private String shopName;

  @Schema(description = "商品编码", example = "10101000")
  private String itemCode;

  @Schema(description = "商品名称", example = "牛肉")
  private String itemName;

  @Schema(description = "商品价格")
  private BigDecimal itemPrice;

  @Schema(description = "纯早配")
  @JsonIgnore
  private BigDecimal deliveryMorning = BigDecimal.ZERO;

  @Schema(description = "早配和昨日库存")
  @JsonIgnore
  private BigDecimal deliveryMorningAndYesInv;

  @Schema(description = "午配")
  @JsonIgnore
  private BigDecimal deliveryNoon = BigDecimal.ZERO;

  @Schema(description = "昨日库存")
  @JsonIgnore
  private BigDecimal inventoryYesterday = BigDecimal.ZERO;

  @Schema(description = "调拨")
  @JsonIgnore
  private BigDecimal transferQuantity = BigDecimal.ZERO;

  @Schema(description = "上午订货")
  @JsonIgnore
  private BigDecimal orderAtMorning = BigDecimal.ZERO;

  @Schema(description = "下午订货")
  @JsonIgnore
  private BigDecimal orderAtAfternoon = BigDecimal.ZERO;

  @Schema(description = "退货")
  @JsonIgnore
  private BigDecimal returnQuantity = BigDecimal.ZERO;

  @Schema(description = "当日库存")
  @JsonIgnore
  private BigDecimal inventoryToday = BigDecimal.ZERO;

  @Schema(description = "全天销量")
  @JsonIgnore
  private BigDecimal saleAllDay = BigDecimal.ZERO;

  @Schema(description = "销量（按照查询类型，可以是任意维度的量或金额）")
  private BigDecimal saleQty = BigDecimal.ZERO;

  @Schema(description = "汇总间隔范围 - 4.1-4.7 / 5.1-5.31", example = "周")
  private String intervalTitle;

  @Schema(description = "同期数据查询类型 - 昨日库存和早配、早配、午配、晚上库存等", example = "早配")
  private String samePeriodType;

  @JsonIgnore
  private Integer emptyMorning;
  @JsonIgnore
  private Integer emptyAfternoon;

  @JsonIgnore
  private BigDecimal saleQty7 = BigDecimal.ZERO;
  @JsonIgnore
  private BigDecimal saleQty8 = BigDecimal.ZERO;
  @JsonIgnore
  private BigDecimal saleQty9 = BigDecimal.ZERO;
  @JsonIgnore
  private BigDecimal saleQty10 = BigDecimal.ZERO;
  @JsonIgnore
  private BigDecimal saleQty11 = BigDecimal.ZERO;
  @JsonIgnore
  private BigDecimal saleQty12 = BigDecimal.ZERO;
  @JsonIgnore
  private BigDecimal saleQty13 = BigDecimal.ZERO;
  @JsonIgnore
  private BigDecimal saleQty14 = BigDecimal.ZERO;
  @JsonIgnore
  private BigDecimal saleQty15 = BigDecimal.ZERO;
  @JsonIgnore
  private BigDecimal saleQty16 = BigDecimal.ZERO;
  @JsonIgnore
  private BigDecimal saleQty17 = BigDecimal.ZERO;
  @JsonIgnore
  private BigDecimal saleQty18 = BigDecimal.ZERO;
  @JsonIgnore
  private BigDecimal saleQty19 = BigDecimal.ZERO;
  @JsonIgnore
  private BigDecimal saleQty20 = BigDecimal.ZERO;
  @JsonIgnore
  private BigDecimal saleQty21 = BigDecimal.ZERO;

  @JsonIgnore
  private BigDecimal salesAtMorning;
  @JsonIgnore
  private BigDecimal salesAtAfternoon;

/*  public BigDecimal getAbsSaleAmount() {
    // 计算总量
    BigDecimal qty = deliveryMorning.add(deliveryNoon).add(inventoryYesterday).add(transferQuantity)
        .subtract(inventoryToday).subtract(returnQuantity).subtract(orderAtMorning)
        .subtract(orderAtAfternoon);

    // 如果数量大于或等于0，则计算销售额，否则返回0
    return qty.compareTo(BigDecimal.ZERO) >= 0 ? qty.multiply(itemPrice) : BigDecimal.ZERO;
  }*/

  public BigDecimal getAbsSaleQty() {
    // 计算总量
    BigDecimal qty = deliveryMorning.add(deliveryNoon).add(inventoryYesterday).add(transferQuantity)
        .subtract(inventoryToday).subtract(returnQuantity).subtract(orderAtMorning)
        .subtract(orderAtAfternoon);

    // 如果数量大于或等于0，则计算销售额，否则返回0
    return qty.compareTo(BigDecimal.ZERO) >= 0 ? qty : BigDecimal.ZERO;
  }

  public ErpForecastHisShopItemRespVO templateShopClone(String shopCode, String shopName) {
    ErpForecastHisShopItemRespVO clone = new ErpForecastHisShopItemRespVO();
    // 复制所有字段值
    BeanUtils.copyProperties(this, clone);
    // 替换门店信息
    clone.setShopCode(shopCode);
    clone.setShopName(shopName);
    return clone;
  }

  public ErpForecastHisShopItemRespVO templateItemClone(String itemCode, String itemName) {
    ErpForecastHisShopItemRespVO clone = new ErpForecastHisShopItemRespVO();
    // 复制所有字段值
    BeanUtils.copyProperties(this, clone);
    // 替换商品信息
    clone.setItemCode(itemCode);
    clone.setItemName(itemName);
    return clone;
  }
}
