package cn.iocoder.yudao.module.pss.controller.admin.distributeline.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @author Administrator
 */
@Schema(description = "管理后台 - 配送线路 Response VO")
@Data
@ExcelIgnoreUnannotated
public class DistributeBoxRespVO {

    @Schema(description = "配送类别:1晨配;2早配;3午配;4九点配")
    private Integer type;

    @Schema(description = "发车序号")
    private Integer departSort;

    @Schema(description = "门店编码")
    private String storeCode;

    @Schema(description = "门店名称")
    private String storeName;

    @Schema(description = "配送产品重量（kg）")
    private BigDecimal distributeWeight;

    @Schema(description = "豆角重量（kg）")
    private BigDecimal greenBeansWeight;

    @Schema(description = "豆角盒子数量")
    private Integer greenBeansBoxNum;

    @Schema(description = "酱料卤水盒子数量")
    private Integer sauceBoxNum;

}