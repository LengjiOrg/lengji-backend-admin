package cn.iocoder.yudao.module.pss.controller.admin.distributenineresult.vo;

import cn.iocoder.yudao.module.pss.controller.admin.distributenineexcludestore.vo.DistributeNineExcludeStoreRespVO;
import cn.iocoder.yudao.module.pss.controller.admin.distributeninemodifyproduct.vo.DistributeNineModifyProductRespVO;
import cn.iocoder.yudao.module.pss.controller.admin.distributenineresultdetails.vo.DistributeNineResultDetailsRespVO;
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
@Schema(description = "管理后台 - 九点配结果 Response VO")
@Data
@ExcelIgnoreUnannotated
public class DistributeNineResultRespVO {

    @Schema(description = "id")
    private Integer id;

    @Schema(description = "九点配结果单号")
    private String resultNo;

    @Schema(description = "早配日期")
    @ExcelProperty("早配日期")
    private String resultDate;

    @Schema(description = "商品批量调整比例")
    private BigDecimal batchModifyRatio;

    @Schema(description = "含订货早配金额合计")
    private BigDecimal morningPlanIncludeOrderTotalAmount;

    @Schema(description = "九点配金额合计")
    private BigDecimal ninePlanTotalAmount;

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

    @Schema(description = "九点配结果明细")
    private List<DistributeNineResultDetailsRespVO> detailsRespVOList;

    @Schema(description = "批量调整商品")
    private List<DistributeNineModifyProductRespVO> productRespVOList;

    @Schema(description = "排除门店")
    private List<DistributeNineExcludeStoreRespVO> storeRespVOList;

}