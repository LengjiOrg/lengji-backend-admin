package cn.iocoder.yudao.module.pss.controller.admin.distributenineresult.vo;

import cn.iocoder.yudao.module.pss.controller.admin.distributenineresultdetails.vo.DistributeNineResultDetailsSaveReqVO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

/**
 * @author Administrator
 */
@Schema(description = "管理后台 - 九点配结果新增/修改 Request VO")
@Data
public class DistributeNineResultSaveReqVO {

    @Schema(description = "id")
    private Integer id;

    @Schema(description = "九点配结果单号")
    private String resultNo;

    @Schema(description = "早配日期")
    private String resultDate;

    @Schema(description = "商品批量调整比例")
    private BigDecimal batchModifyRatio;

    @Schema(description = "含订货早配金额合计")
    private BigDecimal morningPlanIncludeOrderTotalAmount;

    @Schema(description = "九点配金额合计")
    private BigDecimal ninePlanTotalAmount;

    @Schema(description = "九点配结果明细")
    private List<DistributeNineResultDetailsSaveReqVO> detailsList;

    @Schema(description = "批量调整商品")
    private List<String> productList;

    @Schema(description = "排除门店")
    private List<String> storeList;

}