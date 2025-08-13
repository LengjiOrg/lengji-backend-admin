package cn.iocoder.yudao.module.pss.controller.admin.distributeafternoonresult.vo;

import cn.iocoder.yudao.module.pss.controller.admin.distributeafternoonresultdetails.vo.DistributeAfternoonResultDetailsSaveReqVO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

/**
 * @author Administrator
 */
@Schema(description = "管理后台 - 午配结果新增/修改 Request VO")
@Data
public class DistributeAfternoonResultSaveReqVO {

    @Schema(description = "id")
    private Integer id;

    @Schema(description = "日期")
    private String resultDate;

    @Schema(description = "午配计划金额合计")
    private BigDecimal afternoonPlanTotalAmount;

    @Schema(description = "计划调整金额合计")
    private BigDecimal planModifyTotalAmount;

    @Schema(description = "下午订货金额合计")
    private BigDecimal afternoonOrderTotalAmount;

    @Schema(description = "含订货午配金额合计")
    private BigDecimal afternoonPlanIncludeOrderTotalAmount;

    @Schema(description = "午配结果明细")
    private List<DistributeAfternoonResultDetailsSaveReqVO> detailsList;

}