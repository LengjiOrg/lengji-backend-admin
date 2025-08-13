package cn.iocoder.yudao.module.pss.controller.admin.distributecheck.vo;

import cn.iocoder.yudao.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

/**
 * @author Administrator
 */
@Schema(description = "管理后台 - 每日配送数据汇总分页 Request VO")
@Data
public class DistributeSummaryReqVO extends PageParam {

    @Schema(description = "日期")
    @NotNull(message = "日期不能为空")
    private String resultDate;

    @Schema(description = "商品编码")
    private String productCode;

    @Schema(description = "商品名称")
    private String productName;

    @Schema(description = "门店编码")
    private String storeCode;

    @Schema(description = "门店名称")
    private String storeName;

    @Schema(description = "发车序号")
    private Integer departSort;

    @Schema(description = "配送类型")
    private Integer type;

}