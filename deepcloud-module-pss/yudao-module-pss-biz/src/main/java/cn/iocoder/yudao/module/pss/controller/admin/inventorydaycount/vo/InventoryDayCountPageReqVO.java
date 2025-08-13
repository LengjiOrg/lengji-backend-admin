package cn.iocoder.yudao.module.pss.controller.admin.inventorydaycount.vo;

import cn.iocoder.yudao.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * @author Administrator
 */
@Schema(description = "管理后台 - 节点库存盘点明细分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class InventoryDayCountPageReqVO extends PageParam {

    @Schema(description = "单据号")
    private String planNo;

    @Schema(description = "盘点日期起")
    private String endDateStart;

    @Schema(description = "盘点日期止")
    private String endDateEnd;

}