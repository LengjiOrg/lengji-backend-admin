package cn.iocoder.yudao.module.erp.controller.admin.forecastTemplateStore.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import java.time.LocalDate;
import java.time.LocalDateTime;
import lombok.Data;

@Schema(description = "管理后台 - ERP 预测模型-模板门店配置 Response VO")
@Data
@ExcelIgnoreUnannotated
public class ForecastTemplateStoreRespVO {

    @Schema(description = "模板门店配置编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "4680")
    @ExcelProperty("模板门店配置编号")
    private Long id;

    @Schema(description = "日期", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("日期")
    private LocalDate date;

    @Schema(description = "门店编码", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("门店编码")
    private String storeCode;

    @Schema(description = "门店名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "芋艿")
    @ExcelProperty("门店名称")
    private String storeName;

    @Schema(description = "模板门店编码", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("模板门店编码")
    private String templateStoreCode;

    @Schema(description = "模板门店名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "王五")
    @ExcelProperty("模板门店名称")
    private String templateStoreName;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}