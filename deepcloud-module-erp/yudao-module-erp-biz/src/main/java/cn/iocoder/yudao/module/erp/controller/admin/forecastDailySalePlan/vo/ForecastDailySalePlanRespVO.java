package cn.iocoder.yudao.module.erp.controller.admin.forecastDailySalePlan.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(description = "管理后台 - ERP 预测模型-每日销售计划记录 Response VO")
@Data
@ExcelIgnoreUnannotated
public class ForecastDailySalePlanRespVO {

  @Schema(description = "每日销售计划记录编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "14677")
  @ExcelProperty("每日销售计划记录编号")
  private Long id;

  @Schema(description = "销售计划日期", requiredMode = Schema.RequiredMode.REQUIRED)
  @ExcelProperty("销售计划日期")
  @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
  private String date;

  @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
  @ExcelProperty("创建时间")
  @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
  private String createTime;

  @Schema(description = "门店商品拆分历史参考日期-1", requiredMode = Schema.RequiredMode.REQUIRED)
  @ExcelProperty("门店商品拆分历史参考日期-1")
  @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
  private String shopItemHisDate1;

  @Schema(description = "门店商品拆分历史参考日期-2", requiredMode = Schema.RequiredMode.REQUIRED)
  @ExcelProperty("门店商品拆分历史参考日期-2")
  @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
  private String shopItemHisDate2;

  @Schema(description = "门店商品拆分历史参考日期-3", requiredMode = Schema.RequiredMode.REQUIRED)
  @ExcelProperty("门店商品拆分历史参考日期-3")
  @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
  private String shopItemHisDate3;

  @Schema(description = "门店商品早配历史参考日期-1", requiredMode = Schema.RequiredMode.REQUIRED)
  @ExcelProperty("门店商品早配历史参考日期-1")
  @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
  private String shopItemMorningDisDate1;

  @Schema(description = "门店商品早配历史参考日期-2", requiredMode = Schema.RequiredMode.REQUIRED)
  @ExcelProperty("门店商品早配历史参考日期-2")
  @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
  private String shopItemMorningDisDate2;

  @Schema(description = "门店商品早配历史参考日期-3", requiredMode = Schema.RequiredMode.REQUIRED)
  @ExcelProperty("门店商品早配历史参考日期-3")
  @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
  private String shopItemMorningDisDate3;

  @Schema(description = "门店商品全天预估记录条数", requiredMode = Schema.RequiredMode.REQUIRED)
  private Long productShopDetailCount = 0L;

  @Schema(description = "门店商品早配预估记录条数", requiredMode = Schema.RequiredMode.REQUIRED)
  private Long productShopMorningDisDetailCount = 0L;

}