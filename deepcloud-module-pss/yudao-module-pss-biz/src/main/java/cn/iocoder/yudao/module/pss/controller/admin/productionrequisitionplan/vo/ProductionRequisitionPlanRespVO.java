package cn.iocoder.yudao.module.pss.controller.admin.productionrequisitionplan.vo;

import cn.iocoder.yudao.module.pss.controller.admin.productionrequisitionplandetails.vo.ProductionRequisitionPlanDetailsRespVO;
import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

/**
 * @author Administrator
 */
@Schema(description = "管理后台 - 原材料领用计划 Response VO")
@Data
@ExcelIgnoreUnannotated
public class ProductionRequisitionPlanRespVO {

    @Schema(description = "id")
    private Integer id;

    @Schema(description = "领用计划单号")
    private String requisitionNo;

    @Schema(description = "今日日期")
    private String curDate;

    @Schema(description = "领料日期")
    private String requisitionDate;

    @Schema(description = "生产日期")
    private String productionDate;

    @Schema(description = "整锅凑锅系数")
    private BigDecimal fullPotCoefficient;

    @Schema(description = "半锅凑锅系数")
    private BigDecimal halfPotCoefficient;

    @Schema(description = "放大量凑锅系数")
    private BigDecimal magnificationPotCoefficient;

    @Schema(description = "提交状态")
    private String state;

    @Schema(description = "提交状态")
    private String stateName;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "修改时间")
    private Date updateTime;

    @Schema(description = "创建时间")
    private Date createTime;

    @Schema(description = "原材料领用计划明细")
    private List<ProductionRequisitionPlanDetailsRespVO> detailsRespVOList;

}