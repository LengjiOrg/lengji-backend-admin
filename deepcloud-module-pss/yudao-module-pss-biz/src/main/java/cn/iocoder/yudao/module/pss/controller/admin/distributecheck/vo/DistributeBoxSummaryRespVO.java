package cn.iocoder.yudao.module.pss.controller.admin.distributecheck.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @author Administrator
 */
@Schema(description = "管理后台 - 每日配送箱数合计 Request VO")
@Data
public class DistributeBoxSummaryRespVO {

    @Schema(description = "发车序号")
    @ExcelProperty("发车序号")
    private Integer departSort;

    @Schema(description = "门店名称")
    @ExcelProperty("门店名称")
    private String storeName;

    @Schema(description = "豆角盒数")
    @ExcelProperty("豆角盒数")
    private Integer beanBoxNum;

    @Schema(description = "盒数量")
    @ExcelProperty("盒数量")
    private Integer boxPiecesQty;

    @Schema(description = "汇总盒数")
    @ExcelProperty("汇总盒数")
    private Integer totalBoxNum;

    @Schema(description = "净重量（kg）")
    @ExcelProperty("净重量（kg）")
    private BigDecimal netWeight;

    @Schema(description = "汇总净重量（kg）")
    @ExcelProperty("汇总净重量（kg）")
    private BigDecimal totalNetWeight;

}