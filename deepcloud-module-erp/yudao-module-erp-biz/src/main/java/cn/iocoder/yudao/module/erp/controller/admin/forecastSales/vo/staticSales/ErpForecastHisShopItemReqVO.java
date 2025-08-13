package cn.iocoder.yudao.module.erp.controller.admin.forecastSales.vo.staticSales;

import static cn.iocoder.yudao.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY;

import cn.iocoder.yudao.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;
import java.util.List;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import org.springframework.format.annotation.DateTimeFormat;

@Schema(description = "销售预测 - 历史数据 门店-商品 销售情况分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class ErpForecastHisShopItemReqVO extends PageParam {

  @Schema(description = "查询起始日期", requiredMode = Schema.RequiredMode.REQUIRED)
  @NotNull(message = "起始日期不能为空！")
  @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY)
  private LocalDate startDate;

  @Schema(description = "查询截止日期", requiredMode = Schema.RequiredMode.REQUIRED)
  @NotNull(message = "截止日期不能为空！")
  @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY)
  private LocalDate endDate;

  @Schema(description = "门店编码", example = "313001")
  private String shopCode;

  @Schema(description = "商品编码", example = "10101000")
  private String itemCode;

  @Schema(description = "按门店查询", requiredMode = Schema.RequiredMode.REQUIRED, example = "true")
  private Boolean queryByShopFlag = false;

  @Schema(description = "按商品查询", requiredMode = Schema.RequiredMode.REQUIRED, example = "true")
  private Boolean queryByItemFlag = false;

  @Schema(description = "是否排除不参与的模型商品", requiredMode = Schema.RequiredMode.REQUIRED, example = "false")
  private Boolean ignorePercentFlag;

  @Schema(description = "是否仅查询酱料卤水数据", requiredMode = Schema.RequiredMode.REQUIRED, example = "false")
  private Boolean sauceFlag;

  @Schema(description = "是否仅查询存在配送商品", requiredMode = Schema.RequiredMode.REQUIRED, example = "true")
  private Boolean distributeFlag;

  @Schema(description = "是否查询实际销售数据", requiredMode = Schema.RequiredMode.REQUIRED, example = "true")
  private Boolean actualSaleFlag;

  @Schema(description = "查询结果单位 - 量、金额", example = "金额")
  private String unitType;

  @Schema(description = "汇总间隔单位 - 日、周、月、季等", example = "周")
  private String intervalType;

  @Schema(description = "星期几 - 1、2 => 周一、周二", example = "1")
  private Integer weekday;

  @Schema(description = "单选同期数据查询类型 - 昨日库存和早配、早配、午配、晚上库存、应计销售、小票销售", example = "早配")
  private String samePeriodType;

  @Schema(description = "多选同期数据查询类型 - 昨日库存和早配、早配、午配、晚上库存、应计销售、小票销售", example = "早配")
  private List<String> samePeriodTypeList;

  @Schema(description = "门店查询列表")
  private List<String> shopCodeList;

  @Schema(description = "商品查询列表")
  private List<String> itemCodeList;

  @Schema(description = "查询全量数据标志", requiredMode = Schema.RequiredMode.REQUIRED, example = "false")
  private Boolean paginationDisabledFlag;

  @Schema(description = "占比展示类型 - 行占比、列占比、不传（默认数据）", requiredMode = Schema.RequiredMode.REQUIRED, example = "false")
  private String percentType;

  @Schema(description = "时点销售 - 12、15、18", requiredMode = Schema.RequiredMode.REQUIRED, example = "false")
  private Integer saleTime;

  private Integer offset;
  private Integer limit;
}
