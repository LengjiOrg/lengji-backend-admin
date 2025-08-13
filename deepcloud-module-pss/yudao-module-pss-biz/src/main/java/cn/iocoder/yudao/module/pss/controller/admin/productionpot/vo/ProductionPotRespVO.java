package cn.iocoder.yudao.module.pss.controller.admin.productionpot.vo;

import cn.iocoder.yudao.module.pss.controller.admin.productionpotdetails.vo.ProductionPotDetailsRespVO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

/**
 * @author Administrator
 */
@Schema(description = "管理后台 - 生产计划凑锅 Response VO")
@Data
public class ProductionPotRespVO {

    @Schema(description = "id")
    private Integer id;

    @Schema(description = "生产计划单号")
    private String productionNo;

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

    @Schema(description = "凑锅明细")
    private List<ProductionPotDetailsRespVO> detailsRespVOList;

}