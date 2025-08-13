package cn.iocoder.yudao.module.pss.controller.admin.productsummary.vo;

import cn.iocoder.yudao.module.pss.controller.admin.productsummarydetails.vo.ProductSummaryDetailsRespVO;
import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.Date;
import java.util.List;

/**
 * @author Administrator
 */
@Schema(description = "管理后台 - 成品产量汇总 Response VO")
@Data
@ExcelIgnoreUnannotated
public class ProductSummaryRespVO {

    @Schema(description = "id")
    private Integer id;

    @Schema(description = "生产日期")
    @ExcelProperty("生产日期")
    private String productionDate;

    @Schema(description = "修改人")
    @ExcelProperty("修改人")
    private String updater;

    @Schema(description = "创建人")
    @ExcelProperty("创建人")
    private String creator;

    @Schema(description = "修改时间")
    @ExcelProperty("修改时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date updateTime;

    @Schema(description = "创建时间")
    @ExcelProperty("创建时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date createTime;

    @Schema(description = "成品产量汇总明细")
    private List<ProductSummaryDetailsRespVO> details;
}