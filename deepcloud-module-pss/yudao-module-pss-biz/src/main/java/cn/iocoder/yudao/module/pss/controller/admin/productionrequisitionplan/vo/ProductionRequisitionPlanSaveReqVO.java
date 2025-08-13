package cn.iocoder.yudao.module.pss.controller.admin.productionrequisitionplan.vo;

import cn.iocoder.yudao.module.pss.controller.admin.productionrequisitionplandetails.vo.ProductionRequisitionPlanDetailsSaveReqVO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

/**
 * @author Administrator
 */
@Schema(description = "管理后台 - 原材料领用计划新增/修改 Request VO")
@Data
public class ProductionRequisitionPlanSaveReqVO {

    @Schema(description = "id")
    private Integer id;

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

    @Schema(description = "原材料领用计划明细")
    private List<ProductionRequisitionPlanDetailsSaveReqVO> detailsList;

}