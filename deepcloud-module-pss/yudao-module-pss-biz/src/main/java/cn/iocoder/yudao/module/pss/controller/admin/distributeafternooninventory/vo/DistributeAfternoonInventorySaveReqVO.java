package cn.iocoder.yudao.module.pss.controller.admin.distributeafternooninventory.vo;

import cn.iocoder.yudao.module.pss.controller.admin.distributeafternooninventorydetails.vo.DistributeAfternoonInventoryDetailsSaveReqVO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

/**
 * @author Administrator
 */
@Schema(description = "管理后台 - 午配库存新增/修改 Request VO")
@Data
public class DistributeAfternoonInventorySaveReqVO {

    @Schema(description = "id")
    private Integer id;

    @Schema(description = "午配库存单号")
    private String inventoryNo;

    @Schema(description = "日期")
    private String inventoryDate;

    @Schema(description = "午配库存合计金额（元）")
    private BigDecimal afternoonInventoryTotalAmount;

    @Schema(description = "午配库存明细")
    private List<DistributeAfternoonInventoryDetailsSaveReqVO> details;

}