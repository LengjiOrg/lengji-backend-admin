package cn.iocoder.yudao.module.pss.controller.admin.distributemorningresult.vo;

import cn.iocoder.yudao.module.pss.controller.admin.distributemorningresultdetails.vo.DistributeMorningResultDetailsRespVO;
import cn.iocoder.yudao.module.pss.controller.admin.distributepackageplan.vo.DistributePackagePlanRespVO;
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
@Schema(description = "管理后台 - 早配结果 Response VO")
@Data
@ExcelIgnoreUnannotated
public class DistributeMorningResultRespVO {

    @Schema(description = "id")
    private Integer id;

    @Schema(description = "早配结果单号")
    private String resultNo;

    @Schema(description = "日期")
    @ExcelProperty("日期")
    private String resultDate;

    @Schema(description = "全天计划金额合计")
    @ExcelProperty("全天计划金额合计")
    private BigDecimal allDayPlanTotalAmount;

    @Schema(description = "早配计划金额合计")
    @ExcelProperty("早配计划金额合计")
    private BigDecimal morningPlanTotalAmount;

    @Schema(description = "库存金额合计")
    @ExcelProperty("库存金额合计")
    private BigDecimal storeStockTotalAmount;

    @Schema(description = "减库存早配金额合计")
    @ExcelProperty("减库存早配金额合计")
    private BigDecimal morningPlanExcludeStockTotalAmount;

    @Schema(description = "计划调整金额合计")
    private BigDecimal planModifyTotalAmount;

    @Schema(description = "次日订货金额合计")
    private BigDecimal nextDayOrderTotalAmount;

    @Schema(description = "含订货早配金额合计")
    private BigDecimal morningPlanIncludeOrderTotalAmount;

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

    @Schema(description = "早配结果明细")
    private List<DistributeMorningResultDetailsRespVO> detailsRespVOList;

    @Schema(description = "包装计划表")
    private List<DistributePackagePlanRespVO> planRespVOList;

}