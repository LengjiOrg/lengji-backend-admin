package cn.iocoder.yudao.module.pss.controller.admin.distributeafternooninventory.vo;

import cn.iocoder.yudao.module.pss.controller.admin.distributeafternooninventorydetails.vo.DistributeAfternoonInventoryDetailsRespVO;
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
@Schema(description = "管理后台 - 午配库存 Response VO")
@Data
@ExcelIgnoreUnannotated
public class DistributeAfternoonInventoryRespVO {

    @Schema(description = "id")
    private Integer id;

    @Schema(description = "午配库存单号")
    private String inventoryNo;

    @Schema(description = "日期")
    @ExcelProperty("日期")
    private String inventoryDate;

    @Schema(description = "午配库存合计金额（元）")
    @ExcelProperty("午配库存合计金额（元）")
    private BigDecimal afternoonInventoryTotalAmount;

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

    @Schema(description = "午配库存明细")
    private List<DistributeAfternoonInventoryDetailsRespVO> details;
}