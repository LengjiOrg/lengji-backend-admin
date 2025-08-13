package cn.iocoder.yudao.module.pss.controller.admin.distributeafternoonresult.vo;

import cn.iocoder.yudao.module.pss.controller.admin.distributeafternoonresultdetails.vo.DistributeAfternoonResultDetailsRespVO;
import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

/**
 * @author Administrator
 */
@Schema(description = "管理后台 - 午配结果 Response VO")
@Data
@ExcelIgnoreUnannotated
public class DistributeAfternoonResultRespVO {

    @Schema(description = "id")
    private Integer id;

    @Schema(description = "早配结果单号")
    private String resultNo;

    @Schema(description = "日期")
    @ExcelProperty("日期")
    private String resultDate;

    @Schema(description = "午配计划金额合计")
    @ExcelProperty("午配计划金额合计")
    private BigDecimal afternoonPlanTotalAmount;

    @Schema(description = "计划调整金额合计")
    @ExcelProperty("计划调整金额合计")
    private BigDecimal planModifyTotalAmount;

    @Schema(description = "下午订货金额合计")
    @ExcelProperty("下午订货金额合计")
    private BigDecimal afternoonOrderTotalAmount;

    @Schema(description = "含订货午配金额合计")
    @ExcelProperty("含订货午配金额合计")
    private BigDecimal afternoonPlanIncludeOrderTotalAmount;

    @Schema(description = "修改人")
    @ExcelProperty("修改人")
    private String updater;

    @Schema(description = "创建人")
    @ExcelProperty("创建人")
    private String creator;

    @Schema(description = "修改时间")
    @ExcelProperty("修改时间")
    private Date updateTime;

    @Schema(description = "创建时间")
    @ExcelProperty("创建时间")
    private Date createTime;

    @Schema(description = "午配结果明细")
    private List<DistributeAfternoonResultDetailsRespVO> detailsRespVOList;

}