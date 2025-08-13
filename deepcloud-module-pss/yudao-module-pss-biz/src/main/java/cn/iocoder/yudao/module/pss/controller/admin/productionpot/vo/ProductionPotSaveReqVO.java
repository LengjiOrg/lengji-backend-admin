package cn.iocoder.yudao.module.pss.controller.admin.productionpot.vo;

import cn.iocoder.yudao.module.pss.controller.admin.productionpotdetails.vo.ProductionPotDetailsSaveReqVO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

/**
 * @author Administrator
 */
@Schema(description = "管理后台 - 生产计划凑锅新增/修改 Request VO")
@Data
public class ProductionPotSaveReqVO {

    @Schema(description = "id")
    private Integer id;

    @Schema(description = "生产日期")
    private String productionDate;

    @Schema(description = "今日日期")
    private String curDate;

    @Schema(description = "整锅凑锅系数")
    private BigDecimal fullPotCoefficient;

    @Schema(description = "半锅凑锅系数")
    private BigDecimal halfPotCoefficient;

    @Schema(description = "放大量凑锅系数")
    private BigDecimal magnificationPotCoefficient;

    @Schema(description = "生产计划凑锅明细")
    private List<ProductionPotDetailsSaveReqVO> detailsList;
}