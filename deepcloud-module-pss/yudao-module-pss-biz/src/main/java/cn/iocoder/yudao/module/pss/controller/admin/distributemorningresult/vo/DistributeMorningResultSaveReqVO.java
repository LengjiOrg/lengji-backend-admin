package cn.iocoder.yudao.module.pss.controller.admin.distributemorningresult.vo;

import cn.iocoder.yudao.module.pss.controller.admin.distributemorningresultdetails.vo.DistributeMorningResultDetailsSaveReqVO;
import cn.iocoder.yudao.module.pss.controller.admin.distributepackageplan.vo.DistributePackagePlanSaveReqVO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

/**
 * @author Administrator
 */
@Schema(description = "管理后台 - 早配结果新增/修改 Request VO")
@Data
public class DistributeMorningResultSaveReqVO {

    @Schema(description = "id")
    private Integer id;

    @Schema(description = "早配结果单号")
    private String resultNo;

    @Schema(description = "日期")
    private String resultDate;

    @Schema(description = "全天计划金额合计")
    private BigDecimal allDayPlanTotalAmount;

    @Schema(description = "早配计划金额合计")
    private BigDecimal morningPlanTotalAmount;

    @Schema(description = "库存金额合计")
    private BigDecimal storeStockTotalAmount;

    @Schema(description = "减库存早配金额合计")
    private BigDecimal morningPlanExcludeStockTotalAmount;

    @Schema(description = "计划调整金额合计")
    private BigDecimal planModifyTotalAmount;

    @Schema(description = "次日订货金额合计")
    private BigDecimal nextDayOrderTotalAmount;

    @Schema(description = "含订货早配金额合计")
    private BigDecimal morningPlanIncludeOrderTotalAmount;

    @Schema(description = "早配结果明细")
    private List<DistributeMorningResultDetailsSaveReqVO> detailsList;

    @Schema(description = "包装计划")
    private List<DistributePackagePlanSaveReqVO> packagePlanList;

}