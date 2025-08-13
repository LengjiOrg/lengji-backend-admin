package cn.iocoder.yudao.module.erp.controller.admin.forecastTemplateStore.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;
import lombok.Data;

@Schema(description = "管理后台 - ERP 预测模型-模板门店配置新增/修改 Request VO")
@Data
public class ForecastTemplateStoreSaveReqVO {

    @Schema(description = "模板门店配置编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "4680")
    private Long id;

    @Schema(description = "日期", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "日期不能为空")
    private LocalDate date;

    @Schema(description = "门店编码", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "门店编码不能为空")
    private String storeCode;

    @Schema(description = "门店名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "芋艿")
    @NotEmpty(message = "门店名称不能为空")
    private String storeName;

    @Schema(description = "模板门店编码", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "模板门店编码不能为空")
    private String templateStoreCode;

    @Schema(description = "模板门店名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "王五")
    @NotEmpty(message = "模板门店名称不能为空")
    private String templateStoreName;

}